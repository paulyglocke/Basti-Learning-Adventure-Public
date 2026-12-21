# GitHub run 226 — screenshot regression

## Follow-up fix — 21 December 2026

The original run 226 evidence below remains unchanged. The capture failure was
reproduced locally by covering the red fixture with a nonfocusable, nontouchable
gray `PopupWindow`: a real display screenshot returned gray while a current-window
`PixelCopy` returned red. The test synchronizer now compares the entire app window
region against the genuine full-display screenshot until exact pixels match, with
a bounded deadline and cleanup for abandoned callbacks. It does not paint, crop,
substitute or weaken the saved screenshot or the caller's independent expected-pixel
assertion. The local negative control still proves a genuinely blue screen fails an
independent red assertion.

The first final full emulator run found two separate route failures. Both route
tests were waiting forever because the original dedicated emulator already held
zero-byte `events.bin` placeholders, and Home route changes did not mark the Verbs
Quiz or Number Bonds view models visible. Zero-byte journals now initialize as an
empty store, covered by a JVM regression test, and route changes update visibility.
The two previously failing route tests pass together. The final 150-case emulator
selection passed with zero failures. The Gradle wrapper finished successfully in
13m22s; final JUnit reports are archived in
[`full-ci-final-results.zip`](evidence/fix/full-ci-final-results.zip), and the
complete wrapper log is [`full-ci-wrapper.log`](evidence/fix/full-ci-wrapper.log).
The installed app/test APK hashes matched local artifacts and are recorded in
[`final-installed-apks.json`](evidence/fix/final-installed-apks.json). Original
emulator files/settings were restored and verified. Hosted push run 227 on
[`1b3bf10`](https://github.com/paulyglocke/Basti-Learning-Adventure-Public/actions/runs/50777705175)
passed build, browser and Android instrumentation; distribution was skipped by
its workflow gate. The original run 226 failure is fixed in the reviewed commit.

Checked at the owner's request on 20 December 2026, before committing/pushing the local School Start milestone. Read-only GitHub investigation; no workflow rerun or remote change.

## Confirmed

[Build Android APK run 226](https://github.com/paulyglocke/Basti-Learning-Adventure-Public/actions/runs/50492055960), manually triggered 19 December at 13:17 UTC, used published commit `3f6f151be4369fee0de23c630d1dcbf757d168cf`. The same commit passed [push run 225](https://github.com/paulyglocke/Basti-Learning-Adventure-Public/actions/runs/50287111416) on 18 December. The new uncommitted School Start code is absent from both runs.

- **build: passed**, including unit/build/release-guard checks and development APK upload.
- **browser-tests: passed**.
- **android-instrumentation: 120 passed, 1 failed, 0 errors, 0 skipped**; 121 cases completed.
- **distribution: skipped** because its required instrumentation gate failed.

Failure: `NativeReviewCaptureTest.repeatedTransitionsCaptureTheCurrentPixels`, at `capture-transition-0`. The saved screenshot's centre was `#FFFAFAFA` (light gray), expected `#FFFF0000` (red). The failure comes from the test helper regression's exact pixel assertion, not a compilation error. The delayed-draw and transient-focus tests passed.

## Original interpretation (recorded 20 December)

This is consistent with the previously documented intermittent gap between a resumed/focused Compose host, submitted render frames and the pixels visible to UiAutomation screenshot capture. The helper currently checks an attached/focused resumed app window and waits for two frame-commit callbacks; those submissions do not establish an absolute compositor-presentation guarantee. Similar pale first captures were recorded in the [30 November](../review-capture-2026-11-30/README.md) and [3 December](../ci-window-focus-2026-12-03/README.md) investigations.

The hosted report proves the pixel mismatch. It does **not** prove which exact splash/window/compositor timing produced it. The uploaded artifact contains the failed test logcat and complete JUnit XML, but does not contain its `capture-transition-0.png`; a single asserted pixel cannot establish the entire image. The follow-up above supersedes the original “no reproduction or fix” status; that statement was accurate at the time of this check.

Before publication, verify the hosted gate on the newly pushed commit. The final local 150-case emulator run includes the capture regression, route fixes and the empty-store regression.

## Evidence

[Job/step summary](evidence/github-summary.json), [raw failure excerpt](evidence/job-failure-excerpt.txt), [original hosted JUnit XML](evidence/hosted-junit.xml), [failed-test logcat](evidence/failed-test-logcat.txt) and [artifact file hashes](evidence/artifact-files.json). Original downloaded archive remains outside the repository at `/private/tmp/basti-ci-226-instrumentation.zip` (artifact 17312326468). No signed download URLs or credentials are stored in the repository.
