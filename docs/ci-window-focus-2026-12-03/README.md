# CI window readiness and diagnostic retention — 2026-12-03

Run [216](https://github.com/paulyglocke/Basti-Learning-Adventure-Public/actions/runs/47078897437)
at `ee86a7018854278b3f067831446f2c3815c82103` passed build/browser but failed
Android: 49 cases, 17 failures, no errors. This follow-up changes test infrastructure;
its own hosted confirmation remains pending publication. No Maths learning defect
or historical Compose disposal fix is attributed to it.

## Observed failures

The original [hosted artifact](evidence/hosted-216-android-reports.zip) is preserved
byte-for-byte, SHA-256
`8101f2b0b1855a5a0bb0b06adb95b72c306388d4545c87f22f08d6b30d3babdf`.
[Derived classification](evidence/hosted-216-summary.json) retains each exception.

- 13 cases timed out at the shared capture helper's resumed/attached/focused-window
  predicate: four Maths layouts, two Maths navigation cases, two capture cases and
  five existing learning routes.
- The focus-handoff test timed out waiting for initial focus, before showing its Dialog.
- The diagnostics fixture had no focused resumed Activity at its assertion.
- Both length routes timed out waiting for the app's active accessibility root.

UTP's original log explicitly configures `uninstall_after_test: true`, then
uninstalls both packages before returning to the Python wrapper. The diagnostic
self-test logged a generated report, but the wrapper found its directory absent.
That collection defect is established independently of the foreground failure.

Runs 215 and 216 used the same emulator version, 37.3.10.0, and display profile;
see [environment comparison](evidence/hosted-environment-comparison.json).
The old artifact has no screenshot/window/power dump of the original obstruction.
A locked UI is therefore a reproduced explanation, not a proven observation of
the original hosted device. No unsupported dependency downgrade or longer capture
timeout is used.

## Correction

`scripts/run_android_instrumentation.py` now wakes the explicitly selected emulator,
dismisses keyguard and polls for an awake, unlocked UI before Gradle installs or
runs tests. Failed/unknown readiness exits 2 with observations. It refuses physical,
missing/offline or additional devices. It still runs the original selection once
and preserves Gradle's exit even when supplementary collection fails.

The wrapper passes
`-Pandroid.injected.androidTest.leaveApksInstalledAfterRun=true` for this invocation.
This [AGP option](https://issuetracker.google.com/issues/295039976#comment11)
keeps app-owned diagnostics available until the existing pull completes. It also
retains final window, input, power, Activity and display observations. The existing
always-upload workflow path already includes them. APK retention is scoped to the
wrapper; emulator teardown remains the CI action's responsibility.

Native review capture still requires a single resumed, attached, focused window,
two committed rendered frames and the caller's expected-phase checks. It additionally
requires the target package's active accessibility root, protecting against an old
test window while lifecycle/semantics have already advanced. Window-readiness
timeouts now record JSON/tree/display evidence before fixture teardown. The diagnostic
self-test and initial focus-handoff fixture explicitly wait for the same valid window.
Pixel assertions, controlled delayed draw, repeated transitions and Dialog handoff
remain; no retries, screenshot fallback, test skips or removed learning assertions.

## Reproduction and verification

Only the owned `Basti_Pattern_20261111`, API 35 arm64/Play image, headless SwiftShader,
explicit `emulator-5554` was used. Display was temporarily 1080×1920/density 420,
animations disabled. Hosted CI uses API 35 x86_64/google_apis; this distinction remains.

1. Unchanged capture class first returned 2/3: one saved image was blank white
   rather than the expected red. [Original runner](evidence/local-regression-before.txt)
   and [saved PNG](evidence/capture-transition-0-before.png) are retained. The initial
   installed test APK was inherited from the preceding task; its identity was not
   re-collected before this run. Subsequent tested identities are recorded explicitly.
2. Sleeping/waking while swipe lock was disabled did not induce a lock and the
   unchanged focus case passed. This unsuccessful reproduction is retained and is
   not counted as fail-before evidence.
3. Enabling swipe lock, then sleeping/waking reproduced the exact initial-focus
   five-second timeout, 0/1. [State dumps](evidence/swipe-lock-before-window.txt)
   show keyguard active and NotificationShade holding focus; the Activity still
   resumed. [Original runner](evidence/local-focus-swipe-lock-before.txt).
4. The real new Python preflight cleared that lock; the **unchanged installed**
   focus case then passed 1/1. [Runner and derived result](evidence/local-focus-preflight-only.json),
   [preflight policy](evidence/unlock-preflight/preflight-window-policy.txt).
5. After compiling/installing the capture changes, capture regressions passed 3/3
   and diagnostics self-tests 2/2 through direct AndroidJUnitRunner. These overlap
   the configured selection and are not extra unique coverage.
6. The exact CI wrapper/Gradle path passed both diagnostics cases and pulled 33
   accumulated report files before teardown. [Log](evidence/gradle-targeted.log),
   [collection](evidence/targeted-ci-diagnostics.zip). Accumulated reports include
   prior/induced failures; their existence is not a new runtime failure count.

7. Final exact CI wrapper/Gradle selection passes **49/49**, 245.833s instrumentation
   time, zero failures/errors/skips. [Complete original results](evidence/full-gradle-results.zip),
   [derived summary](evidence/full-gradle-summary.json), [wrapper log](evidence/gradle-full.log)
   and [collected diagnostics/state](evidence/full-ci-diagnostics.zip). It pulled
   36 accumulated report files successfully. This includes all 17 formerly failing
   cases; focused checks overlap these 49 cases.
8. Final assemblies/lint pass: zero errors, seven existing warnings, two information
   findings. Installed APK hashes match the built files. Production APK SHA remains
   `76a8d87f1553e3f03e7c1f62ba2512404cf1ab514f6f517d2a917a456c6f873e`, identical
   to the Maths checkpoint. [Source snapshot](evidence/tested-source.zip),
   [source identities](evidence/tested-source.json), [installed APK identities](evidence/local-installed-identities.json)
   and [build/lint](evidence/build-validation.json) keep this revision reviewable.
9. Four genuine final PNGs are device-hash verified; their saved center pixels match
   red, magenta, green and blue exactly. [Pixel checks](evidence/final-pixel-verification.json).
   Original 88 file paths/bytes, display/animation/rotation/airplane settings and the
   original disabled-lockscreen setting are restored. Generated data remains intact
   in `cache/ci-focus-20261203-generated`; the stable Medium Phone config hash is
   unchanged. [Restoration](evidence/device-restoration.json). The owned emulator
   was gracefully closed; [process and serial absence](evidence/device-cleanup.json)
   are verified. No physical device was attached or targeted.

Final identities, lint and device restoration are recorded
in the validation evidence and current QA/handoff. `full-in-progress-results.zip`
is an explicitly intermediate UTP snapshot taken while the full run was active;
it is not a completed targeted report. Original logs and diagnostic archives retain
their bytes. The integrity manifest excludes itself.

The complete Python helper suite passes 57/57 using the repository's pinned Pillow/
NumPy dependencies in a temporary environment. An earlier run with system Python
failed to import Pillow; that environment failure is retained, not an app regression.
The first sandboxed Gradle attempt failed to open a local socket; the permitted
build then passed. No production code, content, learning state, dependencies,
distribution signing or browser behavior changes in this follow-up. Previous JVM
752/752 and hosted browser evidence keep their original revision/scope; no new
physical/child/TalkBack/switch or audible offline voice acceptance is claimed.
