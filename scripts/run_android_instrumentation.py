#!/usr/bin/env python3
"""Run the focused Gradle selection, retaining optional diagnostics before AVD teardown."""
import argparse
import json
import os
from pathlib import Path
import subprocess
import sys
import time

DEVICE_DIRECTORY = "/sdcard/Android/data/com.bellfamily.bastischool/files/ci-diagnostics"


def prepare_emulator(serial, destination, *, invoke=subprocess.run, now=time.monotonic):
    """Boot completion does not imply an awake, unlocked UI. Fail before installing tests."""
    destination.mkdir(parents=True, exist_ok=True)
    adb = ["adb", "-s", serial]
    for command in (["input", "keyevent", "KEYCODE_WAKEUP"], ["wm", "dismiss-keyguard"]):
        result = invoke(adb + ["shell"] + command, check=False,
                        capture_output=True, text=True, timeout=15)
        if result.returncode:
            raise RuntimeError(f"Emulator preparation failed: {command}: {result.stdout} {result.stderr}")
    deadline = now() + 15
    while True:
        power = invoke(adb + ["shell", "dumpsys", "power"], check=False,
                       capture_output=True, text=True, timeout=15)
        policy = invoke(adb + ["shell", "dumpsys", "window", "policy"], check=False,
                        capture_output=True, text=True, timeout=15)
        (destination / "preflight-power.txt").write_text(power.stdout)
        (destination / "preflight-window-policy.txt").write_text(policy.stdout)
        if (power.returncode == policy.returncode == 0 and
                "mWakefulness=Awake" in power.stdout and
                "mIsShowing=false" in policy.stdout and "mInputRestricted=false" in policy.stdout):
            return
        if now() >= deadline:
            raise RuntimeError("Emulator UI is not awake and unlocked; see preflight diagnostics")
        time.sleep(0.25)


def collect_device_state(serial, destination, invoke):
    """Best effort; keep every observation independent of test/collection success."""
    for name, command in (("window", ["shell", "dumpsys", "window"]),
                          ("power", ["shell", "dumpsys", "power"]),
                          ("input", ["shell", "dumpsys", "input"]),
                          ("activities", ["shell", "dumpsys", "activity", "activities"]),
                          ("display.png", ["exec-out", "screencap", "-p"])):
        try:
            result = invoke(["adb", "-s", serial] + command, check=False,
                            capture_output=True, timeout=15)
            (destination / (name if name.endswith(".png") else name + ".txt")).write_bytes(result.stdout)
        except Exception as error:
            print(f"Supplementary {name} observation unavailable: {error}", file=sys.stderr)


def run_instrumentation(classes, *, serial, destination, invoke=subprocess.run):
    # This CI entry point must never install/run tests on additional attached devices.
    devices = invoke(["adb", "devices"], check=False, capture_output=True, text=True, timeout=15)
    attached = [line.split() for line in devices.stdout.splitlines()[1:] if line.strip()]
    if not serial.startswith("emulator-") or devices.returncode != 0 or attached != [[serial, "device"]]:
        print(f"Expected only {serial} ready; refusing connected-device tests: {attached}", file=sys.stderr)
        return 2
    try:
        prepare_emulator(serial, destination, invoke=invoke)
    except Exception as error:
        print(f"Emulator UI preparation failed: {error}", file=sys.stderr)
        collect_device_state(serial, destination, invoke)
        return 2
    # Keep Gradle output streaming into the workflow log and preserve its actual exit.
    result = invoke(["./gradlew", "connectedDebugAndroidTest",
                     "-Pandroid.testInstrumentationRunnerArguments.class=" + classes,
                     # UTP otherwise uninstalls the app (and its diagnostics) before
                     # this wrapper regains control. This applies only to this CI run.
                     "-Pandroid.injected.androidTest.leaveApksInstalledAfterRun=true",
                     "--console=plain"], check=False)
    try:
        destination.mkdir(parents=True, exist_ok=True)
        probe = invoke(["adb", "-s", serial, "shell", "test", "-d", DEVICE_DIRECTORY],
                       check=False, capture_output=True, text=True, timeout=15)
        collection = dict(serial=serial, gradleExit=result.returncode,
                          source=DEVICE_DIRECTORY, directoryPresent=probe.returncode == 0)
        if probe.returncode == 0:
            pulled = invoke(["adb", "-s", serial, "pull", DEVICE_DIRECTORY, str(destination)],
                            check=False, timeout=30)
            collection["pullExit"] = pulled.returncode
        (destination / "collection.json").write_text(json.dumps(collection, indent=2) + "\n")
    except Exception as error:
        # A missing/unresponsive device or diagnostics filesystem cannot turn a failed
        # test run green, nor replace the original Gradle result with a collection error.
        print(f"Supplementary Android diagnostics unavailable: {error}", file=sys.stderr)
    collect_device_state(serial, destination, invoke)
    return result.returncode


if __name__ == "__main__":
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--classes", required=True)
    parser.add_argument("--serial", default=os.environ.get("ANDROID_SERIAL", "emulator-5554"))
    args = parser.parse_args()
    sys.exit(run_instrumentation(args.classes, serial=args.serial,
                                destination=Path("app/build/outputs/ci-diagnostics")))
