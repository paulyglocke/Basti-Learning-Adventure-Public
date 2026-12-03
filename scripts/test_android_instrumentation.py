import json
from pathlib import Path
import subprocess
import tempfile
import unittest
from unittest.mock import Mock, patch

from run_android_instrumentation import DEVICE_DIRECTORY, prepare_emulator, run_instrumentation


class AndroidInstrumentationRunnerTest(unittest.TestCase):
    def run_with(self, outcomes):
        calls = []

        def invoke(args, **kwargs):
            calls.append((args, kwargs))
            if args == ["adb", "devices"]:
                return subprocess.CompletedProcess(args, 0, stdout="List of devices attached\nemulator-5554\tdevice\n")
            if args[3:5] == ["shell", "input"] or args[3:5] == ["shell", "wm"]:
                return subprocess.CompletedProcess(args, 0, stdout="", stderr="")
            if "dumpsys" in args:
                output = "mWakefulness=Awake\nmIsShowing=false\nmInputRestricted=false\n"
                return subprocess.CompletedProcess(args, 0, stdout=output if kwargs.get("text") else output.encode())
            if "screencap" in args:
                return subprocess.CompletedProcess(args, 0, stdout=b"PNG fixture")
            result = next(outcomes)
            if isinstance(result, Exception):
                raise result
            return subprocess.CompletedProcess(args, result)

        with tempfile.TemporaryDirectory() as directory:
            destination = Path(directory) / "diagnostics"
            code = run_instrumentation("C.first,C.second", serial="emulator-5554",
                                       destination=destination, invoke=invoke)
            report = destination / "collection.json"
            data = json.loads(report.read_text()) if report.exists() else None
        return code, calls, data

    def test_failed_gradle_stays_failed_after_successful_collection(self):
        code, calls, data = self.run_with(iter([7, 0, 0]))
        self.assertEqual(7, code)
        self.assertEqual(7, data["gradleExit"])
        self.assertEqual(0, data["pullExit"])
        gradle = next(args for args, _ in calls if args[0] == "./gradlew")
        self.assertIn("-Pandroid.testInstrumentationRunnerArguments.class=C.first,C.second", gradle)
        self.assertIn("-Pandroid.injected.androidTest.leaveApksInstalledAfterRun=true", gradle)
        pull = next((args, options) for args, options in calls if "pull" in args)
        self.assertEqual(["adb", "-s", "emulator-5554", "pull", DEVICE_DIRECTORY], pull[0][:5])
        self.assertEqual(30, pull[1]["timeout"])
        self.assertTrue(all(args[1:3] == ["-s", "emulator-5554"] for args, _ in calls if args[0] == "adb" and "devices" not in args))

    def test_absent_diagnostics_do_not_require_a_pull(self):
        code, calls, data = self.run_with(iter([0, 1]))
        self.assertEqual(0, code)
        self.assertFalse(any("pull" in args for args, _ in calls))
        self.assertFalse(data["directoryPresent"])

    def test_collection_timeout_cannot_hide_gradle_failure(self):
        code, _, data = self.run_with(iter([1, subprocess.TimeoutExpired("adb", 15)]))
        self.assertEqual(1, code)
        self.assertIsNone(data)

    def test_failed_pull_preserves_original_success_or_failure(self):
        for original in (0, 1):
            with self.subTest(original=original):
                code, _, data = self.run_with(iter([original, 0, 1]))
                self.assertEqual(original, code)
                self.assertEqual(1, data["pullExit"])

    def test_preflight_filesystem_failure_prevents_gradle(self):
        destination = Mock()
        destination.mkdir.side_effect = OSError("cannot save diagnostics")
        invoke = Mock(side_effect=[subprocess.CompletedProcess([], 0, stdout="List of devices attached\nemulator-5554\tdevice\n"), subprocess.CompletedProcess([], 2)])
        code = run_instrumentation("C", serial="emulator-5554", destination=destination, invoke=invoke)
        self.assertEqual(2, code)
        self.assertFalse(any(call.args[0][0] == "./gradlew" for call in invoke.call_args_list))

    def test_collection_filesystem_failure_preserves_completed_gradle_result(self):
        destination = Mock()
        destination.mkdir.side_effect = OSError("cannot save diagnostics")
        invoke = Mock(side_effect=[
            subprocess.CompletedProcess([], 0, stdout="List of devices attached\nemulator-5554\tdevice\n"),
            subprocess.CompletedProcess([], 7),
        ])
        with patch("run_android_instrumentation.prepare_emulator"), patch("run_android_instrumentation.collect_device_state"):
            code = run_instrumentation("C", serial="emulator-5554", destination=destination, invoke=invoke)
        self.assertEqual(7, code)

    def test_ui_preparation_wakes_and_dismisses_before_gradle(self):
        _, calls, _ = self.run_with(iter([0, 1]))
        commands = [args for args, _ in calls]
        gradle = next(i for i, args in enumerate(commands) if args[0] == "./gradlew")
        self.assertIn(["adb", "-s", "emulator-5554", "shell", "input", "keyevent", "KEYCODE_WAKEUP"], commands[:gradle])
        self.assertIn(["adb", "-s", "emulator-5554", "shell", "wm", "dismiss-keyguard"], commands[:gradle])

    def test_persistent_keyguard_fails_with_observations(self):
        def invoke(args, **kwargs):
            output = "mWakefulness=Awake\nmIsShowing=true\nmInputRestricted=true\n"
            return subprocess.CompletedProcess(args, 0, stdout=output, stderr="")
        with tempfile.TemporaryDirectory() as directory:
            destination = Path(directory)
            with self.assertRaisesRegex(RuntimeError, "not awake and unlocked"):
                prepare_emulator("emulator-5554", destination, invoke=invoke, now=iter([0,16]).__next__)
            self.assertIn("mIsShowing=true", (destination / "preflight-window-policy.txt").read_text())

    def test_failed_unlock_command_prevents_test_execution(self):
        invoke = Mock(side_effect=[
            subprocess.CompletedProcess([], 0, stdout="List of devices attached\nemulator-5554\tdevice\n"),
            subprocess.CompletedProcess([], 1, stdout="", stderr="wake failed"),
        ] + [subprocess.TimeoutExpired("adb", 15)] * 5)
        with tempfile.TemporaryDirectory() as directory:
            code = run_instrumentation("C", serial="emulator-5554", destination=Path(directory), invoke=invoke)
        self.assertEqual(2, code)
        self.assertFalse(any(call.args[0][0] == "./gradlew" for call in invoke.call_args_list))

    def test_only_physical_device_is_rejected(self):
        invoke = Mock(return_value=subprocess.CompletedProcess([], 0,
            stdout="List of devices attached\nphysical-phone\tdevice\n"))
        self.assertEqual(2, run_instrumentation("C", serial="physical-phone", destination=Path("unused"), invoke=invoke))
        invoke.assert_called_once()

    def test_additional_physical_device_is_rejected_before_gradle(self):
        invoke = Mock(return_value=subprocess.CompletedProcess([], 0,
            stdout="List of devices attached\nemulator-5554\tdevice\nphysical-phone\tdevice\n"))
        code = run_instrumentation("C", serial="emulator-5554", destination=Path("unused"), invoke=invoke)
        self.assertEqual(2, code)
        invoke.assert_called_once()

    def test_missing_or_offline_emulator_is_rejected_before_gradle(self):
        for state in ("", "emulator-5554\toffline\n"):
            with self.subTest(state=state):
                invoke = Mock(return_value=subprocess.CompletedProcess([], 0,
                    stdout="List of devices attached\n" + state))
                code = run_instrumentation("C", serial="emulator-5554", destination=Path("unused"), invoke=invoke)
                self.assertEqual(2, code)
                invoke.assert_called_once()


if __name__ == "__main__":
    unittest.main()
