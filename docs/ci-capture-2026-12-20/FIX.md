# Display-presentation fix

Owner authorised fixing the current failures before commit/push on 20 December 2026. This is a test-infrastructure correction accompanying the locally completed School Start milestone. Production learning content, audio, journals and release signing are unchanged by this capture correction.

## Reproduction

A red full-size Compose host is covered by a temporary nonfocusable gray PopupWindow. The Activity remains focused; semantics and submitted frames are valid. The old helper saves actual gray centre pixels `#FFFAFAFA` and fails the unchanged exact-red assertion (`#FFFF0000`). This deterministically reproduces the failure class observed in hosted run 226; it does not prove which specific splash/window timing produced that historical run.

The original failing [runner](evidence/fix/android-before.txt), [untouched PNG](evidence/fix/before-capture-after-nonfocusable-cover.png), [device hash](evidence/fix/before-captures.json) and [installed APK identities](evidence/fix/before-installed-apks.json) are retained. The final regression dismisses its cover only after an actual mismatch is observed, avoiding a renderer-speed-dependent fixed hold time.

## Correction

`captureNativeDisplayReview` retains its existing last-lambda expected-state API. It settles the caller state, preserves and pauses the Compose test clock, then validates the resumed/focused app window and rendered submissions. It reads a separate current window buffer using public PixelCopy and maps the visible app rectangle between window and screen coordinates. Fresh source rectangles avoid Android's inset mutation.

A genuine UiAutomation full-display screenshot is accepted only when that corresponding content rectangle matches the independent window buffer **exactly**, with the same window identity and geometry. No fixture's expected color enters this comparison. Rejected display bitmaps are observations inside one bounded presentation wait; neither a failed correctness assertion nor a failed test is retried. Frame progress and PixelCopy share the remaining five-second comparison deadline. Unsupported/copy/timeout failures remain failures.

The first mismatch retains original full-display pixels, the separately labelled window reference, rectangle/window IDs and bitmap config/color spaces in the CI diagnostics directory. The accepted PNG is the entire unchanged display capture, including its system bars. No reference substitution, painting, cropping, tolerance or bitmap editing makes it pass. Pixel-assertion failures also retain their original PNG/values for upload, closing the evidence gap seen in run 226.

Every reference/rejected bitmap is released. Pending PixelCopy owns cleanup on timeout or interruption; a completed copy is disposed by its caller. The original clock mode is restored in `finally`, including caller assertion failures. Continuously changing non-Compose content is not silently frozen or accepted; failure to establish the exact presentation condition times out.

Android documents [frame commit as submission rather than guaranteed visibility](https://developer.android.com/reference/android/view/ViewTreeObserver#registerFrameCommitCallback(java.lang.Runnable)), and [PixelCopy as reading the most recently queued window buffer](https://developer.android.com/reference/android/view/PixelCopy). All APIs remain inside Android tests; the app's minimum SDK and runtime have not changed.

## Verification

The cover regression and unchanged repeated-transition/delayed-draw/focus cases are joined by a negative blue-render/red-expectation control. The synchronizer accepts real blue pixels, and the independent red assertion still throws. A caller-failure test preserves the exact original exception and restores both initial clock modes. Independent engineering review checked rectangle mapping, exact strip comparison, ownership races, last-lambda compatibility and deadline propagation.

An initial compile attempt used a hidden View accessor; the implementation was corrected to public AccessibilityNodeInfo.windowId. The original failed build log is retained. The first seven-case selection passed before final timeout/interruption hardening; the final focused selection passed **8/8** and adds caller-failure coverage.

Final local validation: **780/780 JVM tests**, final debug app/test builds and lint passed; full configured Android selection **150/150 passed**, zero failures/errors/skips, in 13m22s. An earlier 149-case run on the first candidate failed two existing route tests because the original dedicated emulator data contained zero-byte session files and route changes did not show those ViewModels. Both issues were fixed; those two route tests passed directly and the final full run passed. Final reports and APK identities are linked from the [follow-up investigation](README.md). Browser (63/63), Python (57/57), release guards (6/6), and process recovery probe (6/6) also passed. All 89 original emulator files/settings were restored and verified.

The final local checks are complete. Hosted push run 227 on
[`1b3bf10`](https://github.com/paulyglocke/Basti-Learning-Adventure-Public/actions/runs/50777705175)
passed build, browser and Android instrumentation; distribution was skipped by
its workflow gate.
