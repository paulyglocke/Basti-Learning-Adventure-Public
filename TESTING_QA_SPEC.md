## School Start plus capture, session storage and route corrections — 2026-12-21

Final app/test assemblies and lint pass; JVM **780/780** and the full configured
Android selection **150/150** pass with zero failures/errors/skips. It includes the
School Start and Vocabulary artwork cases, the nonfocusable-cover stale-display
reproduction, a genuine wrong-color negative assertion, exact saved full-display
captures and failure cleanup. Capture synchronization uses public PixelCopy only
as a current-window reference and accepts a genuine UiAutomation display screenshot
only after its complete app region exactly matches; it has a bounded deadline and
interrupt-safe bitmap cleanup. No expected-color oracle, crop, tolerance, painting,
fixed transition delay or weakened assertion is used. A zero-byte checkpoint now
initializes as empty and has a JVM regression. Verbs/Number Bonds route changes
configure and show their owners; their two formerly timing-out route tests pass.
Installed app/test hashes match the final local APKs and all 89 original emulator
files/settings were restored. [Full local report and historical run 226 evidence](docs/ci-capture-2026-12-20/README.md).
Hosted push run 227 passed build, browser and Android instrumentation; distribution
was skipped by its workflow gate. No clinical, physical-device, assistive-technology
or audible-output acceptance is inferred.

## Say it first — locally verified 2026-12-18

Full JVM **768/768**, both APKs/lint pass (0 errors/7 warnings/2 informational).
Focused Android **22/22**, full configured plus EN/DE Home routes **120/120** pass,
no failures/errors/skips. CI adds eleven cases (118 configured). Coverage includes
all nouns/counts/phases, hidden model semantics/speech, reveal/hide/skip, stale
button guards, eight enlarged bilingual layouts, actual framework phase/reveal
restoration and language/Options origin, no fabricated progress, unchanged existing
recognition checkpoints, owned cancellation/late callbacks and lazy OFF. Initial
invalid-word JVM failure is retained; no timeout/assertion relaxation. Six final
PNG hashes match the device; four final UI captures inspected. After interruption,
source/APK/PNG hashes still match and all 89 original emulator files/settings were
restored and verified. Hosted candidate/physical/child/assistive/audible/upgrade/
process-death acceptance remains separate; no spoken correctness is inferred.
[Scope, evidence and gallery](docs/noun-say-2026-12-17/README.md).

## One and Many — locally verified 2026-12-17

Owner-requested everyday singular/plural starter passes full JVM **763/763**, both
APKs and lint (0 errors/7 warnings/2 informational). Focused Android **11/11** and
full configured plus EN/DE Home routes **109/109** pass; CI adds eleven cases
(107 configured). Eight 2×-text phone/short/tablet fixtures, both actual round
lengths with Options/language/recreation/wrong/correct/completion, and owner audio/
restore checks reuse the shared boundaries. Every Home entry is recreated in both
languages. Six genuine final PNGs are device-hash verified; four final UI captures
and all six source illustrations were visually reviewed. All 89 original emulator
paths/bytes/settings restored. Initial compiler/fixture failures remain separate;
no timeout extension or assertion removal. Hosted/physical/child/assistive/audible/
upgrade/process-death acceptance is not claimed. Optional speaking is unscored;
picture recognition is not evidence of spoken plural production or broader mastery.
[Exact scope, failures, source/APK identities and gallery](docs/noun-number-2026-12-17/README.md).

## Controlled process-death probe — 2026-12-15

Published Options APK `6813f20` matches the tested installed SHA-256; hosted run 220
passed. External API35 owned-emulator cases **6/6** pass: Counting Tray/Build 5/Build 10
in EN/DE, one unsubmitted addition, real Options entry, background STOPPED/saved
Bundle, app-UID SIGKILL, absent old PID, different new PID, same task, restored Options
origin and unchanged journal/shared-progress bytes. Pure probe guards **6/6** pass
and are added to CI; the process matrix itself is not a hosted CI result. Application
code is unchanged. Earlier fixture failures remain qualified separately. All 89
original files/settings restored. Physical/low-memory/in-flight-write/completed-state,
child/assistive/audible/upgrade gates remain separate.
[Exact results, provenance, unsuccessful attempts and screenshots](docs/process-recovery-2026-12-14/README.md).

## Options presentation — verified 2026-12-13

Local JVM **754/754**, both debug APKs and lint pass (0 errors, 7 warnings,
2 information). Final focused emulator **19/19**, no failures/errors/skips, covers
eight new layout cases, one new settings/partial-round recovery route, existing
support-text settings, Maths/native/legacy compatibility and startup. Earlier
strict text and exact-pixel fixture failures are retained and distinguished.
Six device-hash-verified captures; two visually reviewed. Raw elapsed time includes
host/session pause and is not a performance result. Hosted candidate and physical/
child/assistive/audible acceptance remain pending. Preceding hosted run 219 passed.
[Review, source/APK identities and original/final evidence](docs/options-2026-12-11/README.md).

## Construction guidance — 2026-12-11

Local JVM **754/754**, both APKs/lint pass (0 errors, 7 warnings, 2 information).
Final Android **18/18**, zero failures/errors/skips: twelve large-text bilingual
examples (German larger-hints enabled), two tray component cases, real Build 5/10
route, EN/DE tray navigation/recovery and startup. Earlier focus failures coincide
with a visible System UI ANR and remain preserved separately. Shared model help
records hint support without attempts/placements; saved work survives Options and
recreation. Physical/child/assistive/audible/hosted candidate acceptance remains open.
[Review, raw failures/results and screenshots](docs/maths-guidance-2026-12-11/README.md).

## Home-card reading width — 2026-12-10

Local build/both debug APKs/full JVM 752/752/lint pass (0 errors, 7 warnings,
2 informational findings). Focused emulator 17/17 passes: ten EN/DE card layouts,
four Maths sections, two production navigation/restoration cases and startup.
Original word-break and fixture-name failures are retained. All 89 preserved files
and pre-interruption settings restored; no physical acceptance claim.
[Review, screenshots and raw evidence](docs/home-cards-2026-12-04/README.md).

# Testing and QA Specification

## Role and completion rule

This document defines verification and feature completion gates. [NATIVE_ARCHITECTURE_SPEC.md](NATIVE_ARCHITECTURE_SPEC.md) owns runtime/recovery contracts; [CONTENT_DATA_SPEC.md](CONTENT_DATA_SPEC.md) owns data invariants; [UX_NAVIGATION_SPEC.md](UX_NAVIGATION_SPEC.md) owns interaction behavior. Apply the domain rules in [PROGRESS_TRACKER_SPEC.md](PROGRESS_TRACKER_SPEC.md), [GAME_DESIGN_SPEC.md](GAME_DESIGN_SPEC.md), [VOICE_AUDIO_SPEC.md](VOICE_AUDIO_SPEC.md) and [ART_DIRECTION.md](ART_DIRECTION.md).

**A feature is not done only because it builds.** Record evidence for its behavior and relevant device risks. A code-complete slice awaiting required hardware checks must be labelled as such, not fully verified or eligible for legacy removal.

## Current consolidation status — 2026-12-03

Published `ee86a70` failed [hosted run 216](https://github.com/paulyglocke/Basti-Learning-Adventure-Public/actions/runs/47078897437):
Android 32/49 passed, 17 failed (13 shared focused-window waits, initial focus,
diagnostic fixture focus and two active-root waits); build/browser passed.
The [CI readiness follow-up](docs/ci-window-focus-2026-12-03/README.md) preserves the
original ZIP. A controlled swipe lock reproduces the initial five-second timeout;
the new explicit wake/unlock preflight clears it and the unchanged case passes.
The original hosted obstruction was not retained, so its exact cause is qualified.
UTP uninstall-before-pull is established in its log; the wrapper now retains APKs
through collection and records window/power/input/Activity/display observations.
Capture retains focus/frame/pixel checks, adds active-package readiness and reports
window timeouts before teardown. Its own hosted confirmation remains pending.

Correction verification: exact wrapper/Gradle selection **49/49**, 245.833s, zero
failures/errors/skips; all 17 formerly failing cases included. Full Python57/57,
final assemblies/lint pass (0 errors, 7 existing warnings, 2 information); installed
APK hashes match, runtime APK unchanged. Four saved capture colors pass actual-pixel
checks. Original 88 app file paths/bytes and settings/lockscreen state restored,
generated data retained, stable Medium Phone config unchanged, owned emulator closed
and process/serial absence verified. These are local
API35 arm64/Play emulator results; hosted API35 x86_64/google_apis is still pending.

[Hosted run 215](https://github.com/paulyglocke/Basti-Learning-Adventure-Public/actions/runs/46645638042)
passed for `69cbe3e`: build, Android instrumentation and browser jobs; distribution
skipped. This confirms the published [capture correction](docs/review-capture-2026-11-30/README.md).
The earlier [artwork correction](docs/artwork-ci-diagnostics-2026-11-27/README.md)
and original failed runs retain their recorded scope. Historical Compose disposal
remains open; a green run does not attribute every previous failure.

[Maths browse sections](docs/home-maths-2026-12-01/README.md) preserve all 20 existing
IDs/routes, learning journals/progress and the flat 36-entry All Activities list.
Full JVM 752/752, both debug APKs/lint, four component layout cases, two production
EN/DE keyboard/partial-round/language/Options/recreation cases and retained Numbers
DOM/question restoration pass locally. The final configured Android selection
passes 49/49 (233.227s, zero failures/errors/skips); focused cases overlap it, while
the retained Numbers check is separate. New test-fixture failures
(keyboard-mode setup, then reading a directory journal as a file) remain preserved;
corrected checks retain actual focus/Enter and path/byte comparisons. No production
bug or weakened learning assertion is attributed to those fixture corrections.
The full run also exposed immediate screenshot focus checking after a handoff, then
unconditional scrolling of fixed completed-round restart controls. Fail-before
focus evidence and both failed selections are preserved; bounded window readiness
and conditional scrolling retain the focused-window, actual-pixel, displayed/click
and original learning assertions. The controlled focus test and repeated completed
Verbs/Build 5/10 routes pass separately and in the final selection.

Component captures use explicit window/density/font overrides; production captures
use MainActivity. Current-version browse position is checked across Options and
recreation, while old pixel offsets may land on a different card after regrouping.
Twenty-one final genuine PNGs are device-hash verified; nine visually reviewed.
Component fixture hosts omit production insets and existing 2× card-word wrapping
still needs separate polish. Original 88 file paths/bytes/settings were restored,
generated data retained, owned emulator closed. That Maths candidate was subsequently
published as `ee86a70`; its failed hosted run 216 and correction are recorded above.
No new browser
suite, full all-Home route matrix, physical/child/TalkBack/switch or audible offline
voice result is claimed. [Current inventory](docs/ACTIVITY_ACCEPTANCE.md) and
[device batch](docs/DEVICE_ACCEPTANCE_BATCH.md) retain those acceptance distinctions.

## One More / One Less starter (2026-11-12, locally verified)

Four add-one/take-one-away configurations within 5/10 use canonical animals,
pinned initial groups, reversible exploratory edits, bounded multi-step Undo,
explicit zero and changed-quantity Check submissions. Equivalent rearrangements
of an unchanged wrong count cannot re-score. Success locks until Next; Help
changes no objects or success evidence. Independent journals retain exact tasks,
masks, undo history, support and pending shared progress.

- PASS — full JVM **704/704**, zero failures/errors/skips; both debug APKs and
  lint (0 errors, 7 existing warnings, 2 informational findings).
- PASS — new actual route/owner **2/2**: all four configurations completed in
  5/10/5/10 rounds; Options/language, edited/wrong/locked recreation, Undo/Help,
  zero, exact 34 attempts/four completions, navigation and shared balloons. Owner
  checks lazy OFF, late configuration results, cancellation and silent restore.
- PASS — final phone **4/4** and tablet **4/4** component layouts: every mode/range
  at both start boundaries, EN/DE, 1×/1.5×/2×, portrait/landscape, keyboard, Undo,
  zero, >=48dp targets, constant slots and fixed reference visibility.
- Qualified — combined selection **33/34**, including all 26 focused-CI cases plus
  layouts, Counting Tray and bilingual 32-entry Home. One old German portrait
  Wash Hands image wait timed out; unchanged isolated Wash Hands **4/4** passed.
  Original failure retained; no root cause/fix or clean single 34-case pass claimed.
- Repaired fixture — first tablet **3/4** measured before window rotation settled.
  Only the new layout test now awaits actual decor/Compose geometry. Original
  assertions retained; final phone/tablet pass on the identical runtime/app APK.
- Runner qualification — property/install/discovery failures ran no app tests.
  Same AVD restarted without a wipe; final layouts used direct AndroidJUnitRunner.
  Raw status text and labelled derived JSON summaries retained, not fabricated
  Gradle XML. Initial/final test APK identities are distinct; app/source identical.
- Reviewed — representative chooser, edited/solved/zero/reward, final phone 2×,
  tablet ordinary-text and German 2× captures. Gallery contains 54 genuine images,
  clearly separating actual production routes and component tests. Tablet is an
  emulator display override, not physical-device evidence.

[Review, raw evidence and artifact identity](docs/one-more-less-2026-11-11/README.md).
Original display/airplane settings were restored and the emulator gracefully closed;
original Medium Phone config hash is unchanged. The owner subsequently requested
committing and pushing this checkpoint on 2026-11-12; retained evidence describes
pre-commit local validation.
No new browser suite/hosted run/full app instrumentation claim. Physical S24/Fire,
actual TalkBack/switch, child comprehension, installed offline voices and signed
upgrade remain NOT RUN — owner-managed checks. No legacy removal follows.

## Pattern Builder starter (2026-11-11, local verification)

AB, AAB and ABC construction alternate canonical animal and native shape contexts
in saved 5/10-question rounds. Given examples remain visible while work scrolls.
Repeated symbols are intentional; the existing unique-item sequencing contracts
remain strict. Only a complete changed Check records an attempt. Unchecked edits,
Undo and pronunciation are unscored; Help models the unit without completing it.

- PASS — full JVM **689/689**, zero failures/errors/skips; both debug APK
  assemblies and lint (0 errors, 7 existing warnings, 2 informational findings).
- PASS — final focused API 35 phone **10/10**, zero failures/errors/skips:
  Pattern route/owner, four layouts, startup and three sweep navigation cases.
  Actual UI completes all three rules in 5/5/10-question rounds and verifies
  partial/wrong/locked restoration, real Options/language changes, separate
  pronunciation, Help, exact shared progress, navigation and balloon rewards.
  Owner checks cover lazy Sound Off, late configuration results, fresh-owner
  silent restore and canceled background speech. Layout checks cover all six
  rule/context combinations in EN/DE at 1×/1.5×/2×, portrait/landscape, keyboard,
  constant placement size, >=48dp targets and fixed reference visibility.
- PASS — **4/4 separate tablet** layout cases on the same source/APKs, zero
  failures/errors/skips. Tablet dimensions use emulator display overrides.
- Reviewed — representative chooser, partial/retry, animal/shape solution,
  reward, ordinary-text tablet and German 2× phone/tablet captures. The gallery
  contains 49 genuine screenshots and distinguishes production routes from
  component tests. This does not claim individual visual review of every image.

The configured CI gate contains 24 selected cases; this local 10-case selection
does not claim all 24 or complete app instrumentation. Retained web runtime was
unchanged; no new browser run is claimed. The earlier pre-refinement 10/10 and
emulator infrastructure failures that ran zero app tests are preserved separately.
Current source/APK hashes and raw reports are in the
[Pattern review](docs/pattern-builder-2026-11-10/README.md).
Test display/airplane settings were restored and the emulator was gracefully
closed. The original Medium Phone configuration hash is unchanged; its userdata
and physical devices were untouched. The owner subsequently requested committing
and pushing this checkpoint on 2026-11-11; retained evidence describes local
pre-commit validation, not hosted checks for the new commit.
Physical S24/Fire, actual TalkBack/switch use, child comprehension, installed
offline voice quality and signed upgrade acceptance remain NOT RUN —
owner-managed checks. No legacy removal follows from these emulator results.

## Memory Pairs starter (2026-11-10, locally verified)

Animal picture and numeral ↔ quantity matching use one semantic state machine and
six independent configurations (4/6/8 cards). Tests cover hidden-card semantics,
constant target size through reveal, deliberate two-card selection, retained
mismatch/model phases, Help/Replay accounting, exact turns, real Options/language
recreation, independent journals, completion and shared balloons. Board size is
independent of the global 5/10-question setting.

- PASS — full JVM **675/675**, browser **63/63**, both debug APK assemblies and
  lint (0 errors, 7 existing warnings, 2 informational findings).
- PASS — final focused API 35 **6/6**, zero failures/errors/skips: actual UI
  completion of all six configurations, restoration/translation, lazy Sound Off,
  silent fresh-owner recovery, late configuration races and four EN/DE phone
  layouts at 1×/1.5×/2×, portrait/landscape, keyboard and >=48dp targets.
- PASS — **4/4 separate tablet** layout cases on the same production source.
- PASS — existing startup/sweep/verbs/bonds/Wash Hands/Vocabulary/Prepositions and
  bilingual 30-entry Home regressions **22/22** in the retained combined run.
  That run was 27/28 overall due to the new route's PixelCopy capture timeout.
  The final focused 6 switched only the capture helper to actual Android display
  screenshots and passed; runtime source/APK identity is recorded. This is not
  a clean single28-case run or full app-wide instrumentation claim.
- Reviewed — representative chooser, animal/quantity match, reward, ordinary-text
  phone and German 2× tablet screenshots. All41 genuine captures are in the gallery;
  component/scrolled captures are labelled. An actual card-height shift found in
  review was repaired and has layout regression checks. The initial focused 5/6
  fixed-control test-scroll failure and later PixelCopy report are retained.

See [the review, gallery and exact evidence](docs/memory-pairs-2026-11-09/README.md).
Emulator display/airplane settings were restored and it is closed. Physical
S24/Fire, actual TalkBack/switch, child comprehension, installed offline voice
quality and signed upgrade acceptance remain NOT RUN — owner-managed checks.
The prior hosted build/Android jobs passed; browser setup failed on unsupported
Ubuntu 26.04. The browser job now pins supported 24.04; hosted confirmation of
this local change requires a future push. Work remains local/uncommitted.

## Native verbs, concrete number bonds and CI repair (2026-11-09, local)

Code and local automated/visual verification are complete from baseline `9397155`.
The new native routes cover all 53 Verb Explorer lessons, Animal Actions and
separate Build 5/Build 10 concrete boards. Legacy saved WEB rounds remain supported.
Physical acceptance is pending; this checkpoint does not authorize legacy removal.

- PASS — full JVM **663/663**, retained browser **63/63**, both debug APK assemblies,
  and lint (0 errors, 7 existing warnings, 2 informational findings).
- PASS — combined API 35 selection **30/30**, including all 20 current focused-CI
  cases, Home routing, all 53 lessons in both languages, four teaching pictures,
  lifecycle/recreation, question/choice/lock preservation, Hint/speaker semantics,
  both number-bond levels and exact placements, rewards, audio ownership and renderer
  bounds/water checks. This is selected coverage, not full app instrumentation.
- PASS — four phone and **4/4 separate tablet** layout configurations cover EN/DE,
  1×/1.5×/2× text, portrait/landscape, keyboard, minimum targets and reachability.
- PASS — authored/generated catalogue consistency, 689 deterministic native/legacy
  motion comparisons, 39 offline atlases / 264 source cells and packaged/source
  adapter equality. Legacy Sound Off preferences have a regression check.
- Reviewed — all 53 Android-renderer storyboards. The gallery distinguishes these
  exports from 38 actual UI captures and labels component/scrolled examples.
- Repaired — the hosted Options lookup failure now waits for actual matching and
  overlay semantics. Larger local runs also exposed recursive Compose scrolling
  and orientation/recreation assumptions in fixtures. Strict checks remain intact;
  earlier failures and final clean results are retained in the evidence directory.

See [the review and exact evidence](docs/native-verbs-bonds-2026-11-07/README.md).
Testing used a separate API 35 AVD; its temporary airplane setting and display
were restored, and it is closed. No physical phone was touched. Physical S24/Fire,
actual TalkBack/switch use, child comprehension, installed offline voice quality
and signed in-place upgrades are NOT RUN — owner-managed acceptance. New work
remains local/uncommitted; hosted GitHub CI has not run on this revision.

## UX Refresh Phase 4B — Seasons chooser and content-first Explore (committed 2026-10-20)

The Days & Seasons route now opens a dedicated bilingual Seasons chooser. Its
Explore action opens the existing Seasons learning route; eight practice modes
remain directly available from grouped chooser cards. The existing nine phase
titles, season order, illustrations, answer behavior, feedback, hints and voice
behavior remain in place. Back from a phase returns to the chooser and chooser
Back returns to Days & Seasons. Existing Seasons journals/checkpoints and the
Months-owned Seasons Wheel and Sort Months into Seasons paths are unchanged; no
progress-format migration or wheel-geometry change was made.

- PASS — focused Seasons JVM **61/61** and full JVM **555/555**, zero
  failures/errors/skips. `assembleDebug`, `assembleDebugAndroidTest`, `lintDebug`
  and `git diff --check` passed. Lint reports 0 errors and 5 existing warnings.
- PASS — complete API 35 Seasons package **42/42**, zero failures/skips, including
  chooser EN/DE, font scales 1×/1.5×/2× and form-factor coverage, all nine actual
  phase destinations, keyboard activation, Options/language return, recreation,
  saved session, and progression restoration. One earlier full run had a single
  checkpoint byte-length mismatch (6034/6035); the focused test and subsequent
  complete reruns passed. Treat this as an observed intermittent comparison
  failure whose cause was not established.
- PASS — complete Months-package API 35 instrumentation **185/185**, zero
  failures/skips after the shell-route changes. App-wide instrumentation was not
  run. The 14-screenshot gallery covers chooser and Explore in EN/DE, German 2×,
  practice, tablet layouts, Options return and the shared Months/Seasons activity.
  The genuine short-landscape Explore screenshot is **2400×1080** and shows the
  existing artwork, selected season, description, replay and answer controls;
  lower choices remain scroll-reachable. Rotation is locked only after screen
  navigation to avoid UiAutomator restoring portrait orientation. The corrected
  image is in the gallery and has been visually inspected.
- Physical-device, actual TalkBack, switch-access, child-usability and offline
  voice acceptance remain **NOT RUN — owner-deferred**. UX-ANR-01 remains
  independent. See [the Phase 4B review](docs/seasons-phase4b-review/REVIEW.md)
  for the inventory, changed paths and visual evidence.

Phase 4B implementation commit `b516b0bc80b34900cc04d1507440db0bafaca888` is
pushed to `main`. The invalid landscape evidence and stale status wording were
corrected in commit `24de69103af3d79dc1966eb93b3bfd49b8ec2556` with Phase 4C.
See [SESSION_HANDOFF.md](SESSION_HANDOFF.md).

## UX Refresh Phase 4C — Wilma’s Week chooser and Explore (2026-10-21, committed)

The Days & Seasons Wilma entry now opens a bilingual chooser. Explore is the
prominent first action, with direct cards for the other five existing modes.
Explore removes the mode catalogue from its learning screen and gives the
existing Wilma/week artwork, selected day and controls the main space. The
six canonical modes, weekday order/colours, question generation, feedback,
completion, audio policy, asset files and persistence identities/formats remain
unchanged. A narrow wide-screen layout defect found in the tablet screenshot was
corrected by grouping Explore copy so the artwork and heading render beside it.
The Phase 4B screenshot/status correction remains separate and uncommitted.

- PASS — focused Wilma chooser instrumentation **24/24** on API 35 across English
  and German, 1×/1.5×/2×, phone/short landscape/tablet configurations. The
  Wilma route/restoration test passed **1/1** in the complete run and exercises
  all six actual mode destinations, Options/language, Home, recreation and saved
  session preservation.
- PASS — full JVM **555/555**, with **24 Wilma-related JVM cases**; Android-test
  Kotlin compilation, debug build, test APK assembly, `lintDebug` and
  `git diff --check` pass. Lint reports 0 errors, 5 existing warnings and 2
  informational findings.
- PASS — complete API 35 app instrumentation **567/567**, zero failures or
  skips, via the installed AndroidJUnitRunner. This included the Months and
  Seasons regression suites and all Wilma modes, chooser layout cases, route,
  restoration and production navigation. The first complete Gradle run exposed
  five stale test expectations (four removed Seasons `learn` tag checks and one
  `MONTHS` vs `MONTHS_CHOOSER` route expectation); both test files were corrected
  to match the already-committed routes/screens. Gradle's later device installer
  returned `INSTALL_FAILED_INSUFFICIENT_STORAGE` with 1.2 GB data free, so the
  final complete run used direct APK installation and `adb shell am instrument`.
- PASS — the 14-image gallery in
  [the Phase 4C review](docs/wilma-phase4c-review/REVIEW.md) includes portrait,
  genuine 2400×1080 phone landscape, tablet portrait and tablet landscape
  captures. Physical-device, actual TalkBack, switch-access, child-usability and
  offline-voice acceptance remain owner-deferred. UX-ANR-01 remains separate.

After the 567/567 instrumentation run, the temporary guard that suppressed
speech during a persistence failure was removed to restore the baseline audio
condition; final source was rebuilt and linted, but the full suite was not rerun
after that one-line audio restoration. `WilmaAudioTest` later passed 3/3; it
does not exercise the view-model persistence-failure branch. See the Phase 4C
review for that precise limit. Phase 4C and the bounded Phase 4B evidence
correction are committed and pushed in `24de69103af3d79dc1966eb93b3bfd49b8ec2556`.

## UX Refresh Phase 4A — Months chooser and Explore (2026-10-20, uncommitted)

The Months activity chooser now separates activity selection from the existing
content-first Year Wheel Explore route. Existing quiz, Build Year (three-/four-month),
Months ↔ Seasons and Seasons Wheel activities remain on their established learning
owners and saved-progress formats. Back from Explore returns to the chooser; Between's
contextual Year Wheel still returns to the same question. The Year Wheel artwork,
rotation geometry, month order and season mapping are unchanged. No six-/twelve-month
levels, new progress identity or persistence migration was introduced.

- PASS — focused Months JVM tests **57/57** and full JVM suite **555/555**, zero
  failures/errors/skips. `assembleDebug`, `assembleDebugAndroidTest`, `lintDebug`
  and `git diff --check` passed.
- PASS — complete Months package instrumentation on API 35 **185/185**, zero
  failures/skips. This includes chooser layouts, wheel presentation, quiz and
  season routes, Between contextual return, Build Year levels and saved-session
  restoration. The earlier **169/185** attempt had fourteen wheel assertions
  blocked by the misplaced `months-content` semantics tag and one route assertion
  expecting the old parent; both corrections are present and the full suite now
  passes.
- The remaining earlier four-month failure was a test-thread issue, not an app or
  emulator failure. Its stack ends at
  `MonthsBuildYearFourScreenTest.kt:89`: the test called Compose's keyboard input
  mode manager from the instrumentation thread, leading through Compose focus to
  Android `ViewRootImpl.requestChildFocus` and
  `CalledFromWrongThreadException`. Dispatching that request via `runOnUiThread`
  preserves the keyboard-mode assertion. The next complete API 35 run passed
  **185/185**. The captured failure is in the connected-test XML/logcat under
  `app/build/outputs/androidTest-results/connected/debug/`.
- PASS — actual API 35 MainActivity screenshots are in
  [the visual gallery](docs/months-phase4a-review/index.html), with a concise
  [review report](docs/months-phase4a-review/REVIEW.md). The capture script restores
  emulator display, font, orientation and language settings.
- `lintDebug` reports the existing five warnings and two informational findings;
  Kotlin reports the existing deprecated `VIBRATOR_SERVICE` warning. Physical-device,
  TalkBack, switch-access, child-usability and offline-voice acceptance remain
  **NOT RUN**. UX-ANR-01 remains independent.

This checkpoint is uncommitted and does not authorize commit or push. See
[SESSION_HANDOFF.md](SESSION_HANDOFF.md) for the exact working-tree state.

## UX Refresh Phase 3 — production Home checkpoint (2026-10-20)

At baseline `d0679a8ec227ccae41ba42eed6690fde5fa47784` (uncommitted), fresh
JDK 17 full JVM validation passed **555/555** with zero failures, errors or
skips. `assembleDebug`, `assembleDebugAndroidTest` and `lintDebug` passed; lint
reported five warnings and two informational findings. On the API 35 emulator,
the focused Home matrix passed **86/86**, the production route and saved-session
matrix passed **24/24**, and the final typography rerun passed **12/12** across
EN/DE, 1×/1.5×/2× and portrait/landscape. The final capture gallery contains 23
production screens; visual review found and resolved large-text navigation and
Options-toolbar wrapping. See [SESSION_HANDOFF.md](SESSION_HANDOFF.md) and
[docs/UX_HOME_INTEGRATION.md](docs/UX_HOME_INTEGRATION.md) for exact scope and
evidence location.

These are focused automated results, not a complete instrumentation-suite pass.
Browser 55/55 is historical for unchanged web sources. Physical-device
acceptance, actual TalkBack/switch-access usability, child acceptance and
offline-voice quality remain open; physical acceptance was deferred by the
owner. The emulator's original network and display settings were restored after
the offline test run and captures.

## Follow Instructions introductory checkpoint (2026-10-14)

The two-level native Follow activity requires separate evidence for one-step and
ordered two-step behavior. JVM coverage checks correct order, retry/hint/replay,
German accusative wording, canonical image mappings, deterministic 5/10 rounds,
unique pairs, old one-step checkpoint recovery, separate identities and partial
two-step restoration. API 35 Compose coverage checks level selection, Options,
language, Activity recreation, keyboard/semantics, and EN/DE at 1×/1.5×/2× in
portrait and short landscape. An emulator can verify control semantics and layout,
but cannot establish audible offline-voice quality, actual TalkBack usability or
child comprehension. Physical-device acceptance is **NOT RUN — deferred by owner**.

Final JDK 17 validation: focused Follow JVM **15/15**, full JVM **522/522**, focused Follow API 35 emulator
**29/29**, and full API 35 emulator **382/382** passed with zero failures/skips;
`assembleDebug`, `lintDebug` and Android-test compilation passed. Lint retains
0 errors, 5 existing warnings and 2 informational findings. A fresh-boot isolated
rerun of two unchanged shared-UI classes passed **16/16** after an earlier
instrumented-process startup failure with no captured Java/native exception;
the final full suite also passed. The original emulator-runner trigger is not
proved. See SESSION_HANDOFF.md for the scoped route-test synchronization correction
and preservation of historical Level 1 checkpoint meaning. This is automated
validation, not physical-device acceptance.

## Months Phase 7 — four-month Build the Year checkpoint (2026-10-14)

Starting at `35fc1299c015ae46966f2ca5556bd3199a0a244c`, the four-month Level 2 and
scoped test-harness synchronization corrections passed the final JDK 17 validation:
full JVM **513/513**; API 35 emulator instrumentation **360/360, 0 failures, 0
skips**; `assembleDebug`, `lintDebug` and `compileDebugAndroidTestKotlin` passed.
Focused Level 2 Compose, route, recreation and restoration tests also passed. The full
suite initially encountered an emulator system/package-manager failure; after
emulator recovery, focused reruns isolated rotation/order synchronization dependencies
in existing instrumentation fixtures. Those test-only waits/orientation requests were
corrected without weakening assertions; the complete suite then passed. No production
regression was identified. Lint reports 5 warnings (2 manifest `UnusedAttribute`, 2
legacy `VectorRaster`, 1 legacy `SetJavaScriptEnabled`) and 2 informational findings;
Kotlin reports the existing deprecated `VIBRATOR_SERVICE` warning. Physical-device
acceptance is **NOT RUN — deferred by owner**.

The 2026-10-08 reconciliation against `ccc6423` documented the workflow's then-current checks: full native JVM tests, Python content/asset/freshness checks, `assembleDebug`, `lintDebug`, release guards and legacy Playwright tests. At that point it had no Android-test compilation or instrumentation job.

Current workflow definition (2026-11-03): the build job runs `assembleDebugAndroidTest` and `compileDebugAndroidTestKotlin`. A separate API 35 emulator job runs the focused Prepositions artwork/layout and guided-listen Compose suites (7 parameterized/tests total) on pushes and pull requests. It uploads Android-test reports even on failure. This is a bounded regression gate, not the complete instrumentation suite or hardware/physical acceptance; the newly defined GitHub Actions job has not yet produced a run result.

2026-11-04 startup incident: the focused CI selection now also includes
`MainActivityStartupTest` (real shell launch, recreation and background return)
and `VocabularyArtworkLoaderTest` (all registered assets plus corrupt/missing
asset isolation). Isolated Compose tests do not prove the app can launch.
See [the startup investigation](docs/startup-crash-2026-11-04.md) for the broken
signed artifact, delivery boundary and current validation evidence.

2026-11-05: the focused selection also includes `FoodVocabularyRouteTest`,
covering real category selection, all food artwork, English/German Explore,
Find completion and Name checkpoint preservation across recreation/category
switches. See [Food & Drink review](docs/food-vocabulary-review.md).

The same day's sweep repair adds `SweepRepairsRouteTest` and the four
EN/DE/orientation cases in `WashHandsScreenTest` to that selection. JVM fixtures
exercise old journal recovery, current-record precedence, uncertain commits and
preservation of older classroom question plans. Local evidence and the separate
physical-device/voice acceptance boundary are recorded in the
[sweep implementation review](docs/app-sweep-implementation-2026-11-05/REVIEW.md).

Compose/owner/navigation test existence and compilation do not prove execution. Browser speech mocks do not prove native audio, Compose behavior, Android navigation or device compatibility.

| Evidence layer | Current recorded status / boundary |
| --- | --- |
| JVM/content/build | The 2026-10-08 implementation pass recorded 438 JVM, 36 Python and 55 browser passes, plus debug build/lint and six release guards. [CI for ccc6423](https://github.com/paulyglocke/Basti-Learning-Adventure-Public/actions/runs/37766428034) passed build/browser jobs. |
| Android-test compilation | Explicit `assembleDebugAndroidTest` and `compileDebugAndroidTestKotlin` workflow gates are now defined. Their first GitHub Actions result is pending; prior local passes remain specific to their recorded revisions. |
| Instrumentation execution | A bounded API 35 Prepositions Compose suite is now defined in CI. Its first GitHub Actions result is pending. Earlier emulator passes apply only to their named revisions and suites, not automatically to other behaviors. |
| Physical acceptance | The ledger below records specific owner-reported S24 passes, not blanket acceptance. Preserve other dated evidence within its tested scope. New modes and the remaining S24 matrix are unverified; Fire Max remains outstanding. |
| Signed distribution / upgrade | Push CI produced a debug artifact; its distribution job was skipped. Stable-signed release packaging requires manual main-branch dispatch. Neither packaging nor release-guard tests prove an in-place physical upgrade. |

These results are carried forward from the dated [SESSION_HANDOFF.md](SESSION_HANDOFF.md), not rerun by this documentation reconciliation. Preserve historical counts, failures and commands there and in [BUILD_NOTES.md](BUILD_NOTES.md); newer full JVM/lint results supersede earlier “not run” gaps only for those layers. Requirements below are not a record of passed tests.

## Months ↔ Seasons release checkpoint — 2026-10-12

At `9a6fa54` (Phase 6 changes remain uncommitted), the full JVM suite passed
**508/508**; `assembleDebug`, `lintDebug` and `compileDebugAndroidTestKotlin` passed
under JDK 17.0.20.1. Focused emulator coverage passed for Months ↔ Seasons **13/13**,
Months Build the Year **12/12**, NativeTextVisibility **8/8**, corrected
SupportPresentation **12/12**, corrected Prepositions artwork-screen restoration
**4/4**, and corrected Seasons matching **1/1**. After those narrow test corrections,
the full API 35 emulator suite passed **347/347, 0 failures, 0 skips**; the focused
PrepositionsArtwork class passed **3/3**. The artwork test no longer treats raster
width as a proxy for visual relation: both Snake scenes use the shared 1448×1086
canvas, while the visual criterion is recorded in the content audit. No artwork was
changed. The Lint report lists **5 warnings** (2 `UnusedAttribute`, 2 `VectorRaster`,
1 legacy `SetJavaScriptEnabled`) and 2 informational `AutoboxingStateCreation`
recommendations. Automated validation is complete; commit/push and CI verification are
still pending. Physical acceptance is **NOT RUN — deferred by owner**.

The initial two NativeTextVisibility “No compose hierarchies found” failures did not
recur in isolation or the full suite; their original trigger was not captured, so do
not treat the transient runner symptom as a diagnosed product fix. The original four
SupportPresentation failures came from searching globally for hint wording that is
also present in answer choices; checks now target the dedicated support-message nodes.
The earlier Months/Seasons process crash also did not recur (Months Build the Year
**12/12**, full instrumentation completed; emulator `/data` had 4.1 GB available and
recent logcat contained no fatal app/runtime or low-memory event). Its original crash
cause remains unknown. Lint’s UAST `AlreadyDisposedException` occurred with JDK
25.0.3; a fresh no-daemon `lintDebug` under JDK 17 passed without cache invalidation or
dependency changes.

## Automated coverage

Interactive Seasons & Months Wheel coverage must verify all canonical month labels
and chronological order, exact 30° segments and 90° season boundaries, solved/wrong
alignment, snapping, retry/success feedback and state restoration. Check EN/DE,
portrait/landscape and 1×/1.5×/2× font scales; the supplied centre PNG must retain
aspect ratio and alpha, while its position remains fixed relative to the ring. Test
keyboard activation, TalkBack semantics, previous/next controls, route/Options and
recreation. The API 35 emulator is automated evidence only. Solved-state English
portrait and German landscape screenshots were visually inspected; physical-device
acceptance is **NOT RUN — deferred by owner**.

Seasonal weather exploration must cover all twelve defaults, curated alternatives,
EN/DE phrases, arrow-derived selection, rapid changes, and isolation from Match.
Test old MSW1 and new MSW2 checkpoints, weather visibility/override restoration,
silent recreation, manual audio policy and cancellation. The weather screen matrix
covers portrait/landscape × EN/DE × 1×/1.5×/2×, keyboard activation and labelled
48 dp controls. Pixel comparisons must establish movement for every effect, final
scene replacement after rapid changes, static frames when lifecycle is not resumed
or system animator scale is zero, and resumed movement on return. Inspect captures
of January snow, February frost, April rain, July sun, October wind/leaves, German
2× landscape and static weather. Screenshots alone are not motion/performance proof;
Fire-tablet frame rate, battery use, actual TalkBack and offline voice quality need
physical checks. Current run evidence is recorded in SESSION_HANDOFF.md.

Months Between coverage must enumerate all 12 middle-month definitions, explicitly
check November–December–January and December–January–February, verify unique targets
and four unique choices in deterministic 5/10 rounds, and exercise retry/replay/hint,
bilingual prompt/audio, exact restoration, progress identity and independent journal.
Compose coverage must keep both named endpoints visible and labelled while answering,
check EN/DE at 1×/1.5×/2× in portrait/short landscape, keyboard activation, target
size and relationship semantics. Emulator evidence is not physical-device acceptance.

Months ↔ Seasons coverage must assert the fixed meteorological Germany/Northern
Hemisphere mapping for all twelve months, including December–January–February winter;
verify EN/DE labels, stable month-task and season-choice identities, deterministic
balanced unique-target 5/10 rounds across seeds, and reachability of all months.
Exercise correct/wrong placement, retry, Replay, guide/hint support, accurate progress,
dedicated-journal isolation, exact silent restore, and route/Options/language/Activity
recreation. Compose coverage must verify all four illustrated and named destinations,
accessible group descriptions, keyboard activation, 48dp+ targets, placement retention,
and EN/DE at 1×/1.5×/2× in portrait and short landscape without horizontal clipping.
Physical-device acceptance remains **NOT RUN — deferred by owner**.

| Layer | Required cases for affected behavior |
| --- | --- |
| Unit/state | Reducer/game transitions, correct and wrong answers, retries, scoring, support levels, skipped/interrupted tasks, duplicate/rapid taps and exactly-once completion effects. |
| Generators | Fixed-seed reproducibility, boundary parameters, bounded failure, accepted answer presence, unique options, valid scenes and solvability across a representative seed/parameter matrix. |
| Persistence | Attempt-event deduplication, session completion/reward idempotency, retry after write failure, settings import and schema migration, restart with previously committed records. |
| Audio state | Readiness, failure/fallback, cancellation, request ownership, queue/interrupt policy and settings using fake engines and controlled time. |
| Content validation | Missing EN/DE fields, unresolved/duplicate IDs, invalid facts/units, impossible tasks, incorrect or contradictory answer sets, invalid scene references, missing local assets and malformed required German grammar metadata. |

Keep domain tests independent of Compose/platform objects where possible. Inject random sources/clocks rather than waiting for real delays. Test externally meaningful invariants, not private implementation details. Automated German metadata checks cannot establish natural phrasing or educational correctness; bilingual human review remains required.

## Compose UI and navigation

For each new/migrated screen, test the critical path through intro, Replay, answer/action, hint, feedback and completion. Verify Home/Continue and system/visible Back agree with UX_NAVIGATION_SPEC.md. A quiz-linked lesson must return to the same question, including answered/support state.

Test independent speaker activation by touch and relevant keyboard/accessibility semantics; it must never submit an answer. Verify Replay remains usable where intended, duplicate actions do not advance twice, parent settings return correctly, and progress/support displays reflect state where relevant. Test configuration recreation and the declared process-recreation policy; activity recreation alone is not proof of process-death recovery.

Use semantic assertions and state expectations, with screenshots as supplementary layout evidence. A static preview cannot establish navigation, lifecycle or persistence behavior.

## Layout matrix

Cover English and German at default and large system font sizes, including long labels and completion with the maximum supported visible rewards:

- Compact phone width, including narrow layouts comparable to the historical 320/360 logical-pixel web checks.
- S24-class phone sizes, portrait and landscape.
- Fire-class tablet sizes, portrait and landscape; verify actual reflow.
- Short landscape height, system bars/display cutouts, and parent screens with the keyboard open.
- Gesture and three-button navigation where available; all essential controls stay reachable and clear of unsafe areas.

Use actual device density/window metrics for native tests; browser viewport pixels are not interchangeable with Android dp. Automate representative Compose configurations/screenshots and inspect clipping, overlap, scrolling, target size and scene meaning manually. At minimum, physical S24 and Fire Max review is required before retiring a migrated route; record any unavailable configuration rather than claiming coverage.

## Audio

Use VOICE_AUDIO_SPEC.md as the policy/quality authority. Before implementing ambiguous all/questions/off behavior, record an explicit policy there and test it; do not perpetuate legacy expectations merely because old tests pass.

Automated tests must cover English/German speech requests, deliberate display/speech separation, decorative emoji never leaking accidentally, preserved umlauts/ß, Replay, tutorials, feedback, options and completion. Include stale delayed narration, navigation/background cancellation, repeated taps, TTS initialization, engine failure, absent offline language data, system fallback and language-specific pronunciation overrides where introduced.

Fake engines verify requests and state, not audible quality. Physically audition both languages on S24 and Fire Max in airplane mode. Listen for clarity, warmth, natural phrasing, specialist names, interruptions and actual silence when selected. Record engine/voice/language data and startup/replay responsiveness. Enhanced engines require the physical comparison and resource measurements in VOICE_AUDIO_SPEC.md before becoming default.

## Accessibility and emotional safety

Automate meaningful labels/roles, separate speaker/answer semantics, focus order where practical, and reduced-motion behavior. Manually review large separated touch targets, contrast, TalkBack navigation, no colour-only meaning and Switch Access where practical. Record untested assistive paths explicitly.

Check that reduced motion retains instructional meaning, unavailable controls are not misleadingly focusable, and completion actions are usable immediately. Review child-facing language and interactions for no lives, penalties, “failed” states or stressful countdowns. Hints/parent help must remain positive support, with no reward removal. Art/animation must communicate the intended concept, not merely move.

## Offline and Fire

For runtime changes affecting installation, content, audio, storage or navigation, test a clean install and relevant upgrade path. In airplane mode, launch, complete representative activities, change language, replay audio, save/reopen settings/progress and navigate without network stalls.

Inspect manifest/dependencies for no required Google Play Services or cloud service, and confirm all core content/art/audio assets are local or required offline voice data is installed. Test missing enhanced voice assets/voices explicitly and preserve a usable recovery path; do not silently select a network voice. Dependency inspection alone does not prove Fire OS compatibility: a physical Fire Max test is required for migrated activity acceptance and release validation.

## Progress and adaptation

Test independent success versus success after replay, hint or parent help, with support retained across retries and recreation. Replay alone is not an incorrect attempt; parent help is not failure. Record meaningful context exposure, language, difficulty, task and session identity through the shared API.

Test that repeated success in one context does not alone establish generalisation, and use a fake clock to verify the implemented recency/spaced-review rules. Thresholds must be explicitly documented when implemented, not invented by tests. Suggested Focus/Today’s Adventure should use shared skill progress and preserve confidence/challenge balance; do not adapt solely by response speed or total stars.

Verify duplicate completion callbacks, repeated taps and restart/retry cannot double-award session rewards or inflate progress. Test partial writes/recovery using the persistence contract in NATIVE_ARCHITECTURE_SPEC.md.

## Build, tests and artifact evidence

For runtime work, run checks relevant to the touched components and shared dependencies:

```sh
./gradlew assembleDebug lintDebug
```

As native test foundations are added, run relevant unit and instrumented Compose suites (typically `./gradlew testDebugUnitTest` and `./gradlew connectedDebugAndroidTest`, with a suitable device/emulator). Report absent infrastructure or unavailable devices as gaps, not passes.

Retain and run relevant legacy Playwright checks while web routes remain:

```sh
npm ci
npx playwright install chromium
npm test
```

See README.md for tool prerequisites. Do not remove legacy coverage until native equivalents verify the behavior and the corresponding route is retired. Update expectations for deliberate bug fixes; do not require native parity with a known defect.

Verify `app/build/outputs/apk/debug/app-debug.apk` exists for the tested build; record source revision, commands/results and artifact identity (checksum when sharing an APK). For release/sideload validation also check package/version/signature and bundled assets. Do not describe the historical tracked v1.0.0 APK as a current-source build. Physical reports should name device/OS, orientation, language and voice configuration.

Documentation-only changes require diff/whitespace/Markdown/file-reference checks, not full Gradle or Playwright runs. For code changes, broaden checks when shared behavior or unresolved failures warrant it; avoid unrelated test churn.

## Feature and migration acceptance

A new feature needs passing relevant state/content/UI tests, reviewed bilingual content, audio/progress integration and recorded layout/accessibility/offline evidence. Tests for mechanics should match the feature; open-ended speech is not graded like a choice quiz.

Before retiring a migrated activity's legacy route, verify all of the following:

- Functional parity, including content, retries, score, tutorials, settings, lesson return and completion; intentional fixes are documented.
- Bilingual and audio parity, including Replay, hints, cancellation and speech-safe output.
- Shared progress integration and idempotent completion/rewards.
- Phone/tablet, portrait/landscape, large-font and short-height layout QA.
- Native automated coverage and declared recovery behavior passing.
- Required physical S24/Fire audio, navigation, inset, touch and offline checks recorded.

Human reviews may remain manual for voice quality, natural phrasing, fact credibility, teaching clarity, art, physical ergonomics and assistive-technology usability. Automate repeatable logic, data validation, regression paths and persistence guarantees. Each completion report must distinguish automated passes, manual evidence, historical evidence and remaining gaps; missing required evidence keeps the migration gate open.


## Stable APK upgrade acceptance (2026-09-23)

Status update supplied by the owner on 2026-09-23: **S24 same-key in-place upgrade passed**, versionCode/versionName `1003901 / 1.1.39.1` → `1004501 / 1.1.45.1`, certificate SHA-256 `bea808b0c0b891d73e61b739fd43f361a952d5297892318821b97ce91b553507`. Cleaned celebration artwork (`a8877b5`) was also physically verified on S24. These are supplied physical results, not emulator claims or actions repeated in the Seasons task. Fire Max upgrade and broader new-mode/lifecycle/accessibility checks remain separate acceptance work.

Use the persistent-key release stream in README.md, not unrelated hosted-runner debug APKs. For **Fire Max** acceptance and future upgrade regressions, use this exact procedure; never uninstall, clear storage or use a downgrade flag as part of the test:

1. Record baseline/candidate APK SHA-256, package ID, versionCode/versionName and signing certificate SHA-256 (`apksigner verify --print-certs`). Record the installed code with `adb shell dumpsys package com.bellfamily.bastischool`. To inspect an installed certificate, locate its APK using `adb shell pm path com.bellfamily.bastischool`, copy that base APK to a private local path with `adb pull`, then run apksigner on the copy. These are public certificate checks, not private-key extraction.
2. Confirm both APKs use `com.bellfamily.bastischool`, the same certificate, and a strictly greater candidate code. Stop on mismatch; preserve the installation/data. Resolve signing history first. A deliberately chosen cross-certificate reinstall is a separate destructive migration, not a passing upgrade test.
3. Install the signed baseline on an appropriate test installation. Set German/Questions/10-round preferences (or record another exact combination), complete at least one native practice round to create attempts/completion, and start another round, use Help/Retry and leave a known answered or unanswered task. Record selected item/mode, task/choice order, score/index/support and completion count. Record legacy settings/session too where supported.
4. Capture the baseline progress event IDs/count and session journals using authorised QA storage inspection if available. Distribution builds are non-debuggable: `run-as` generally cannot inspect them. There is no progress dashboard/export yet, so **if records cannot be inspected, mark durable-progress/duplicate validation blocked, not passed from UI alone**. A separately identified persistent local-debug-key QA stream can test file-level preservation using `run-as`; it is supplementary evidence, not release-device acceptance.
5. Background/close the app without clearing it. Run `adb install -r path/to/newer-same-key.apk` (or the normal package installer) over the existing app. Record the actual installer result and updated package version. Do not bypass a signature/downgrade error by uninstalling.
6. Launch in airplane mode. Verify settings, selected Explore item, exact native task/choice order, index/score, answered/retry/support state and silent restoration. Complete/reopen the restored round; verify old progress IDs remain once, no new progress appears merely from upgrading, and new practice appends normally. Inspect stored records as in step 4; repeat after another app restart. Test pending-delivery recovery with controlled QA fault injection where available.
7. Repeat on Fire Max and record device/OS/signature/version evidence separately. True process death, production-key signing, voice quality and device filesystem durability must not be inferred from JVM tests or Activity recreation.

No uninstall/data wipe is authorised by this checklist. If the installed legacy certificate differs from the new permanent identity and its private key is unavailable, document the remaining one-time migration decision and lack of cross-signature export/import before asking the owner to act.


## Current physical acceptance ledger and Fire Max checklist — 2026-09-24

Owner-reported S24 passes after the latest stable-signed install: Seasons Explore, What Comes Next, What Comes Before, Winter → Spring and Spring ← Winter boundaries, Build the Year, wrong choices retaining correct placements, partial restore, completed restore, completion actions/celebration, and Wilma ordering auto-follow. Do not reopen these checks without a regression. This is owner evidence, not emulator acceptance; normal partial/completed restore does not establish process-death recovery.

Still unverified in this report on S24: both landscape orientations for these new flows, larger font, TalkBack/full accessibility, detailed EN/DE ALL/QUESTIONS/OFF and Replay sweep, pop-volume judgement, true process recreation beyond normal return/restore, and the full airplane-mode/offline-voice matrix. Recognition Practice and an exhaustive 5/10-round/settings/navigation matrix were not explicitly included in this latest report. File-level progress retention/deduplication requires the evidence described in the upgrade procedure above; visible restored state alone is insufficient.

Fire Max remains **not physically accepted**. Record device/Fire OS, installed/candidate version and certificate, language/audio mode, observed result and any defect for each row below. Reuse the stable APK upgrade procedure above rather than creating a separate install flow.

- Upgrade: same package/certificate, strictly higher version, install over existing app without uninstall/data clear. Preserve settings, known partial session and progress; distinguish inspected records from UI-only evidence.
- Activities: Seasons Explore/recognition/Next/Before/both wrap boundaries/Build the Year; wrong placements retained; Wilma Explore/practice/order and smooth follow; Prepositions and Vocabulary Explore/practice as applicable. Exercise 5/10 rounds where supported, Help/Retry/Replay, completion, Play again/Home, Options/language/return.
- Celebration: five optional targets, single pop/reveal, clean animals, brief local confetti, immediate actions, no score/progress coupling; no balloons during Explore.
- Audio/offline: airplane mode with installed offline EN/DE voices; ALL, QUESTIONS and OFF including Replay/pop silence; no wrong-language fallback or duplicated narration on return. Check unavailable voice behavior where practical without deleting existing voice data merely for testing. No runtime network dependency.
- Presentation/accessibility: portrait and both landscape orientations where supported, larger text, clear art/cards, safe insets, reachable separated touch targets, device screen reader/TalkBack-equivalent and keyboard/focus where available. Record unavailable assistive paths explicitly.
- Recovery: background/return, partial and completed ordering, answered/unanswered tasks, process recreation where practical without clearing data; restore silently and avoid duplicate completion. Confirm settings/session/progress after restart and signed upgrade; mark raw-progress inspection blocked if release storage cannot be inspected safely.

## Acceptance matrix additions — 2026-10-08 (unverified unless separately recorded)

Apply these additions on S24 and Fire alongside the checklist above. They expand its
activity inventory without rewriting the 2026-09-23/24 evidence. The original S24
upgrade, named Seasons flows and Wilma ordering auto-follow remain accepted; do not
reopen them without a regression. Record source/APK identity, device/OS, language,
voice/audio mode, orientation and pass/fail/blocked status. No new physical result
is asserted by this list.

| Activity / mode | Additional acceptance checks |
| --- | --- |
| Maths: How many? / Subitising | Stable 1–5 patterns legible without crowding; one semantic dot group; four numeric choices; Replay says only the prompt. |
| Maths: Numbers & Groups | Both quantity → numeral and numeral → quantity; independent accessible dot choices, no individual-dot focus targets; correct target/direction restored. |
| Maths: More or Fewer | Equal-size left/right displays; all Left/Right/Same outcomes; no claim of a separate fewer-question mode; speech does not automatically reveal counts. |
| Maths: Number Order | BEFORE/AFTER anchors remain within 1–5 without wraparound; MISSING sequence has one clear gap and one semantic group; exact sequence restore. |
| Maths: Add Together | Two distinguishable nonempty groups and plus sign, totals 2–5; no automatic addend/answer narration; numeric choices reachable in short landscape. |
| Maths: Add Bigger Numbers | Nonzero addends 3–10, totals 6–20; each group shows a ten-frame and its numeral; both 5- and 10-question rounds include 4+7 and 5+9; four unique numeric choices; independent skill/progress journal; short landscape and EN/DE labels remain reachable. |
| Maths: Take Away | Show the full starting group, minus sign and group taken away; subtraction facts within 5 include every remainder 0–4 in 5/10 rounds; four unique choices including zero; EN/DE group labels, retry/help/replay and independent skill/journal. |
| Maths: Mixed Addition | Both 5/10 rounds mix beginner totals 2–5 with larger totals 6–20, include 4+7 and 5+9, and use four unique numeric choices; independent mixed skill/journal; ten-frame plus addend numerals and short landscape reachability. |
| Maths: Make 5 | Five-frame shows 1–4 filled spaces and remaining empty spaces without reading the answer; prompt names the visible starting quantity; every missing amount 1–4 appears in 5/10 rounds, with no adjacent repeated amount; four number choices; independent skill/journal; EN/DE frame labels and short landscape reachability. |
| Maths: Dinosaur Counting Tray | Five independently tappable spaces add/remove one dinosaur; explicit Check records only the built count, with Replay/Help support evidence; targets 1–5 are balanced in deterministic 5/10 rounds with no adjacent repeats; restore preserves the exact tray mask; EN/DE spoken prompts, short landscape, TalkBack and keyboard reachability; completion writes through the shared progress tracker. Automated API 35 screen checks pass; physical S24/Fire acceptance remains **NOT RUN — deferred by owner**. |
| Wilma TODAY | Explicit Today anchor, Yesterday/Tomorrow prompts, Monday/Sunday wrapping, EN/DE question/option speech and exact mode/anchor restoration. No actual-date inference. |
| Wilma BILINGUAL | German left/English right, aligned seven-day rows, correct-language tap-to-speak, Off silence, readable 1.5× labels and focus order; no quiz/progress counter or completion flow. |
| Seasons MISSING / CLUES / MATCH | Gap and clue meaning, independent Listen, correct match preservation after mistakes, exact restoration and appropriate completion. MATCH is a four-season matching set, not a 5/10-question quiz. |
| Seasons COMBINED | Explicit Before/After semantics, both wrap boundaries, correct slot retained through retry, Help independent of Replay, fresh Again and task-specific ordered-pair progress evidence. |
| Months Explore / Find / Before-Next / Missing / Build the Year (3) | Canonical Year Wheel and December/January adjacency; bilingual names/prompts/audio/hints; existing quiz modes' deterministic 5/10 rounds; Build the Year's shuffled unique three-month window, December→January→February and other cyclic starts, tap-select/tap-place, example, wrong-placement retry, separate progress identity, exact silent restoration and pending-write retry. Check tile/slot position/action semantics, keyboard activation, EN/DE wrapping, portrait/short landscape and 1×–2× text. Emulator results do not establish physical acceptance. |
| Months Build the Year Level 2 (4) | All twelve four-month cyclic starts; December/January wrapping; deterministic unique 5/10 windows; non-solved shuffle; Level 1/2 independent selection and progress; retries, hints, replay, bilingual instructions, exact state restore and separate journal. Exercise tap placement, keyboard and accessibility slot/tile semantics, portrait/short landscape, 1×/1.5×/2× text and scrollable completion controls. |
| Months ↔ Seasons | Fixed Germany meteorological mapping for all twelve months, including December–January–February; four existing season illustrations; deterministic balanced unique 5/10 targets; tap assignment into cumulative groups; retry, guide/hint and Replay; bilingual prompt/audio; separate shared progress identity/journal; exact restoration through Options, Back and Activity recreation; TalkBack group labels, keyboard activation, large targets, EN/DE wrapping at 1×/1.5×/2×, portrait/short landscape and no horizontal clipping. Physical acceptance is **NOT RUN — deferred by owner**. |
| Tell Me revision 11 pilot | Three C bundles only (Ocean .03, Classroom .02, Zoo .08); A/B/C/A versus A/B/A rotation, paired EN/DE support, Options/language/recreation/background/Home behavior and text reachability. Keep conversation open-ended; imagery, German naturalness, TalkBack and physical S24/Fire review remain human acceptance items. |

| Prepositions v3 / content 1.3 | All 13 relations and scene-specific German phrases; BELOW “unter”, INSIDE “in”, OUTSIDE “außerhalb der Höhle”. Review both resolved replacement batches in-device against the [audit](PREPOSITIONS_CONTENT_AUDIT.md), including distance progression, full silhouettes and cave threshold separation. All 52 are now source-art CLEAR; that is not hardware acceptance. |
| Prepositions guided Listen / recovery | New revision-4 rounds present exactly two authored opposing spatial choices and Replay speaks question → stem → those two phrases in visible order; separate option Listen never answers; highlight clears on cancellation/navigation/language change. Supported v1/v2/v3 saved rounds retain original four-choice wording/state after upgrade; Again creates v4. Inspect progress identities independently of restored UI. |
| Other native consumers | Include Vocabulary, Follow the Instructions, Colour Sort, Animal Groups, Wash Hands and Tell Me in the broad sweep; test their actual interaction/recovery contracts rather than imposing quiz flow on every activity. |
| Follow the Instructions: School Skills starter | Check all five contextual help-seeking prompts and phrase choices in EN/DE; every 5/10 round covers the five phrases evenly with no adjacent repeated target; Replay, Hint, retry, restore, completion and saved progress work; the scene and phrase choices remain reachable with large text and short landscape. Verify neutral wording does not label a social response as universally correct. Physical S24/Fire acceptance is **NOT RUN — deferred by owner**. |
| School Skills: Classroom Actions | Check all five instructions, action-picture labels and choices in EN/DE; balanced 5/10 rounds cover each target evenly without adjacent repeats; no task choice-set repeats; Replay, Hint, retry, restore, completion and independent saved progress work. Check all four picture targets remain reachable at large text in portrait and short landscape; instruction recognition must not be described as completed real-world action. Physical S24/Fire acceptance is **NOT RUN — deferred by owner**. |
| School Skills: Two Actions in Order | Check EN/DE sequence narration, pair labels and image order; 5/10 rounds use distinct ordered pairs, and every task includes its reversed pair as a distractor. Verify Replay, Hint, retry, restore, completion, separate saved progress, TalkBack choice labels and portrait/short-landscape reachability. Recognition must not be described as completed physical actions. Physical S24/Fire acceptance is **NOT RUN — deferred by owner**. |
| School Skills: Three Actions in Order | Check EN/DE instruction grammar, three picture labels and their order; 5/10 rounds use distinct ordered triples, and every task includes its fully reversed triple as a distractor. Verify Replay, Hint, retry, restore, completion, separate progress, accessible choice descriptions and portrait/short-landscape reachability. Recognition must not be described as completed physical actions. Physical S24/Fire acceptance is **NOT RUN — deferred by owner**. |
| School Skills: Classroom Helper | Check all 12 EN/DE item/place instructions; 5/10 rounds use distinct prompts and never repeat the same item on adjacent tasks. Correct item selection exposes all seven illustrated destinations; wrong-item exploration gives support but creates no attempt event; destination taps record attempts and recover through Retry. Confirm successful placement animates the item into the destination, follows system motion scale and does not block Next. Verify saved restore, language changes, completion, TalkBack order, target size and portrait/short-landscape reachability. The board does not establish real-world object placement. Physical S24/Fire acceptance is **NOT RUN — deferred by owner**. |

Months Build the Year and Months ↔ Seasons physical-device acceptance is **NOT RUN — deferred by owner**.
The API 35 emulator matrix is automated evidence only; it does not establish child
usability, TalkBack quality, offline voice output, S24/Fire touch comfort or device
lifecycle acceptance.

For applicable quizzes, cover both 5/10 rounds, Help/Retry/Replay, partial/completed
restore, Again/Home and Options/language/return. Across modes, review airplane-mode
EN/DE and unavailable voices, All/Questions/Off, portrait/both landscapes, 1.5× text,
insets/touch, TalkBack or device equivalent, keyboard/D-pad, backgrounding and true
process recreation under the declared recovery policy. BILINGUAL is non-quiz; Tell Me
is an open-ended conversation with its own reset policy. Do not fabricate progress
for exploration or infer durable deduplication from UI alone. Preserve all existing
upgrade safety and blocked-record-inspection rules above.

Instrumentation belongs on the designated emulator (`ANDROID_SERIAL=emulator-5554`), not the stable S24/Fire installation. Do not bypass certificate/version failures by uninstalling, downgrading or clearing data.

## Seasons persisted-session route regression — 2026-10-21

Phase 4D reported a reproducible failure in
`SeasonsChooserRouteTest.illustratedHomeChooserEveryModeOptionsBackAndSharedMonthsRoutesRemainAvailable`:
after ORDER, the test required the active-round `seasons-order-prompt`. The API 35
diagnostic capture showed `selection.phase=ORDER` with an already-completed saved
ordering journal and the expected completion screen with all four placed seasons.
The failure was a test assumption about persisted state, not a route or rendering
defect. The route assertion now verifies either the active prompt or the exact
completed-order summary and labels. See the detailed capture and evidence in
[`docs/seasons-phase4d1-review/REVIEW.md`](docs/seasons-phase4d1-review/REVIEW.md).

The corrected test passed twice on the same saved completed session; complete
Seasons instrumentation passed 42/42 and full API 35 instrumentation passed
569/569 with no skips. Full JVM passed 555/555. No saved data was cleared. Emulator
storage was 819–820 MB free with a 369 MB debug APK; direct runner execution passed,
while the earlier connected-install insufficient-storage result remains recorded.

## Vocabulary UX Refresh Phase 4D (2026-10-21; uncommitted)

The Vocabulary entry opens a chooser; Explore, Find and What Is It? remain the
three existing modes. The six word identities, translations, canonical image
mappings, question plans, audio owner/preferences, independent quiz
journals/checkpoints and Explore selection format are unchanged. Focused JVM
content/art/audio/navigation tests passed 35/35; the full JVM suite passed
555/555 with 0 skipped. Focused API 35 chooser/screen/text-choice/artwork/route
instrumentation passed 14/14. API 35 Home/Months/Seasons/Wilma/Tell Me route
regressions passed 14/15; one unchanged Seasons order-route test failed to find
`seasons-order-prompt` after selecting ORDER and failed again when run alone.
Keep that result visible; do not count it as a Vocabulary pass or suppress it.

The complete app-wide API 35 instrumentation suite was not completed. Gradle's
connected installation failed earlier with `INSTALL_FAILED_INSUFFICIENT_STORAGE`;
the final relevant tests ran through direct APK installation and
`AndroidJUnitRunner`. Debug build, Android-test compilation, lint and
`git diff --check` passed. Lint reported 0 errors and 5 existing warnings. See
[`docs/vocabulary-phase4d-review/REVIEW.md`](docs/vocabulary-phase4d-review/REVIEW.md)
for the detailed results and API 35 visual gallery.
# Phase 5A.1 Colours validation record — 2026-10-22

Explore Colours and Find the Colour were validated on API 35 with a focused
12/12 instrumentation run and the full 563/563 JVM suite (0 failures/errors/skips).
`assembleDebug`, `assembleDebugAndroidTest`, `lintDebug` and `git diff --check` passed.
Lint retained five existing warnings and reported no errors. The app-wide
instrumentation suite and full 18-state screenshot/layout matrix were not run.
Actual emulator captures and the detailed scope/limitations are in
[`docs/colours-phase5a1-review/REVIEW.md`](docs/colours-phase5a1-review/REVIEW.md).
Physical-device, TalkBack, switch-access, offline voice and child-use acceptance
remain owner-deferred.

# Phase 5A.1B Colours validation follow-up — 2026-10-23

The historical Colour Sort implementation is unchanged; `ColourSort.kt` is
byte-identical to baseline. A fixed CSR1 revision-1 partial journal fixture is
restored through the new chooser route and then completed with one completion
event. The exercised legacy fixture is specific evidence, not a universal
byte-compatibility claim. The route test now isolates/restores Sort, Find,
Explore and shared-progress directories plus its language/audio/round
preferences in `finally`.

Full JVM: **565/565 passed**, zero failures/errors/skips. Focused 4 GB compact-text
instrumentation: **4/4 passed**. Focused Colours route/restoration test after its
final screenshot export change: **1/1 passed**. Complete API 35 instrumentation
on the disposable 4 GB AVD: **577/577 passed**, zero failures/errors/skips, 1h
24m 8s. `assembleDebug`, `assembleDebugAndroidTest`, lint (0 errors, 5 existing
warnings) and `git diff --check` passed.

An earlier complete run recorded 574/577 passing: two stale Home route
expectations and one historical Sort test that assumed an empty journal. Those
test issues were corrected; the focused route/compatibility tests then passed.
A later 2 GB AVD attempt stopped at 1/577 when the instrumentation process
exited by signal 9; logcat also showed low-memory system-process kills. The same
disposable AVD was restarted with 4 GB without clearing its data before the
successful full run.

One connected focused invocation was inadvertently run on both attached AVDs.
It did not clear app data, but it wrote test language/audio preferences and
Find/Explore state on the original AVD. Previous values were not captured, so
they cannot be restored or certified as unchanged. Subsequent runs were pinned
to the disposable emulator. Physical-device, actual TalkBack, switch-access,
offline-voice and child-use acceptance remain owner-deferred; `UX-ANR-01`
remains separate. Detailed screenshots, run chronology and visual findings are
in [`docs/colours-phase5a1-review/REVIEW.md`](docs/colours-phase5a1-review/REVIEW.md).

# Phase 5A.2 Colours validation — 2026-10-23

Match Colours and Four-Colour Sort validation: full JVM **569/569 passed**
(0 failures/errors/skips); `assembleDebug`, `assembleDebugAndroidTest`, and
`lintDebug` passed (0 lint errors, 5 existing warnings). The complete API 35 suite
first completed **579 tests with 3 failures, 0 skips**. All three were PixelCopy
capture failures in the existing `MonthsSeasonWheelScreenTest`; no Colours test
failed. The Months wheel parameterized class then passed **12/12** on the same
disposable API 35 AVD. A second complete run passed **579/579**, 0 failures and
0 skips, in 56m 46s. No source/test change was made between the full runs. The first
run's failures remain historical evidence, not silently erased. See
[`docs/colours-phase5a2-review/REVIEW.md`](docs/colours-phase5a2-review/REVIEW.md)
for per-run detail and emulator screenshots. After visual inspection identified a
stale English chooser capture during the navigation transition, the route test was
updated to wait for the chooser node and Compose idle before capture; Android-test
compilation and the corrected route test passed (1/1).

## Phase 5B-R2 Rainbow Order persistence — 2026-10-24

Rainbow Order uses two durable level journals plus a checksummed active-level
pointer. Focused JVM coverage exercises exact partial/completed restore, Starter
support evidence, Full mistakes/retry/help/replay/language, deterministic
identity, failed checkpoint writes, failed progress delivery, interrupted
acknowledgement and event deduplication. API 35 tests use isolated test storage
on the disposable `emulator-5554`; they must not clear or use original-device
data. The focused owner test reconstructs fresh ViewModels and checks Starter
and Full restoration. This does not simulate OS process termination.

Final results and the R3 follow-up are recorded in
[`docs/rainbow-phase5br2-review/REVIEW.md`](docs/rainbow-phase5br2-review/REVIEW.md).
The full app-wide instrumentation suite was not run in R2; the earlier 579/579
count is the pre-Rainbow baseline only. R3 must run a complete API 35 suite and
report exact pass/failure/error/skip totals. Physical-device, actual TalkBack,
switch-access, child-use and offline-voice acceptance remain owner-managed;
`UX-ANR-01` remains separate.

### Phase 5B-R3 attempt — 2026-10-26

On disposable API 35 `emulator-5554`, the first full-suite attempt failed before
tests started (UTP process crashed, 0/0). A diagnostic retry discovered 583
tests, then failed during `CompactTextVisibilityTest` at English 1.5× with an
Android input-dispatch timeout; 1 passed, 1 failed, 0 errors, 0 skips. A clean
retry without a concurrent logcat reader completed 8 tests (0 failures/errors/
skips) in 18m 26.5s, with a ninth test started but incomplete when the run was
stopped due to the observed runtime. These are partial attempts, not a complete
suite result. At that point R3 remained open; the later complete rerun is
recorded below. Detailed chronology and artifact locations are in
[`docs/rainbow-phase5br2-review/REVIEW.md`](docs/rainbow-phase5br2-review/REVIEW.md).

### Phase 5B-R3 complete API 35 run — 2026-10-26

The complete, unfiltered `connectedDebugAndroidTest` suite subsequently passed
**583/583** on the same disposable API 35 AVD, relaunched with four virtual CPUs
and 6 GB RAM while preserving its data. Result: 0 failures, 0 errors, 0 skips;
Gradle `BUILD SUCCESSFUL` in 48m 25s. Exact XML report:
`app/build/outputs/androidTest-results/connected/debug/TEST-Medium_Phone_API_35(AVD) - 15-_app-.xml`.
The earlier startup, timeout and interrupted attempts above remain recorded as
partial/failing attempts and are not overwritten.

### Phase 5B-R3B visual/interaction acceptance — 2026-10-26

R3B adds only demonstrated UI corrections and regression coverage: a bounded
Rainbow Explore canvas with tested rendered bands and hit mapping; responsive
Rainbow Order choice columns; compact short-landscape title/instruction layout;
and bilingual semantics naming each placed destination colour. The review
gallery contains genuine screenshots captured from `emulator-5554`; see
[`docs/rainbow-phase5br3b-review/REVIEW.md`](docs/rainbow-phase5br3b-review/REVIEW.md)
and its [`gallery.html`](docs/rainbow-phase5br3b-review/gallery.html). Tablet
views are emulator display overrides, not physical tablet testing. Restoration
screens use app force-stop/relaunch and fresh route/ViewModel construction
without clearing app data; this is not OS-managed process-death testing.

The earlier 583/583 R3 result predates R3B production UI changes and is
historical evidence only. Final R3B validation on the production source passed
**586/586** complete API 35 instrumentation, with 0 failures, 0 errors and
0 skips in 48m56s on disposable `Rainbow_R3B_API35` (`emulator-5554`, four
virtual CPUs / 6 GB RAM). The final XML is preserved at
[`docs/rainbow-phase5br3b-review/api35-full-android-test.xml`](docs/rainbow-phase5br3b-review/api35-full-android-test.xml);
its testcase total is 2921.992 seconds. Focused Rainbow/Colours/Colour Sort
instrumentation passed **11/11**; the fresh full JVM suite passed **579/579**;
`assembleDebug`, `assembleDebugAndroidTest` and `lintDebug` passed (lint: 0
errors, 5 existing warnings). The historical R3 XML path above was replaced by
subsequent Gradle outputs; the R3B artifact is the available supporting record.
Physical-device, TalkBack, switch-access, child-use and offline-voice acceptance
remain owner-managed and are not automated development gates. `UX-ANR-01`
remains separate.

## Phase 5C.2 — Ocean Explore Foundation (2026-10-27)

The new route is unscored, offline and owned by an ephemeral ViewModel; no
attempt/completion evidence, durable session journal or Progress Tracker identity
is emitted. Focused API 35 coverage exercises Animals & Nature → Explore Habitats
→ Ocean, Dolphin hotspot/name selection, replay visibility, Activity recreation,
Options/language return, Sound Off, navigation and emulator viewport overrides.
Regression coverage preserves the original Animal Groups route, revision, four
canonical animals and journal identity. The genuine screenshot review is at
[`docs/animals-phase5c2-ocean-review/REVIEW.md`](docs/animals-phase5c2-ocean-review/REVIEW.md).

PASS — fresh full JVM suite **584/584**, 0 failures/errors/skips. Focused Ocean
API 35 instrumentation passed **5/5**; the final route/layout recapture passed
**1/1**, including German 1.5× and 2× runtime font-scale checks. Animals &
Nature route regression passed **2/2**; Home touch/keyboard regression passed
**2/2**. The complete API 35 suite passed **591/591**, 0 failures/errors/skips,
in 38m36s on disposable `emulator-5554`; testcase time totals 2302.094 seconds.
JUnit XML is preserved at
[`docs/animals-phase5c2-ocean-review/api35-full-android-test.xml`](docs/animals-phase5c2-ocean-review/api35-full-android-test.xml).
No production source changed after that full run; the later change was test-only
capture setup, and its focused route run passed. `assembleDebug`,
`assembleDebugAndroidTest` and `lintDebug` passed; lint reports 0 errors, 5
warnings and 2 informational findings (none on changed files). Emulator
viewport overrides are not physical tablet acceptance. Actual TalkBack, switch
access, child use and audible voice quality remain owner-managed checks.

## Phase 5C.3 — Woodland Explore (2026-10-27)

The active Explore Habitats chooser contains Ocean and Woodland. Woodland uses
the approved 1448×1086 `woodland_008_homes_choices.png` composite, decoded at
half size, with image-normalized Rabbit and Fox targets and labeled alternatives.
Focused API 35 tests cover selection replacement, bilingual facts, replay,
Sound Off, Options return, Activity recreation, navigation, and phone/short
landscape plus tablet-size emulator viewports at 1×, 1.5× and 2× German text.
Tablet dimensions are emulator overrides. These checks do not establish physical
device, child-use, TalkBack or switch-access acceptance. Fresh full JVM suite:
**588/588 passed**. The full API 35 suite passed **595/595** with 0 failures,
errors or skips in 59m 2s on disposable four-vCPU/6-GB `emulator-5554`; its XML
is preserved in the review directory. Focused final route test **1/1** also
checks normalized hotspot bounds against the rendered scene. `assembleDebug`,
`assembleDebugAndroidTest`, `lintDebug` and `git diff --check` passed. A prior
full run stopped at 185/595 when its emulator disconnected; the completed rerun
supersedes it. Genuine before/after hotspot captures are included in the gallery.
Full results and the screenshot gallery are recorded in the [Phase 5C.3 review](docs/animals-phase5c3-woodland-review/REVIEW.md).

## Phase 5C.4 — Underground cutaway Explore (2026-10-29)

Underground is the third active unscored Explore Habitats choice. The 4:3
cutaway uses a generated opaque background, existing Mole/Rabbit cutouts and a
new transparent Earthworm layer. API 35 tests check each image hotspot against
its normalized source-scene bounds, selected semantics, named alternatives,
bilingual facts, replay/Sound Off behavior, Options return, Activity recreation,
navigation and portrait/landscape/tablet emulator viewport overrides. The
Earthworm target was enlarged after visual review. The review retains 14
earlier genuine screenshots and 14 current-source captures from the complete
API 35 route test. The HTML gallery displays the current-source set at
1080×2400, 2400×1080, 1280×720, 1600×2560 and 2560×1600 (tablet dimensions are
emulator overrides), plus German 1.5× and 2×. Earlier captures and raw test
copies are preserved; the gallery links to the current-source captures.

Fresh full JVM suite: **591/591 passed**, 0 failures/errors/skips. The complete
unfiltered API 35 suite passed **599/599**, 0 failures/errors/skips, on disposable
`emulator-5554` (4 virtual CPUs, 6 GB RAM) in 46m 51s. This includes Underground,
Ocean/Woodland routes, Animal Groups compatibility, Home navigation and the
existing app instrumentation regressions. The complete XML and UTP textproto
are retained in the review package. A forced `testDebugUnitTest --rerun-tasks`
passed **591/591**. Fresh `assembleDebug assembleDebugAndroidTest lintDebug
--rerun-tasks` passed; lint reports 0 errors and 5 existing warnings.
`git diff --check` passed. The historical 595/595 is superseded for this
implementation. Physical devices, child use, actual TalkBack and switch access,
audible offline voice, and owner approval of generated-art provenance/use remain
owner-managed acceptance.

## Phase 5C.5B — Freshwater Explore (2026-10-30)

Freshwater adds a fourth functional habitat with a 4:3 pond background and
independent Frog and Duck layers. It remains unscored and offline, with
language-independent selected identity, labeled controls and replay. Focused
API 35 testing passed **10/10**, with 0 failures/errors/skips on disposable
`emulator-5554`. The route test captured English/German selection, Options
return, Activity recreation, phone portrait/landscape, short landscape,
tablet-size emulator viewports, and German 1.5×/2×. Tablet dimensions are
emulator overrides. The fresh full JVM suite passed **595/595** and the
complete unfiltered API 35 suite passed **602/602**, each with 0
failures/errors/skips. The API run used disposable `emulator-5554` and took
45m 53s. `assembleDebug`, `assembleDebugAndroidTest` and `lintDebug` passed;
lint reports 0 errors and 5 existing warnings. `git diff --check` passed.
The complete API test XML is retained in the
[Freshwater implementation review](docs/animals-phase5c5-freshwater-review/REVIEW.md).
Generated-art owner approval, physical-device/child-use review, TalkBack,
switch-access and audible offline voice quality remain owner-managed.
## Phase 5C.6 — Match Animals to Habitats

This assessed activity uses a distinct activity/revision and its own durable
session namespace. It is a fixed seven-question pack with question-specific
accepted habitat IDs; do not validate it against a universal one-animal/one-
habitat map. The Rabbit scene question intentionally accepts Woodland and
Underground. A wrong choice records an attempt and offers retry; Continue after
a correct answer is explicit and must be idempotent. Checkpoint schema v2
persists accepted-answer sets while v1 choice checkpoints restore as a singleton
accepted answer. Regression coverage must protect the original Animal Groups
AGR1 journal, activity identity, content revision and four-animal Water/Land
pool.

Focused coverage includes the bilingual question bank, answer-set evaluation,
v1/v2 checkpoint restore, language-independent identity, attempt/completion
idempotency, Activity recreation, Options return, navigation and visual review.
Phase 5C.6 final evidence: focused JVM **47/47**, full JVM **607/607**, and
**603/603 complete unfiltered API 35 instrumentation** tests passed, zero
failures/errors/skips; focused matching instrumentation **1/1** passed.
`assembleDebug`, `assembleDebugAndroidTest`,
`lintDebug` (0 errors, 5 warnings) and `git diff --check` passed. The API run
used only disposable `emulator-5554` and took 42m 23s. Full XML, UTP and runner
diagnostics are retained in the Phase 5C.6 review package. Keep emulator
viewport overrides distinct from physical-device acceptance.

### Phase 5C.6A — matching copy and responsive polish

Copy-only edits that retain task meaning/answers must be tested against saved
frozen wording: encode and restore a pre-polish matching checkpoint and verify
its identity/accepted sets remain intact. New sessions use current copy. Assert
the unchanged seven task IDs and all accepted-answer sets, especially the two
valid Rabbit scene contexts. API 35 route review should capture Rabbit,
Earthworm and Rabbit shelter wording in both languages, Help and Earthworm
feedback. In short landscape, verify the complete prompt and named animal are
visible together; choices and Replay may scroll. Final C6A reports belong in
`docs/animals-phase5c6a-matching-polish-review/`; earlier C6 totals do not
validate changed production code.

Final Phase 5C.6A acceptance evidence: focused JVM **11/11**, fresh full JVM
**609/609**, focused matching API 35 **1/1**, and final complete unfiltered API
35 **603/603**, with 0 failures/errors/skips. An initial complete run had one
unrelated Seasons checkpoint-serialization assertion fail; the isolated test
and complete rerun both passed. Keep that initial result in the review record.
`assembleDebug`, `assembleDebugAndroidTest` and `lintDebug` passed; lint has 0
errors and 5 existing warnings. The final-source gallery contains 25 genuine
emulator captures. Do not claim OS process-death, physical-device, actual
TalkBack/switch-access, offline voice-quality or child-use acceptance from
these checks.


## Number Stories (2026-11-16)

Native adding/taking-away situations within 5/10 use pond/dinosaur and picnic/apple
settings. Structured unique facts derive narration, targets and equations; fixed
initial references/change, editable boards, bounded Undo, explicit zero, changed
Check evidence and four atomic journals preserve the existing shared contracts.
Final local verification (completed 2026-11-20): **719/719 JVM**, both debug APKs,
lint (0 errors, 7 existing warnings, 2 informational findings), **11/11 phone**
and **4/4 tablet** checks, with zero test failures/errors/skips. Phone covers
the new route/owner, four layouts, existing quantity route/owner, startup and
bilingual 33-entry Home. Tablet repeats all eight mode/range/setting combinations
at EN/DE 1×/1.5×/2× in portrait/landscape, keyboard, Undo, zero, stable >=48dp
slots and fixed-reference visibility. The gallery has 84 genuine captures
(20 production, 32 phone component, 32 tablet component); 15 were visually reviewed.
Raw direct-runner text, explicitly labelled derived summaries, source/APK hashes,
initial screenshot-fixture failures and cleanup are in
[the review](docs/number-stories-2026-11-16/README.md). Recorded source and both
APKs stayed identical during resumed validation. Emulator overrides were cleared,
original airplane mode 1 preserved, and the owned AVD closed; original Medium
Phone configuration hash is unchanged. Catalogue/motion and source/document
whitespace/gallery
checks pass. Two new route/owner cases join the focused CI selection.
This does not claim hosted or full-app
instrumentation validation. Physical S24/Fire, child use, audible installed offline
voices, true TalkBack/switch operation and signed upgrade remain NOT RUN.

## Same Amount (2026-11-20)

Final local verification (2026-11-23): 732/732 JVM, debug app/test assemblies and lint (0 errors, 7 existing warnings, 2 informational findings). Final combined API 35 phone selection passed 11/11; final tablet layouts passed 4/4, zero failures/errors/skips. Checks cover conserved count across selection/movement/Undo, zero and maximum boundaries, mixed relation generation, changed explicit assessment, exact saved selection/answer/history, deduplicated uncertain progress writes, silent lazy audio ownership and compatible Number Stories nouns. Phone includes actual new route/owner/four layouts, existing Number Stories route/owner, startup and bilingual 34-entry Home. Layouts cover both ranges/objects, zero/max, EN/DE 1×/1.5×/2×, portrait/landscape, keyboard and >=48dp targets. Seventy-four genuine final screenshots, thirteen visually reviewed, are tied to the final source/APK hashes.

Earlier failed/interrupted image-readiness fixtures and post-install zero-test startup ANRs remain separately recorded. Shared board bitmap decoding/loading gate corrected partially rendered groups; final runtime passed after a no-wipe restart of the same AVD. Root cause and general startup/performance acceptance are not established. No new browser, full-app instrumentation or hosted result is claimed. Physical S24/Fire, child use, real TalkBack/switch access, audible offline voices and signed upgrade remain NOT RUN.

Implementation and current verification: [Same Amount review](docs/same-amount-2026-11-20/README.md).


## Longer / Shorter (2026-11-23)

Final app validation (2026-11-24): 742/742 JVM, both debug APKs and lint (0 errors, 7 existing warnings, 2 informational findings); focused native phone selection 9/9 passed. Checks cover balanced deterministic generation, unchanged lengths across bounded movement/Undo, alignment-gated and changed-answer assessment, saved phases, corrupt/uncertain/concurrent journals, deduplicated shared progress and lazy silent audio ownership. Phone includes production 5/10 route, owner, four EN/DE large-text/keyboard layouts, existing Same Amount route/owner and startup. The test-only capture helper was strengthened without changing the app APK; the actual route plus four phone layouts passed again (5/5). These repeat part of the nine-case selection. Final tablet layouts passed 4/4 at 1600×2560 / density 240. All three scoped native selections have zero failures/errors/skips; repeated cases are not additional unique tests. Seventy-four genuine final screenshots (twelve visually reviewed) are tied to final app/capture-test identities and verified device hashes. Emulator overrides were cleared and the owned AVD closed.

At the Length checkpoint, a separate all-Home check passed German35 but failed English in the retained-WebView DOM wait; a software-renderer English retry also failed. Root cause was unconfirmed and the Home verification gap was recorded as P0. The subsequent Home readiness/framework-recreation section below records the corrected verification and the separate disposal-crash follow-up; these earlier attempts are not a successful bilingual Home check. Earlier fixture failures/interrupted attempts remain separately retained. No new browser, full-app instrumentation or hosted result is claimed. Physical S24/Fire, actual TalkBack/switch use, child comprehension, audible installed offline voices and signed upgrade remain NOT RUN.

Implementation and verification: [Length comparison review](docs/length-comparison-2026-11-23/README.md).

## Home retained-web readiness and framework recreation (2026-11-24)

Test-only correction: wait separately for the asynchronous WebView document (bounded 30s), then retain 10s live DOM assertions with one outstanding JavaScript probe. Home route identity is captured from real framework saved state during actual Activity recreation. All route/mode checks remain; each retained web entry also restores exact displayed question text and serialized state. No app/dependency changes.

Final API35 selection passed **12/12**, zero failures/errors/skips, in 605.11s: English/German Home35 each (70 actual recreations), Numbers WebView Options/recreation, Length and Same Amount route/owner, startup and four Wash Hands component cases. Build/test APK and lint pass (0 errors, 7 existing warnings, 2 info). Runtime APK is identical to the validated Length checkpoint; no new JVM run claimed. Raw direct-runner evidence and labelled derived summaries are in [the Home review](docs/home-legacy-timeout-2026-11-24/README.md).

The initial diagnostic reached all three English web entries, then aborted with a Compose SlotTable disposal crash after Wash Hands; German was not started. Keep that separate from the earlier DOM timeout. The final run clears the Home verification gap; it does not establish the specific earlier renderer slowdown/disposal cause or claim a runtime crash/performance fix. BACKLOG retains the disposal follow-up. All88 original journal/preference/WebView-profile files were restored and hash-verified; generated data was retained in cache. Settings and original Medium Phone config unchanged, owned AVD gracefully closed. No browser/hosted/full-app/physical/child/actual TalkBack/switch/offline-voice acceptance claimed.

## Compose disposal investigation and Wash Hands lifecycle regression (2026-11-24)

No app/dependency change or reproduced crash. A one-off replay of the earlier manual-save sequence through entry 25 passed 1/1 (226.832s), with stage/pre-teardown diagnostics. Its source and APK identity remain in evidence; the temporary probe was removed from default sources/final test APK. The recorded Compose SlotTable failure remains open, without attribution to Wash Hands or a claimed runtime fix.

New actual EN/DE WashHandsLifecycleTest passed 2/2 (151.996s): partial/wrong/completed/new-round work, Options with framework recreation, background/return, repeated Home disposal and Activity teardown with the available-step grid mounted. Thirty-four exact journal-byte checks cover lifecycle preservation; each language performs six actual recreations, six background round trips, five Home disposals and one final mounted-grid Activity teardown. Eight checked-position attempts and one completion per case prove navigation/restoration does not duplicate progress. Scoped original stores are restored in finally.

Existing four Wash Hands layouts plus startup passed 5/5 (111.106s) on the same final test APK. Build/lint passed in 28s (0 errors, 7 existing warnings, 2 info). Two new parameter cases join future focused CI; no hosted result claimed. No new JVM/full-Home run: unchanged runtime's 742 JVM and Home 70 recreation results are baseline evidence. All88 original journal/preference/WebView-profile files restored and hash-verified, settings/original Medium Phone config unchanged, generated data retained, owned AVD closed. Physical/child/actual TalkBack/switch/offline voice and browser/hosted/full-app acceptance remain separate. [Review and raw evidence](docs/compose-disposal-2026-11-24/README.md).


## Order by Length (2026-11-25; locally verified 2026-11-26)

Code-complete native three-strip ordering starter; physical acceptance remains
separate. Full JVM 751/751 passed; both debug APKs and lint passed (0 errors,
7 existing warnings, 2 information). New phone 6/6 passed: production 5/10 route,
exact restoration/Undo/retry, shared 17 attempts/two completions, old comparison
journal preservation, lazy silent owner and four EN/DE keyboard/large-text
component layouts. Compatibility 9/9 passed: old comparison route/owner/four
layouts, Home EN36/DE36 with all 72 framework recreations, and startup. Tablet 4/4
repeats new layouts at 1600×2560 / density 240; not 19 unique cases. All completed
selections have zero failures/errors/skips. Forty-two unaltered captures match
device hashes; twelve visually reviewed. Initial stale Home assertions and the
blocked pre-run adb invocation are retained separately. Phone phase logcat rolled
out before archive across the overnight pause; completed raw runner text remains.
The historical Compose disposal crash remains OPEN; no runtime fix claimed.

Only owned AVD used; all 88 original app file paths/bytes and settings restored,
generated data retained, overrides cleared, Medium Phone configuration unchanged,
owned emulator gracefully closed and process/device absence verified. Future CI
adds new route/owner; no hosted/full-app/browser result claimed. S24/Fire, child,
actual TalkBack/switch, audible offline voices and signed upgrade remain NOT RUN.
See [review/gallery/evidence](docs/length-order-2026-11-25/README.md).


## Everyday vocabulary / noun-number v2 — 2026-12-18

Full JVM 773/773; both debug APKs/lint pass (0 errors, 7 warnings, 2 informational).
Actual published v1 journals protect wrong/solved/completed 5/10 rounds and their
progress origins, with v2-only Play again. Android: 33 distinct cases pass across
final layouts 16/16 and 17 unchanged route/owner/startup/Home cases. Initial scoped
33 had 25 passes and eight stale six-word expected-listen totals; exact dynamic
count and all ten-word coverage pass. Runtime APK is byte-identical across runs;
test APK identities, raw failure/pass logs and derived case counts are explicit.
No full-app or hosted candidate result is claimed. New route and sentence-owner
cases join CI. Twelve device PNGs are hash-verified, eight visually reviewed;
production and 2× text component viewport/inset limits are distinguished. Original
89 app files/bytes/settings restored. Physical/child/assistive/audible/upgrade/OS
process-death acceptance remains separate. [Review and evidence](docs/vocabulary-expansion-2026-12-18/README.md).


### School Start / Vocabulary artwork guard — 2026-12-20

The first school-readiness milestone adds pure restoration/stale-action checks,
owner speech-policy tests, all four words × three modes × EN/DE × phone/short/tablet
portrait/tablet landscape × font scales 1/2, plus genuine Options/language/
background/framework-recreation route tests. Hidden models must be absent from
text, accessibility and audio; reveal alone is silent. Production route checks
compare existing Vocabulary selection, frozen checkpoint and journal/progress bytes.
Vocabulary failure checks inject missing/corrupt target and distractor art, reject
invalid answers at UI/owner boundaries, retry only failed loads and preserve exact
checkpoints. Focused CI includes owner and artwork screen regressions plus School
Start owner/layout/route classes. Results and known limits belong in the
[dated evidence review](docs/school-start-2026-12-18/README.md).

Published manual run 226 subsequently exposed an intermittent existing display-
capture regression on the unchanged baseline: one of 121 emulator cases failed.
The [investigation](docs/ci-capture-2026-12-20/README.md) retains the original hosted
reports. Its exact timing cause and a focused fix remain pending; the 54 local
School Start/Vocabulary/Home cases do not include that capture regression.

## Spatial Copying — 2026-12-22

Protect deterministic balanced 5/10 targets, intentional empty positions, reversible
placement/movement/swap/removal/Undo, changed explicit checks and stale-action
rejection. Verify exact board/selection/helper/history restoration, uncertain and
concurrent journal writes, corruption preservation and idempotent progress delivery.
Exercise lazy Off audio ownership, hidden-result silence, EN/DE Options/recreation,
short/large-text keyboard controls and equal source/work geometry. Existing Pattern
Builder IDs/journals remain compatible after sharing the shape renderer. Current
results and remaining physical/assistive/audio checks are recorded in the
[implementation review](docs/spatial-copy-2026-12-22/README.md).

## Adult-led companions — P6 — 2026-12-22

Check all five canonical-art ideas and five reused phrases, hidden model semantics,
silent Reveal/restore, chosen pause/resume, stale state/language callbacks and lazy
Off audio. Assert exact saved task fields through actual Options/background/
recreation and preserve existing Vocabulary/journal/progress bytes. Exercise EN/DE,
large text, keyboard/56dp actions and the shared bag Do together presenter. Final
scope/results and separate physical/child/assistive/voice acceptance live in the
[implementation review](docs/together-companions-2026-12-22/README.md).
