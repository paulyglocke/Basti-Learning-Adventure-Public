# Review screenshot timing — 2026-11-30

Test-only follow-up to the [artwork review](../artwork-ci-diagnostics-2026-11-27/README.md).
Baseline `340a1912bc5a5b1ec1ed34fafe55edb9ca1c270f`, initially clean main.
The owner requested the next task after the proposed screenshot-timing repair.
No new commit/push requested. No agents.

## Defect and correction

`captureNativeDisplayReview` previously waited for Compose idle and Android message
queue idle, then took a genuine UiAutomation display screenshot. Those waits can
finish while the compositor still has the preceding screen. The previous review's
English chooser file actually contained Home and was excluded from visual acceptance.

A new regression reproduces the gap without changing the app: a full-size red fixture
has displayed semantics, but the original helper saves a pale previous frame. The
original two-case selection passes 1/2. Its delayed-draw case happened to pass; only
the repeated-transition case fails in this recorded run. Preserve that distinction.
[Original runner](evidence/local-regression-before.txt),
[original bad PNG](captures/before/capture-transition-0.png),
[original source/APK identities](evidence/before-identities.json).

The shared helper now resolves the single resumed/focused attached Activity window,
requests drawing and waits for two actual frame-commit callbacks, bounded to five
seconds each. It unregisters callbacks on completion/failure. A detached, unfocused,
non-hardware-rendered or unsupported host fails explicitly. This review path requires
API 29+ hardware rendering; the app's API 23 minimum and runtime are unchanged.
SwiftShader supplies the emulator's graphics backend while the Android View remains
hardware accelerated.

[Android documents frame-commit callbacks](https://developer.android.com/reference/android/view/ViewTreeObserver#registerFrameCommitCallback(java.lang.Runnable))
as rendered buffer submission, which is stronger than message-queue idle or an
animation callback. A submission alone does not guarantee immediate display visibility.
The second submission and actual saved-pixel regression are part of this correction's
verification, not a claim that arbitrary future animations are frozen by the helper.
No fixed sleeps or screenshot retries are added.

The helper also accepts a caller-owned expected-phase assertion before/after capture.
Same Amount checks chooser, active artwork or completion semantics at those points;
its original image counts/readiness bounds and later behavior assertions remain.
Genuine PNGs retain the full display, system bars and original pixels. No painting,
colour replacement, cropping or image editing is used to make evidence pass.

## Verification

- Original helper: two cases, one failure; white/pale pixels saved instead of red.
- Corrected helper: 2/2 pixel cases passed. Tests cover a 12-pre-draw deferral after
  semantics change, then eight rapid colour/phase changes. [Strict result](evidence/local-regression.json).
- Real Same Amount route: 1/1 passed, including both ranges, moved/retry/solved,
  completion, German switch/recreation and progress assertions. [Result](evidence/local-route.json).
- Complete configured selection: 42/42, zero failures/errors/skips, 245.594s.
  [Raw runner](evidence/local-configured.txt), [strict summary](evidence/local-configured.json).
  The focused two pixel cases and one route repeat cases in this selection; do not
  add those counts as unique coverage.
- Both APK assemblies/lint passed; lint 0 errors, 7 warnings, 2 information.
  [Build](evidence/build2-fix.log), [lint summary](evidence/build-validation.json).
- Production APK bytes remain `fa0b72de989893050dcc8327ecbfae7c5cddd744760754ee845f8a66fb52ed33`.
  [Identities](evidence/built-apks.json). No new JVM/browser run is claimed for this
  test-only change; the unchanged runtime's prior 751/751 JVM is baseline evidence.
- Future CI prepends the new two-case class and preserves all previous 26 classes'
  relative order: 27 classes / 42 expected cases. [Selection](evidence/ci-selection.json).

[Hosted run 214](https://github.com/paulyglocke/Basti-Learning-Adventure-Public/actions/runs/46016034365)
passed for baseline `340a191` (build, Android instrumentation and browser jobs;
distribution skipped). [Run metadata](evidence/hosted-214-source.json),
[job results](evidence/hosted-214-jobs.json). This closes
the previous artwork candidate's hosted gate at that revision. It is not a hosted
result for the current uncommitted capture helper. Historical Compose disposal
and physical/child/assistive/audible-voice acceptance remain separate.

## Artifact and device safeguards

Only the owned Basti_Pattern_20261111/API 35 arm64 software-rendered AVD is used,
explicit serial emulator-5554, 1080×1920 / density 420 / animations disabled.
All 88 original app files/settings were copied intact/hash-verified before testing.
No wipe, uninstall, app-data clear or stable/physical-device data access.
Restoration/shutdown complete: all 88 original file paths/bytes hash-match, settings
match (including null animator scale), and original Medium Phone config hash is
unchanged. Generated data is retained in cache/review-capture-20261130-generated.
The owned emulator was closed gracefully and its process/serial absence verified.
[Restoration](evidence/device-restoration.json), [shutdown](evidence/device-cleanup.json),
[installed artifact identities](evidence/local-installed-identities.json).

Before-regression captures contain only this task's three fresh fixture PNGs.
Incidental older Conservation pulls were moved to a temporary archive, not treated
as newly captured evidence. Final collection selects fresh fixture/Conservation
route images and excludes old component-layout files. Device SHA-256 hashes
match all 23 pulled PNGs: three before-regression and 20 final (10 fixtures / 10 real
route phases). [Before hashes](evidence/captures-before.json), [final hashes](evidence/captures-final.json). Older files, filenames and semantics alone are insufficient
visual acceptance. The old incorrect capture remains preserved in its original review.

[Gallery](index.html) and [visual observations](evidence/visual-review.json): nine
images visually reviewed, including the stale pale/red fixture comparison, English
and German choosers with three dinosaurs, moved/retry/solved/completion phases.
The route captures retain actual scroll positions, so some controls/prompts extend
outside individual viewports. This is screen/phase verification, not a new layout
or physical-acceptance claim. The other final images are device-hash verified but
not individually visually reviewed.

The collected diagnostics directory includes old reports and the deliberate missing
artwork fixture from the passing diagnostic self-test. Those accumulated reports
are not new production failures in the 42/42 run. Original raw logs, PNGs, XML and
before-correction source are preserved verbatim; scoped Git attributes prevent
line-ending conversion from breaking recorded evidence hashes.
