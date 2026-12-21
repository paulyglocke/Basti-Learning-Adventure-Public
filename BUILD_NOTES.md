# School Start P0 + P1 — 2026-12-20

Implemented from published `3f6f151`: Vocabulary essential-artwork assessment guard/real retry and one native bilingual school-bag journey. [Scope, gallery and complete local evidence](docs/school-start-2026-12-18/README.md). Full JVM 779/779, Android 54 distinct cases, debug app/test builds and lint pass (0 errors, 7 warnings, 2 information). Four canonical images and 14 device-hash-verified screenshots reviewed. All 89 original emulator files/settings restored; emulator closed. No assets/content/progress migration or commit/push.

Owner requested investigation of hosted manual run 226. The test-only capture helper now waits for exact full-display/window pixel agreement, with the original exact assertion preserved; a nonfocusable-cover regression reproduces the stale-frame failure. Two previously blocked route tests exposed zero-byte journals in the original emulator backup and missing route visibility updates; both issues now have fixes. Final checks: 779 JVM cases plus the zero-byte regression (780 total), final app/test builds and lint; full 150-case Android selection passed with zero failures. Installed APK identities match and the original 89 emulator files/settings were restored. [Capture evidence and final local report](docs/ci-capture-2026-12-20/README.md). Hosted verification on the new commit remains pending.

---

# Everyday vocabulary expansion — build and QA 2026-12-18

Validated checkpoint based on published `f33a7696` (base hosted run 224 passed).
Adds shared box/brush/shoe/tooth vocabulary, new Vocabulary quizzes and noun-number
revision 2 with explicit published-v1 continuation. [Implementation, curriculum
plan, gallery and complete evidence](docs/vocabulary-expansion-2026-12-18/README.md).

Full JVM **773/773**, app/test assembly and lint pass (0 errors, 7 warnings,
2 informational). Android: **33 distinct cases pass** across final layouts
**16/16** (194.814s) and **17** unchanged route/owner/startup/Home cases. Initial
33 had 25 passes/eight failures solely at an old six-word expected-listen total;
corrected coverage and all raw initial/final logs are retained. The app APK stayed
byte-identical across Android selections. One initial forged-fixture setup failure
preceded the green JVM run. No full-app/hosted candidate/browser claim.

Twelve screenshots device-hash verified; eight visually reviewed and all four
original imagegen assets inspected. Data/settings restoration matches all 89
original files. Physical/child/assistive/audible/upgrade/OS-process acceptance is
separate. Owner requested commit/push; hosted candidate confirmation is pending. Full handoff is in
SESSION_HANDOFF.md.

---

# V1 verification and fixes

## P1 visual-system checkpoint — 2026-10-04

Verified clean main at `6e9f3c6` after `2b9f675`. Shared NativeActionButton,
NativeTextChoice, NativeSupportMessage and native completion presentation are already
adopted in their established scopes; they are not new unfinished rollout tasks.

NativeQuestionProgress takes one-based current/total, ContentLanguage and Modifier.
It owns only “Question N of M” / “Frage N von M”, headlineSmall typography and natural
wrapping. Consumers: Prepositions practice, Seasons recognition/next/before,
Vocabulary FIND/NAME and Wilma quizzes. Callers retain state derivation and placement;
`progress` / `seasons-progress` tags and completion wording are preserved. Ordering
placement counts remain custom. Wilma's quiz counter changed from default Text styling
to headlineSmall; no progress bars, percentages, animation or automatic announcements.

NativeActivityTitle takes the already-authored title and optional Modifier and uses
headlineMedium. Seasons/Jahreszeiten, Vocabulary Booster/Wortschatz and
Wilma’s Week/Wilmas Woche retain their exact wording, placement and spacing. These
three title sites had no tags. Prepositions has no equivalent activity title and remains
intentionally excluded. Prompts, Replay and navigation are not combined with titles.

Image-choice sharing was inspected and deliberately deferred: Vocabulary FIND's
centred fixed-100dp artwork, hint-only label, animal semantics and fallback differ from
Seasons ordering's 4:3 artwork, always-visible label and missing-art gate. Their filled
versus outlined interaction containers also remain caller-owned. Sharing Fit alone adds
little value; a configurable wrapper is not justified yet. No image-choice implementation
was made. Wilma colour-cued illustrated/day choices, selected borders, ordering and
auto-follow stay custom; Prepositions scene artwork is passive. Separate Listen controls,
learning/audio/session behaviour and completion are unchanged by these slices.

Recorded validation before the commits: progress slice — 365/365 JVM and 12/12 focused
emulator screen tests; title slice — 365/365 JVM and 10/10 focused emulator screen tests.
Both had zero failures/skips, successful assembleDebug/assembleDebugAndroidTest and
clean diff checks. Full instrumentation and lint were not run for these slices. This
2026-10-04 documentation sync runs no tests/builds and adds no new validation claim.

Physical S24/Fire acceptance remains separate and pending for these presentations:
EN/DE portrait, both short landscapes, 1.5× font, wrapping/scroll reachability,
TalkBack/keyboard, touch targets and disabled contrast; specifically review Wilma's
larger quiz counter. Preserve earlier accepted learning-flow results without treating
them as acceptance of the new presentation. Earlier dated entries below are historical.

## Wash Hands: semantic sequence assembly — 2026-09-30

Started clean at `95f2be9`. No commit/push. Existing Sorting, Wilma, Seasons, Follow,
animal artwork and all authored existing content remain unchanged.

Inspected WilmaOrder and SeasonsOrder: both use OrderedPlacement for correct-next-item
prefixes and retry locks. That policy cannot support free arrangement/removal before Check.
Added SequenceAssembly in the existing sequencing package and reused OrderedPlacement's
seeded scramble. No duplicate correct-prefix engine or risky Wilma migration. Future
convergence must preserve their existing policies; full twelve-month bounds/progress need
an explicit later review (current shared domain supports 2–10, this consumer exactly four).

Wash Hands / Hände waschen provides water on → wet hands → soap → rinse. Available cards
are unnumbered and individually listenable. Tap/keyboard appends; Remove returns a step;
Check evaluates the full order; wrong orders remain editable. Optional Help names the first
mismatching position only. No image/drag/animation/new reward system. Shared balloons and
Again/Home, existing audio policy and lazy owner-local engine. Opening/restore/return are
silent. Step Listen is normal content access, not hint/attempt evidence. All/Questions/Off
and busy-release versus stale-speech gating follow the established owner pattern.

Activity revision 1/content 1.1 uses its own WHS1 atomic/checksummed journal with exact
presentation, construction, Check count, last checked order, support/language/revision and
pending progress. Each explicit Check records four actual position outcomes; successful
Check adds existing completion. Partial progress delivery deduplicates after restore.
No shared checkpoint/progress schema or SortingHost change.

Focused JVM: **14/14 passed, 0 failed/errors/skips** (6 SequenceAssembly, 3 content/progress,
5 host persistence). Production and instrumentation Kotlin compile passed on the first
run; only existing MainActivity VIBRATOR_SERVICE deprecation warning. Focused emulator
**9/9 passed, 0 failed/errors/skips**, first run (4 owner/audio, 1 route/recreation,
4 EN/DE portrait/both landscape 1.5× UI cases). Keyboard setup uses InputMode.Keyboard,
asserts focus and exactly one append. Wrong Check→Hint→remove/rebuild→completion passed.
`git diff --check` and new-file whitespace checks passed. No full JVM, full instrumentation,
lint or separate APK assembly run under the owner's bounded-validation instruction.
The debug/test APKs were packaged as part of focused instrumentation. No failed runs.

Commands run:
```sh
export JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home'
export ANDROID_HOME='/Users/paulbell/Library/Android/sdk'
export ANDROID_SERIAL=emulator-5554
./gradlew testDebugUnitTest --tests '*SequenceAssemblyTest' --tests '*WashHands*' compileDebugAndroidTestKotlin --console=plain
./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.package=com.bellfamily.bastischool.ui.washhands --console=plain
git diff --check
```

Local broad validation still required:
```sh
./gradlew testDebugUnitTest --console=plain
./gradlew connectedDebugAndroidTest --console=plain
./gradlew assembleDebug --console=plain
./gradlew lintDebug --console=plain
```

S24: audition EN/DE instruction and each independent step Listen in All/Questions/Off;
verify no auto-speech on opening/return, stale cancellation, rapid Options/Home during work,
keyboard/D-pad/TalkBack labels and exactly-one placement, portrait/both landscapes/1.5×
scrolling, incorrect Check→Help→remove/rebuild→correct, balloons/Again/Home, and true
process-restored partial/support state. No physical acceptance claimed. Text-only starter
requires working audio/adult support for a non-reader; it is not a complete hygiene routine.

## Animal Groups keyboard-test correction — 2026-09-29

Preserved the existing uncommitted Animal Groups implementation. The owner-reported
11-test run had 7 passes and 4 Selected=true failures. Each failure's semantics tree
identified the correct animal Button, with Selected=false and Focused=false. The test
requested focus without first leaving Android touch input mode. Existing Vocabulary
artwork and shared-button keyboard tests explicitly request InputMode.Keyboard.

Applied that same setup to AnimalGroupsScreenTest, asserted RequestFocus succeeds and
assertIsFocused before injecting Enter, retained assertIsSelected, and added state plus
exactly-one SortAction.Select callback assertions. Wrong→Help→correct, touch-based
remaining placements and completion assertions are unchanged. No production code,
semantics, input handler, business logic, artwork, busy/epoch handling or Colour Sort
behaviour changed; no custom key handler or duplicate selection path was needed.

Validation: focused Animal Groups instrumentation **11/11 passed, 0 failed/errors/skips**
on emulator-5554 (EN/DE, portrait/both landscapes, 1.5×). This includes owner busy/audio,
restoration, image fallback and completion coverage. `git diff --check` and changed-test
whitespace check passed. JVM was not rerun: this correction changes only test setup,
not production/domain behaviour. No full suites or lint. No commit or push.

Command:
```sh
JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home' ANDROID_HOME='/Users/paulbell/Library/Android/sdk' ANDROID_SERIAL=emulator-5554 ./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.package=com.bellfamily.bastischool.ui.animalgroups --console=plain
```

S24 acceptance still requires real keyboard/D-pad and TalkBack focus/activation,
selection outline, touch correction/help/completion, EN/DE and large-font orientations.
Automated keyboard injection is not a physical-keyboard or TalkBack acceptance claim.

## Animal Groups: second sorting consumer — 2026-09-29

Started clean at `31dde95` (Colour Sort committed), with Follow busy-state fix `9c5e406`.
No commit/push. No artwork or Follow behaviour changes.

Implemented four canonical animals: whale/dolphin → Water, horse/rabbit → Land.
Shared Sorting.kt is unchanged. Extracted the existing Colour Sort durable journal to
SortingHost/SortingContent, preserving CSR1 bytes and all existing colour behaviour.
Animal Groups adds content/evidence mapping, a thin durable host, owner-local image/audio
owner and native screen/Home route. AGR1 activity revision 1/content 1.1 uses the shared
progress codec, not a new progress system. Explicit tap selection/category placement,
optional EN/DE Help, immediate correction, exact partial restoration and shared balloons.
No drag, new artwork, full curriculum or future activity implementation.

Opening is deliberately silent and creates no TTS engine, even with Sound On. Explicit
speech actions use the existing lazy controller. Busy releases before any epoch-gated
speech side effect; tests specifically change visibility/language during pending work.
Canonical PNGs are sampled on a worker with a four-image owner-local cache and Fit display;
missing/corrupt images remain passive. Water/Land cues and neutral selection outlines do
not require colour recognition. Actual child recognition of cues requires physical review.

Validation budget follows the owner's instruction: no full JVM, instrumentation matrix,
full instrumentation, lint or APK assembly in this session. Focused run selected 22 JVM
cases: 10 new Animal Groups, 1 frozen Colour Sort compatibility fixture, 6 existing
Sorting and 5 existing Colour Sort host cases. First compile found test-only missing
SessionId imports and unsupported JVM ImageIO; corrected imports, left actual decoding
in the Android test and used path/signature checks in JVM. Next run: 21/22 passed; one
fixture used an invalid semantic ID before reaching the reducer. Corrected it to a
well-formed unknown ID and reran only AnimalGroupsTest: **4/4 passed, 0 failures/errors/skips**.
All 22 selected cases therefore have passing evidence across the focused runs.
`git diff --check` and new-file whitespace checks passed.
Production and Android instrumentation test sources compiled successfully; the only
reported production compile warning was the existing VIBRATOR_SERVICE deprecation.
Instrumentation tests are written/compiled, NOT executed: 4 EN/DE portrait/landscape
1.5× keyboard/tap cases, 4 owner/audio cases, 2 artwork/fallback cases and 1 native
route/recreation/language case. Do not treat these as executed physical/layout acceptance.

Local commands from repository root:
```sh
export JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home'
export ANDROID_HOME='/Users/paulbell/Library/Android/sdk'
export ANDROID_SERIAL=emulator-5554
./gradlew testDebugUnitTest --tests '*AnimalGroups*' --tests '*ColourSort*' --tests '*Sorting*' --console=plain
./gradlew testDebugUnitTest --console=plain
./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.package=com.bellfamily.bastischool.ui.animalgroups --console=plain
./gradlew connectedDebugAndroidTest --console=plain
./gradlew assembleDebug --console=plain
./gradlew lintDebug --console=plain
git diff --check
```

S24: verify full animal visibility/Fit, Water/Land cue understanding without reading,
selected outline/TalkBack/keyboard, wrong→Help→correct, placement and completion balloons,
portrait/both short landscapes/1.5×, Sound Off/Questions/All in EN/DE, quick Options/Home/
background during work (never stuck busy), process-restored order/selection/help/placements.
No physical acceptance claimed. Historical full-suite timeout from Colour Sort remains
historical evidence, not a validation result for this new slice.

## Colour Sort: first native sorting consumer — 2026-09-29

Started from clean main `bdd939b`. This work is uncommitted; no push or physical-device
installation. Follow and canonical artwork are unchanged.

The pure `learning/sorting` primitive owns semantic membership, selection, placement,
attempt/support state and completion. It knows no colours, shapes, coordinates, audio or
storage. Colour Sort supplies two clearly distinct categories (red/blue) and four native
pictorial objects (one ball and one block in each colour). CoreContent colour names are
reused; no generated or recoloured artwork. This is a fixed four-item set, independent
of the shell's 5/10 quiz-round preference, not the full Colours curriculum.

Interaction is tap an object, then tap a colour group; keyboard activation uses the same
placement operation. Drag is intentionally deferred. Selection has an explicit border
and semantic state; wrong placement retains the selected object for immediate correction.
Optional Help names its category without placing it. Correct objects move into groups.
No timers, lives, punitive marks, score display or automatic solving.

The seeded tray order and exact partial state are durably journalled using the existing
ordering-host pattern: atomic writes, checksum, stale-writer protection, pending shared
progress events and idempotent delivery. Activity revision 1/content version 1.1 are new
Colour Sort identities; no shared checkpoint/progress schema changed. Only placements
produce attempts; Replay/Help record support without progress events. Completion requires
all four correct placements and uses shared balloons/actions. Home suspends the round;
re-entry restores it; Again starts a fresh set. Restores and background returns are silent.
Owner-local speech uses the existing lazy controller, EN/DE and Sound Off policy.

Validation so far: focused sorting/Colour Sort JVM **14/14**, full JVM **340/340**;
focused Colour Sort emulator **7/7**, all final runs zero failures/errors/skips.
assembleDebug passed; lintDebug **0 errors, 3 existing warnings, 2 informational findings**.
Full emulator regression: **104/133 completed: 103 passed, 1 failed, 0 skipped;
29 not run**. Android aborted with `keyDispatchingTimedOut` during the existing
TellMeRouteTest after long emulator delays. The same test passed **1/1** when rerun
independently. This supports an environment/timing issue but is not a full-suite pass;
a complete healthy-emulator regression remains outstanding. No unrelated test or
production code was altered to mask the failure. `git diff --check` and new-file
whitespace checks passed.
The first instrumentation compile needed the experimental keyboard-test API opt-in.
The next run was 6/7: the owner test observed a pending main-thread publication; its
synchronization and journal-fixture cleanup were corrected. Final focused rerun passed
without changing production behaviour or weakening assertions.

Commands (repository root):
```sh
export JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home'
export ANDROID_HOME='/Users/paulbell/Library/Android/sdk'
export ANDROID_SERIAL=emulator-5554
./gradlew testDebugUnitTest --tests '*Sorting*' --tests '*ColourSort*' --console=plain
./gradlew testDebugUnitTest assembleDebug lintDebug --console=plain
./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.package=com.bellfamily.bastischool.ui.coloursort --console=plain
./gradlew connectedDebugAndroidTest --console=plain
git diff --check
```

Focused emulator coverage includes EN/DE portrait, both German short landscapes at
1.5× text, keyboard/tap completion, wrong→Help→correct, shared balloons, Home/Again,
actual shell recreation/language change, Sound Off and cold/lazy speech cancellation.
JVM coverage includes non-colour membership, stale/duplicate actions, corrupted state,
partial restore, pending-progress retry/deduplication and independent/supported evidence.

Manual emulator EN portrait inspection found all four objects, both groups and actions
visible without overlap/clipping (`/private/tmp/basti-sort-review-en.png`, local evidence
only). German/short-landscape/1.5× reachability is covered by focused instrumentation;
this is not physical visual acceptance.

S24 acceptance remains required: colour clarity, understandable group destinations and
selected state, tap/keyboard/TalkBack focus and spoken labels, portrait/both landscapes
at 1.5×, immediate self-correction, shared balloons, offline EN/DE speech/Sound Off,
Home/Options/background/recreation and process-restored partial placement. No physical
acceptance is claimed. Future Compare & Discover, Maths, Practical Life/School Skills
and Story Adventures can supply semantic categories/items; none is implemented here.

## Follow physical-acceptance corrections — 2026-09-29

Started clean at 4ccff04. No artwork, wording, shared session/audio/progress, completion
or navigation changes. No commit/push or physical-device installation.

Confirmed covers were empty opaque Material Buttons painted after the image with
matchParentSize, only while answers were enabled. There is no memory/reveal exercise:
the intended task is visible one-step animal recognition/listening. Replaced the overlay
with one labeled clickable image container and an explicit 150dp slot. Fit/ripple and
keyboard activation remain; missing art is passive, answered/retry states disable taps.

Confirmed immediate repetition: CandidateTaskGenerator shuffles unique definitions,
not unique targets; different four-animal contexts can request the same animal. The
Follow-local seeded finite selector now skips the previous target without discarding
candidates. New rounds revision 3/content 1.3; v1/v2 saved plans remain exact, including
old repeats. Retry/Replay and returning to an existing task can still repeat the current
instruction intentionally. No shared generator or checkpoint schema change.

The production primary color is #2E7D5B: the empty default Button explains the observed
dark green. Its matchParentSize covered the entire measured slot, not the Fit artwork
bounds; heightIn(min=150dp) did not cap that slot. Orientation changes its extent, not
the cause. No equivalent overlay implementation exists elsewhere in native source.

Tests cover original-generator reproduction, 2,002 new seeded 5/10 rounds with no
adjacent targets, deterministic complete snapshots, all-target reachability, v1/v2/v3
restoration with retry/support and Again upgrade, visible image pixels, one labeled
interactive target, bounded size, missing-art passivity, EN/DE portrait/both landscape
at 1.5× text and unchanged wrong/retry/correct/Next flow.

Validation: focused `*Follow*` JVM filter **8/8** (7 Follow tests plus one existing
Seasons method matched by the filter); full JVM **326/326**; focused Follow emulator
**7/7**, all final runs zero failures/errors/skips. assembleDebug passed; lintDebug
0 errors / 3 existing warnings / 2 informational findings; git diff --check passed.
First instrumentation attempt: 3 passed / 4 failed, solely the new fallback-child tag
lookup in merged semantics. Corrected to useUnmergedTree for that diagnostic child;
the single labeled interactive target assertions remain intact. Rerun 7/7 passed.
No production fix or existing assertion was weakened in response. ADB initially needed
host execution because sandbox sockets were denied. Full app instrumentation was not
rerun: changes are Follow-local, with its complete focused package and full JVM tested.
Canonical artwork and every other asset remain unchanged (empty asset diff).

Commands (repository root):
```sh
export JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home'
export ANDROID_HOME='/Users/paulbell/Library/Android/sdk'
export ANDROID_SERIAL=emulator-5554
./gradlew testDebugUnitTest --tests '*Follow*' --console=plain
./gradlew testDebugUnitTest assembleDebug lintDebug --console=plain
./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.package=com.bellfamily.bastischool.ui.followinstructions --console=plain
git diff --check
```

S24 checks remain: four animals visible before any tap in EN/DE; portrait/both short
landscapes and 1.5× text; correct labels/TalkBack/keyboard focus and ripple; wrong→Retry→
correct→Next; Replay/audio cancellation; resumed old round unchanged; newly started
5/10 rounds without adjacent targets. Old saved repeats are intentionally preserved,
and the first target of a separate new round is not constrained by the prior round.
No commit or push. No new work started.


## Final resumption: owner Park 9 replacement and completed validation

The previously running full emulator suite completed **122/122**, zero failures/errors/skips,
BUILD SUCCESSFUL in 22m 14s. It was not rerun. This result predates the owner's Park 9
replacement; focused replacement decode validation is recorded separately below.

The owner supplied the replacement `park_009_turn_taking.png`. It is preserved unchanged:
PNG RGB, 1448×1086, SHA-256 `e4ec416f5c06ac6e25a4342b3b0430400516061c3f8a247f990ee6eda8915a78`.
Desktop visual review shows two seated children facing each other, coherent seesaw
beam/pivot/handles, and one standing pink-clothed waiting child. Existing “Who is waiting?” /
“Wer wartet?” is retained. Park 9 is now PASS at desktop review, pending S24 acceptance.
The original BOTH finding and hash remain in AUDIT.json prior_review; original contact
sheets remain BEFORE evidence. Current classifications: 58 PASS, 23 PROMPT_FIX corrected,
0 ARTWORK_FIX/BOTH/REVIEW_REQUIRED. This does not replace physical acceptance.

Only this owner-supplied Scene Description PNG changed; the other 80 remain byte-identical.
Combined with the 21 Prepositions crops, 22 of 178 packaged rasters differ from HEAD;
156 remain unchanged. No new image was generated or edited by the agent in this resumption.
The ASCII tellme-completion-de.png extraction is invalid and is NOT visual evidence.
Completion interaction is covered by the passing focused and full instrumentation tests.

### Final replacement validation

After the owner replacement: Python **36/36**, generator freshness passed, raw asset
hygiene **175 scanned / 174 CLEAN / 1 existing ambiguous mouse / 0 errors or strong
signatures**. Targeted Android `TellMeArtworkTest#allApprovedScenesIncludingCroppedPanelsDecode`
**1/1 passed**, decoding all 81 current images; APK packaging succeeded (50s run).
The owner's Park 9 SHA-256 was rechecked unchanged after validation; other 80 Scene
Description PNGs match HEAD. No full suite rerun was necessary for this image-only update.
Earlier completed code validation: focused JVM **69/69**, full JVM **323/323**, focused
instrumentation **22/22**, full instrumentation **122/122**, all zero failures/errors/skips;
assembleDebug passed; lint **0 errors, 3 existing warnings, 2 informational findings**.
The full suite predates the owner image replacement. Final diff/whitespace check passed.
No valid completion screenshot was recovered; no visual claim relies on the ASCII file.
No commit, push, checkout, reset, clean, pull or physical-device installation was performed.

Replacement-specific commands (same JAVA_HOME / ANDROID_HOME / emulator-5554 as above):

```sh
/private/tmp/basti-ci-deps-validation/bin/python -m unittest discover -s scripts -p 'test_*.py'
/private/tmp/basti-ci-deps-validation/bin/python scripts/generate_scene_descriptions.py --check
/private/tmp/basti-ci-deps-validation/bin/python scripts/audit_asset_hygiene.py --output docs/asset-hygiene/ASSET_AUDIT_AFTER.csv
./gradlew connectedDebugAndroidTest '-Pandroid.testInstrumentationRunnerArguments.class=com.bellfamily.bastischool.ui.tellme.TellMeArtworkTest#allApprovedScenesIncludingCroppedPanelsDecode' --console=plain
git diff --check
```

Earlier checkpoint (before owner replacement):


## Physical acceptance corrections — 2026-09-29

Work remains uncommitted; no push or physical-device installation. This checkpoint
supersedes the current acceptance claims below without rewriting their history.

Prepositions: preserved and reverified the preceding 21 lossless crops (six strong
separator/sliver cases plus 15 individually reviewed gutters). Exact crops, dimensions
and hashes remain in docs/asset-hygiene/REPAIRS.json and REPAIR_REPORT.md. All retained
pixels match the baseline crop; 157 other packaged rasters remain byte-identical.
Raw audit without review overrides passes: 175 scoped images, 174 CLEAN, one existing
ambiguous mouse image, zero strong signatures/errors. All 52 Prepositions are clean.
The fixed-size rule was validation-only; PNG RGB/RGBA, minimum 1280×960 and 4:3 ±5%
replace exact 1448×1086. Fit, semantic IDs, paths, revision 2/content 1.2 and v1 restore
remain unchanged. No Prepositions production Kotlin or learning behavior changed.

Tell Me: reviewed all 81 actual production images against selected EN/DE runtime copy.
Baseline classifications: 57 PASS, 23 PROMPT_FIX (corrected), one BOTH (Park 9, open),
zero ARTWORK_FIX-only / REVIEW_REQUIRED. Full evidence, all non-PASS decisions and
all 245 normalized field replacements are in docs/tellme-visual-qa/REVIEW.md,
AUDIT.json and CONTENT_CHANGES.json. Contact sheets preserve before copy.
All 81 PNGs remain unchanged. Repository content revision is now 1.4, schema 1.
Jungle 4 / Woodland 5 missing-home objectives were explicitly narrowed to visible
locations/actions/groups, not silently defended using generation intent.

Confirmed fixes: Ocean 6 asks what the turtle is eating; Ocean 8 locates the crab in
the cave; Jungle 4 asks where the awake sloth hangs; Jungle 5 asks what the elephant
does with its trunk; Classroom 3 specifies the blue backpack. EN/DE and linked
support/models are aligned. Shared model heading: “You could say:” / “Du könntest
sagen:”. Park 9 still needs reviewed replacement artwork with coherent seesaw geometry
and exactly one waiting child. Its production image/copy are deliberately unchanged;
a wording patch would not solve the physical defect. Do not call this fully accepted.

Tell Me previously never rendered the shared balloon component. COMPLETE now supplies
a completion-only owner ID to NativeCompletionCelebration and the existing guarded
shell pop-sound path. Non-final scenes cannot trigger it. Repeat/category/Home remain
available without popping; sound/lifecycle cancellation uses existing policy. No quiz,
score, progress, microphone, TTS ownership or checkpoint changes were introduced.

Validation so far: Python 36/36; focused JVM 69/69; full JVM 323/323; focused emulator
22/22 (Tell Me, Prepositions, shared celebration), all zero failures/errors/skips.
assembleDebug passed; lintDebug: 0 errors, 3 existing warnings, 2 informational findings.
Generator check and two regenerations were byte-identical. Full emulator result will
be recorded below when complete. Diff whitespace check passes.

Initial attempts: sandbox socket denial required normal host Gradle execution; an
implicit Compose maxHeight receiver compile error was corrected by capturing the outer
constraint; one old German test expectation still said “unter dem Stein” and was
updated narrowly to the corrected “in der Höhle”. Final focused runs passed; no test
was weakened or unrelated production behavior changed.

Physical checks remain: S24 corrected prompts and relations, blue backpack/cave,
final shared balloons (including Sound Off), portrait/both landscapes and large font;
Fire acceptance separately. Desktop visual review and green automation do not prove
physical acceptance. Stop here; do not start the next feature.


### Reproducible validation commands for the combined acceptance fixes

Repository root, pinned scripts/requirements.txt dependencies in isolated venv:

```sh
/private/tmp/basti-ci-deps-validation/bin/python -m unittest discover -s scripts -p 'test_*.py'
/private/tmp/basti-ci-deps-validation/bin/python scripts/generate_scene_descriptions.py --check
/private/tmp/basti-ci-deps-validation/bin/python scripts/generate_scene_descriptions.py
/private/tmp/basti-ci-deps-validation/bin/python scripts/generate_scene_descriptions.py --check
/private/tmp/basti-ci-deps-validation/bin/python scripts/generate_scene_descriptions.py
/private/tmp/basti-ci-deps-validation/bin/python scripts/generate_scene_descriptions.py --check
/private/tmp/basti-ci-deps-validation/bin/python scripts/audit_asset_hygiene.py --output /private/tmp/basti-physical-raw-final.csv
export JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home'
export ANDROID_HOME='/Users/paulbell/Library/Android/sdk'
export ANDROID_SERIAL=emulator-5554
./gradlew testDebugUnitTest --tests '*TellMe*' --tests '*SceneDescription*' --tests '*Prepositions*' --tests '*Celebration*' --console=plain
./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.package=com.bellfamily.bastischool.ui.tellme,com.bellfamily.bastischool.ui.prepositions,com.bellfamily.bastischool.ui.common -Pandroid.testInstrumentationRunnerArguments.class=com.bellfamily.bastischool.ui.tellme.TellMeScreenTest,com.bellfamily.bastischool.ui.tellme.TellMeRouteTest,com.bellfamily.bastischool.ui.tellme.TellMeArtworkTest,com.bellfamily.bastischool.ui.prepositions.PrepositionsArtworkTest,com.bellfamily.bastischool.ui.prepositions.PrepositionsArtworkScreenTest,com.bellfamily.bastischool.ui.prepositions.PrepositionsScreenTest,com.bellfamily.bastischool.ui.common.CompletionCelebrationTest --console=plain
./gradlew testDebugUnitTest assembleDebug lintDebug --console=plain
./gradlew connectedDebugAndroidTest --console=plain
git diff --check
```

Generated Kotlin SHA-256 after both cycles:
`77694479d262f0ebf119fa1ca5cffd2286be6b0b3c78e7b59aadd78db5416dd2`.
Complete changed-file inventory: [CHANGED_FILES.txt](docs/tellme-visual-qa/CHANGED_FILES.txt).

## Prepositions asset hygiene closure — 2026-09-28

Started from clean `fbc7082`, matching origin/main with green Actions run 36378511734.
Reconfirmed exact 1448×1086 was validation-only: the existing sampled loader accepts
variable dimensions and Compose uses Fit in a 4:3 frame. Replaced the exact-size rule
with readable RGB/RGBA PNG, minimum 1280×960, aspect ratio 4:3 ±5% inclusive. The
largest reviewed width crop is 4.49%; manifest entries still pin each image's actual
size/mode/hash. No production Kotlin, semantic IDs/paths, wording, activity revision 2,
content 1.2, v1/content-1.1 recovery, checkpoint/journal or progress changes.

Repaired all six confirmed separators and individually reviewed/repaired all 15
cosmetic gutters. 21 PNGs changed by crop only; retained pixels match baseline exactly.
31 other Prepositions PNGs and all other asset families remain byte-identical: 157 of
178 packaged rasters unchanged in this pass. No padding/resampling/generated art.
All 21 deferred Prepositions hygiene cases are closed; zero cosmetic candidates remain
retained/deferred. Mouse is still ambiguous, outside this task. Existing original body
truncations at untouched image edges were neither worsened nor reconstructed.

Evidence and exact crops/dimensions/hashes are in the second-pass section of
[REPAIR_REPORT](docs/asset-hygiene/REPAIR_REPORT.md), appended REPAIRS.json records and
new after/PREPOSITIONS_2026_09_28 contact sheets. Original BEFORE and first-pass repair
history/contact sheets are preserved. Current validator exits 0: 174 clean, one ambiguous,
zero strong signatures/errors among 175 scoped images; all 52 Prepositions decode cleanly.

Validation: Python 35/35, generator current, focused Prepositions JVM 30/30,
full JVM 321/321, focused emulator 10/10; build passed; lint 0 errors, 3 existing warnings,
2 informational findings. Full emulator 122/122 passed, zero failures/errors/skips.
The full run spanned the session interruption and reported 8h 15m elapsed; it was not
restarted or weakened. Diff/new-text whitespace checks passed. No failed test runs. No physical S24/Fire acceptance. Owner checks remain image clarity,
Fit margins and recognition on both devices. No commit or push; no next task started.


Commands (repository root; pinned dependencies installed in an isolated venv):

```sh
python3 -m pip install -r scripts/requirements.txt
python3 -m unittest discover -s scripts -p 'test_*.py'
python3 scripts/generate_scene_descriptions.py --check
python3 scripts/audit_asset_hygiene.py --output docs/asset-hygiene/ASSET_AUDIT_AFTER.csv --review docs/asset-hygiene/REVIEW_DECISIONS.json
export JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home'
export ANDROID_HOME='/Users/paulbell/Library/Android/sdk'
export ANDROID_SERIAL=emulator-5554
./gradlew testDebugUnitTest --tests '*Prepositions*' --console=plain
./gradlew testDebugUnitTest assembleDebug lintDebug --console=plain
./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.package=com.bellfamily.bastischool.ui.prepositions --console=plain
./gradlew connectedDebugAndroidTest --console=plain
git diff --check
```

Actual Python interpreter for this pass: `/private/tmp/basti-ci-deps-validation/bin/python`,
with repository-pinned Pillow 12.3.0 / NumPy 2.5.3 installed during the preceding CI fix.
No dependency or workflow change. Full-resolution six-sliver review and individual
cosmetic edge review preceded editing; after contact sheets reviewed all 21 results.

The original exact-size JVM assertion now checks minimum size/aspect/mode and exact
manifest dimensions/hashes. The instrumentation loader assertion no longer assumes
724×543; all 52 files decode and repaired sources have smaller widths as expected.
The existing four-orientation/large-font screen scenario now exercises NEXT TO, IN FRONT OF
and NEAR, preserves its action/fallback assertions, and adds byte-exact checkpoint round-trip
before answering. Existing v1 revision tests were run unchanged.

## Asset hygiene pass — 2026-09-27

Started from clean `856303b` after Follow v1.1. Reviewed 42 edge candidates among
175 scoped rasters (178 packaged files including 3 excluded authoring references).
Repaired dog/horse top separator remnants on unchanged RGBA canvases and cropped
18 Scene Description panels/gutters without resampling. All retained pixels match
baseline exactly; 155 other scoped assets plus 3 references remain byte-identical.
No production Kotlin, content wording, manifests, session/audio/navigation or signing changes.

21 Prepositions candidates are deliberately unchanged: their fixed 1448×1086 RGB
contract prevents crop-only repair, and scenic padding would invent content. Mouse
remains ambiguous. The conservative validator intentionally still exits 1 for six
strong deferred Prepositions signatures; this is not a fully clean library claim.
See [repair report](docs/asset-hygiene/REPAIR_REPORT.md) for exact paths, crops,
hashes, dimensions, classifications, before/after sheets, commands and deferrals.

Validation: validator tests 6/6; Scene Description Python 22/22; generator current;
focused JVM 84/84; full JVM 321/321; focused emulator rendering/decode 22/22, no
failures/skips. assembleDebug passed; lint 0 errors / 3 existing warnings / 2 info.
Diff/whitespace checks passed. Initial Gradle/ADB sandbox socket errors were resolved
by approved host execution; no test assertions failed. No physical S24/Fire acceptance.
Owner authorized committing/pushing this pass. No next feature started. Owner review should cover
repaired image clarity/Fit on S24/Fire and decide how to handle Prepositions dimensions.

## Vocabulary canonical artwork — 2026-09-27

Started clean `522f671`. Replaced live Vocabulary glyph rendering in Explore, FIND
answers and NAME prompt images with the existing dinosaur, snake, whale, horse,
crocodile and fish canonical PNGs. Explicit semantic-ID/path binding is presentation-only;
no filename is derived from visible text. All six images decode on the existing owner
worker once at first visibility, use a bounded six-image cache (including failures),
and are sampled to at most 384px per dimension. No asset I/O in Compose, no Home eager
loading, no additional executor/global cache/dependency. Late publication is ignored after
owner clear; its existing worker shutdown remains unchanged.

Fit preserves the whole animal inside the existing 100dp FIND / 160dp Explore/NAME
frames. Existing animal-label semantics remain on the wrapper; the bitmap has no duplicate
content description or click target. EN/DE fallback text is passive and cannot submit,
score, advance or write progress. Missing one animal does not suppress other loaded images;
a fresh owner retries failed reads. No new selected/correctness styling or image-choice
abstraction. NAME NativeTextChoice, answer locking, separate Listen, support, completion,
mode/order and audio remain unchanged.

No content/activity version bump: this binds canonical presentation to unchanged semantic
quiz records, without changing authored meaning/text, saved fields or generated tasks.
The historical context.vocabulary.temporary_animal_visual stays stable for saved-round and
progress compatibility; the artwork upgrade does not claim new generalisation evidence.
The legacy migration model is retained but its glyph is no longer rendered. All asset bytes,
browser, signing/distribution and other activities remain unchanged.

Commands (repository root; Android runs target only emulator-5554):

```sh
export JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home'
export ANDROID_HOME='/Users/paulbell/Library/Android/sdk'
export ANDROID_SERIAL=emulator-5554
./gradlew testDebugUnitTest --tests '*Vocabulary*' --console=plain
./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.package=com.bellfamily.bastischool.ui.vocabulary --console=plain
./gradlew testDebugUnitTest assembleDebug lintDebug --console=plain
./gradlew connectedDebugAndroidTest --console=plain
git diff --check
```

Focused JVM **36/36**, full JVM **317/317**, focused instrumentation **14/14**, full
instrumentation **117/117**; no failures or skips in these final runs. Build/lint passed:
**0 errors, 3 existing warnings**
(two UnusedAttribute, one SetJavaScriptEnabled), **2 existing informational findings**
(AutoboxingStateCreation). Full instrumentation result pending.

New coverage checks six exact semantic/path bindings, PNG alpha/header/dimensions and
agreement with existing celebration bindings; real Android decode/cache/failure isolation;
all three UI modes in EN/DE, 1.5× font, portrait and both short landscapes; no extra
interactive image/label, keyboard answer activation, Listen independence, retry/help/locking,
and image failure/reappearance leaving checkpoint bytes unchanged. Existing route coverage
also checks real horse artwork before/after recreation and language switching.

Initial infrastructure: sandbox blocked Gradle/ADB sockets; rerun outside sandbox.
Initial new JVM test compile used desktop ImageIO unavailable to this Android test
classpath; replaced with PNG-header checks plus Android decode tests. No production fix
or existing test weakening was needed. First screenshot retrieval occurred after Gradle
removed the test app, so it yielded no valid capture; no visual acceptance claimed from it.

No physical S24/Fire acceptance. Remaining checks: recognition with Basti, image clarity,
portrait/both landscapes, larger system/support text, TalkBack/keyboard/focus, touch/insets,
and normal signed upgrade retaining settings/progress and an existing Vocabulary round.
Browser tests are not rerun because no browser sources changed.


## Native Tell Me / Erzähl mal v1 — 2026-09-26

Started clean `6deabf6`. Added one native Home destination, with nine category controls
in bundled manifest order. Dedicated TellMeFlow/State and Activity-scoped TellMeViewModel
implement nine-picture conversations: TALK → MODEL on the same image → explicit Next;
Help and grown-up support do not assess or advance anything. Completion is acknowledgement
only, with Again/another category/Home. No quiz host, answer state, score, progress event,
speech request, microphone, grading, network or durable conversation checkpoint.

Runtime uses only BundledSceneDescriptions.repository() (unchanged content 1.3). Prompt
priority is QUESTIONS → STARTER_PROMPTS → EXPANSION_PROMPTS, locally authored in the
active language. All 81 have a prompt (27 QUESTIONS / 54 STARTER_PROMPTS). Only 27 have
sentence-starter/words Help and examples/models: absent optional support/model text in
the other 54 is omitted, not invented. Adult support is limited to principle/focus and
one expansion pair. Titles are the minimal image semantics: no authored visual-alt field
exists. No review cautions, targets or arbitrary metadata become child answer rules.

Tell-Me-specific image loading runs on one worker with a one-scene cache, bounds decode
and power-of-two sampling to at most 1024 pixels per dimension. Compose renders Fit within the available viewport height (at most 420dp);
request epochs reject obsolete results, streams close, and the worker shuts down with
its owner. Missing/corrupt artwork displays calm text without advancing. No canonical
PNG, source metadata, generator or generated catalogue changed. Other native activities,
legacy browser, speech ownership, signing/distribution and session/progress schemas are
unchanged. Shared NativeActionButton and NativeSupportMessage were reused unchanged.

State contains category, index 0..8, TALK/MODEL/COMPLETE and Help/grown-up flags. Language
is a rendering input. Options/background/configuration retain state; Home/back-to-Home
resets to landing. A new process has no conversation to restore and opens category
selection. This is intentional, not a durable quiz-session recovery claim.

Validation commands (repository root; emulator only):

```sh
export JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home'
export ANDROID_HOME='/Users/paulbell/Library/Android/sdk'
export ANDROID_SERIAL=emulator-5554
./gradlew testDebugUnitTest --tests '*TellMe*' --tests '*SceneDescription*' --console=plain
./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.package=com.bellfamily.bastischool.ui.tellme --console=plain
./gradlew testDebugUnitTest assembleDebug lintDebug --console=plain
./gradlew connectedDebugAndroidTest --console=plain
python3 scripts/generate_scene_descriptions.py --check
python3 -m unittest discover -s scripts -p 'test_scene_descriptions.py'
git diff --check
```

Focused JVM: **27/27** (12 Tell Me flow, one navigation, 14 existing Scene Description).
Focused instrumentation: **7/7** (four EN/DE/portrait/both-landscape cases at 1.5× font,
including short 240dp height; two loader cases; one real native route/recreation case).
Tests cover explicit progression/completion/repeat/Home, support visibility and bounded
selection, missing-language omission, keyboard activation, 56dp actions, text overflow,
real first/later artwork, missing/corrupt fallback and passive failure state. Route tests
verify Options EN→DE, Activity recreation, background return, no WebView and Home reset.
Full JVM: **315/315**. Python: **22/22**; generator `--check` current (9 categories / 81).
Final viewport-aware focused instrumentation: **7/7**; final full instrumentation:
**111/111**, zero failed/skipped. Full JVM remains **315/315** on the final production
source. `assembleDebug` and `lintDebug` passed: **0 errors, 3 existing warnings,
2 informational findings**. `git diff --check` and all nine new Kotlin files' whitespace
checks passed. The preceding full rerun also passed 111/111 before the final viewport cap;
the final rerun confirms that last responsive adjustment. No existing tests were removed
or weakened. All 81 canonical PNGs, source metadata and generated catalogue have no diff.

Initial checks: sandbox denied the local Gradle/ADB socket, rerun with permission. First
compile identified missing Tell Me imports in MainActivity; corrected. First focused JVM
run was 26/27: a new reflection assertion counted Compose's generated static `$stable`
field; it now checks actual instance fields. No learning behavior or existing test was
weakened. A focused build also reported multiple Kotlin daemon sessions, with no test
failure. The first full emulator run finished **110/111**: existing
NativeActionButtonTest.allRolesExposeButtonSemanticsTargetsAndRespectDisabledState failed
with “No compose hierarchies found” during startup, not a role/assertion regression.
Tests were not weakened. Cold-booted Medium_Phone_API_35 without wiping data for rerun.
During review, replaced a conflicting capped-height/aspect-ratio combination with an
explicit bounded Fit frame and added a non-overlap assertion. Its first test compile
used an unavailable DpRect.height property; corrected to bottom minus top. The first cold-boot focused rerun was **3/7**: two portrait cases requested keyboard
focus while still in Android touch mode, and two landscape cases used a strict dp cap
without allowing physical-pixel rounding. The new tests now explicitly request keyboard
mode (as existing shared-button tests do) and allow one physical pixel for the cap;
focus activation and non-overlap assertions remain. The subsequent final focused run
passed **7/7**, with no production changes for those test-setup failures. Final source
JVM/build/lint passed before emulator rerun (0 errors, 3 existing warnings: two
UnusedAttribute and one SetJavaScriptEnabled; 2 existing AutoboxingStateCreation infos).

Emulator EN Reef Actions and DE zoo captures were inspected: full compositions, readable
prompts, distinct Help/Continue/adult/Home controls and no visible overlap. The final
image frame additionally caps height to the available viewport, so short landscape can
show the whole picture after scrolling to it; focused geometry checks cover both rotations.

No S24/Fire physical acceptance. Remaining owner checks: EN/DE reading/content quality,
image clarity/full composition, portrait/both landscapes, larger system/support text,
TalkBack/image-title repetition and keyboard order, touch targets/insets, Options/language,
background/recreation, intentional Home/new-process reset, offline use and normal signed
upgrade preservation of existing settings/progress. Detailed authored image alternatives,
new speech-ready content or durable open-ended participation are separate future decisions.


## Prepositions 52-scene artwork/content expansion — 2026-09-26

Started clean `main` at `57cf7b1`. The native pack now has 13 relation definitions,
11 animal subjects and exactly the manifest's 52 authored scenes. The explicit typed
PrepositionsArtwork catalogue maps semantic scenes to local paths; no unrestricted
animal × relation generation or runtime JSON. The original six relations' wording
and IDs are unchanged. All seven supplied new EN/DE labels/phrases fit the existing
sentence construction without correction. In/inside remain vocabulary variants,
not an assertion of distinct mastery. Seeded 5/10 rounds select distinct scenes and
four choices with one preferred spatial contrast. Pairwise exclusion avoids in/inside,
under/below, on/above and next_to/near appearing together; EN and DE labels are unique.

New sessions use activity revision 2/content 1.2. PrepositionsContent.restore accepts
only v2/1.2 or v1/1.1 and validates the complete saved authored question. V1 membership
is frozen to the original four animals/six relations; its choices, task IDs, versions,
wording, index/score/retry/support/completion remain intact. Play Again uses v2. A tiny
optional restorer parameter in DurableSessionHost leaves other consumers' strict
restoration unchanged. Checkpoint/journal schema 1, atomic writes, pending-event
verification/deduplication and incompatible-journal preservation are unchanged.

The ViewModel worker decodes the current PNG once (sample size 2: 724×543) through a
one-scene cache. Compose receives the bitmap through one shell argument; no shell
refactor. PositionSceneImage now uses a 4:3 frame and ContentScale.Fit, preserving
position-scene and localized scene description. Missing/corrupt art produces calm
EN/DE fallback text and does not submit an answer or change learning state. The
previous-version action remains available. Failed loads stay cached until a different
scene or recreated owner; no decode loop. Original PositionGeometry and its six-relation
assertions remain historical regression evidence only, not the normal renderer.
No PNG, metadata manifest, browser, signing/distribution, TTS, session reducer or
progress schema was changed. NativeTextChoice/Listen/actions and completion stay intact.

Validation commands (emulator only, never the stable physical installation):

```sh
export JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home'
export ANDROID_HOME='/Users/paulbell/Library/Android/sdk'
export ANDROID_SERIAL=emulator-5554
./gradlew testDebugUnitTest --tests 'com.bellfamily.bastischool.learning.prepositions.*' --console=plain
./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.package=com.bellfamily.bastischool.ui.prepositions --console=plain
./gradlew testDebugUnitTest assembleDebug lintDebug connectedDebugAndroidTest --console=plain
git diff --check
```

- Focused JVM: **29/29 passed**, 0 failures/errors/skips. All 52 manifest paths,
  unique scene/task identities, RGB PNG dimensions and committed SHA-256 hashes checked;
  exact non-Cartesian animal sets and EN/DE labels/phrases/subjects/sentences checked.
  400 deterministic 5/10 rounds cover all 13 relations and choice constraints.
- V1 restoration tested independently against frozen original authoring/generation:
  all 24 definitions covered; byte-exact unanswered/retry/support/answered snapshots;
  pending attempt/completion delivery retains identity and deduplicates; completed
  restore and Play Again to v2; forged/new references and valid-checksum incompatible
  journals reject without overwrite. Existing host tests now also exercise v2 recovery.
- Focused instrumentation: **9/9 passed**, 0 failures/errors/skips. Real land/flying/
  underwater PNG decode, one-scene cache/eviction, missing/corrupt fallback; EN/DE
  description, 1.5× text, portrait/both short landscapes, separate Listen/Replay/Help/
  Retry/Next, unchanged answer locks and fallback state isolation. Existing route test
  still exercises Options, recreation, both landscape orientations and Home/return.
- Initial focused UI run: **7/9 passed**, two new ratio assertions measured clipped
  viewport bounds rather than full layout. Corrected the test to use unclipped bounds;
  a test-only DpRect accessor compilation issue was then corrected. No production fix
  or weakening of existing tests. The final 9/9 rerun passed.
- Full JVM: **302/302 passed**, zero failures/errors/skips.
- German 1.5× portrait and reverse short-landscape test captures were visually inspected:
  labels remain readable and separate Listen controls retain their layout; the deliberately
  short viewport scrolls through the full image/answer area. Full image layout remains 4:3.
- Art README/sanity integration notes updated; their approved visual review is preserved.
- Full emulator instrumentation: **104/104 passed**, 0 failures/errors/skips.
- `assembleDebug` and `lintDebug`: **passed**; combined build successful in 8m 41s.
  Lint: **0 errors, 3 existing warnings, 2 informational findings** (UnusedAttribute ×2,
  SetJavaScriptEnabled ×1; AutoboxingStateCreation ×2). Existing MainActivity
  VIBRATOR_SERVICE deprecation compiler warning remains unrelated to this change.
- `git diff --check` and whitespace checks for all six new Kotlin files passed.
  Final tree contains only intended code/tests/docs; no generated or artwork files.
- Initial sandbox Gradle/ADB socket restrictions required approved outside-sandbox
  execution; no physical device was addressed. Browser tests omitted: source untouched.

Physical S24/Fire acceptance remains separate: image clarity and all spatial distinctions
(especially near/next-to and in/inside vocabulary), EN/DE/offline/ALL/QUESTIONS/OFF,
Replay, Help/Retry, portrait/both landscapes/large text, TalkBack/insets, 5/10 completion,
Options/background/process recreation and an in-place signed upgrade with a v1 round
and existing progress. No commit or push; no next task started.

## Lazy owner-local native TTS — 2026-09-26

Continued clean-main baseline `d94d581` with the prior audit's four uncommitted docs
preserved. DefaultAudioController now accepts an engine factory while retaining its
existing eager-engine constructor. The factory executes once after a current request
passes policy/priority and has nonempty sanitized speech. Settings/context/readiness
and unused close cannot create TTS. First speech waits in the existing active slot;
replacement, OFF, navigation and language cancellation invalidate it as before.
An initialized engine is reused per owner; close forwards once if created. Failed
initialization/construction does not loop or allocate a replacement engine.

Prepositions, Seasons, Wilma and Vocabulary ViewModels all supply the same lazy
factory mechanism. Their Application-only AndroidViewModelFactory constructor is
preserved via @JvmOverloads; an optional factory permits real-owner instrumentation
with a counting fake. Existing Activity-scoped ownership is unchanged. Home/OFF has
zero native clients, but still the one unchanged legacy MainActivity client. No legacy,
UI, wording/content, voice-selection, QUEUE_FLUSH, navigation/session/progress, artwork,
signing/distribution or browser changes. First use can now encounter normal cold TTS
initialization latency; no second Listen is required and no speech-policy change occurs.

New tests: 13 pure LazyAudioController cases plus 8 NativeOwnerLazySpeechTest cases
(two per actual ViewModel). The latter prove hidden/OFF/settings remain unallocated,
first eligible Listen is retained, English then German reuse one engine, return stays
silent, existing factory construction is available, and disposal closes once or never
constructs. Shared tests cover pending replacement/navigation/language/OFF, late ready,
empty/suppressed requests, immediate readiness, close during playback/init and failures.

Commands (JDK/SDK environment below; instrumentation uses emulator only):

```sh
export JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home'
export ANDROID_HOME='/Users/paulbell/Library/Android/sdk'
export ANDROID_SERIAL=emulator-5554
./gradlew testDebugUnitTest --tests 'com.bellfamily.bastischool.audio.*' --tests 'com.bellfamily.bastischool.LegacySpeechTest' --tests 'com.bellfamily.bastischool.learning.*.*AudioTest' --console=plain
./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.bellfamily.bastischool.audio.NativeOwnerLazySpeechTest --console=plain
./gradlew testDebugUnitTest assembleDebug lintDebug connectedDebugAndroidTest --console=plain
git diff --check
```

- Focused speech JVM: **78/78 passed**, zero failures/errors/skips.
- Focused owner instrumentation: **8/8 passed**, zero failures/errors/skips.
- Full JVM: **292/292 passed**, zero failures/errors/skips.
- Full emulator instrumentation: **98/98 passed**, zero failures/errors/skips.
- Combined Gradle validation: **BUILD SUCCESSFUL** (9m 44s); assembleDebug passed.
- lintDebug passed: **0 errors, 3 existing warnings, 2 informational findings**
  (UnusedAttribute ×2, SetJavaScriptEnabled ×1; AutoboxingStateCreation ×2).
- `git diff --check` and new-test whitespace checks passed. No test retry was needed.
- Initial sandboxed ADB query could not bind its local socket; approved outside-sandbox
  query found only emulator-5554. No test was weakened or production workaround added.

No physical S24/Fire use or acceptance. Check first-use EN/DE latency, OFF→On→Listen,
leave/background/language change during cold initialization, rapid Replay, missing
voices and actual vendor stop/shutdown behavior. Factory counters prove allocation
policy, not physical engine-service process counts. Final commit review included the earlier
audit documentation and both new test files; no code correction or expensive suite rerun
was needed. The owner subsequently authorized committing and pushing both slices together.

## Native Listen / TTS ownership audit — 2026-09-26

Started clean main `d94d581`. Audit only: **no production or test changes**. Searched
all app sources for TextToSpeech, speech wrappers/callbacks, speak/stop/shutdown,
Compose remember/DisposableEffect, language selection and Listen controls. Traced
MainActivity wiring/lifecycle, four ViewModels/adapters, shared controller/platform
port, legacy JS/bridge, tutorials and completion Replay. Detailed construction,
control inventory and risk assessment are in NATIVE_ARCHITECTURE_SPEC.md's observed
TTS ownership audit; VOICE_AUDIO_SPEC remains policy authority.

Result: four eagerly initialized Activity-scoped native ViewModel TTS clients plus
one Activity-owned legacy client (**five**, including Home/OFF). Recomposition and
ordinary navigation add none; route/background cancellation preserves stopped clients
until ViewModel clearance/Activity destruction. Native app-context ownership, main-thread
callbacks, epochs and request IDs protect against stale speech/results. No confirmed
playback/lifecycle defect or leak found. Five-client eager allocation is a demonstrated
resource concern; potential legacy setVoice/stop error-handling asymmetry is documented,
not claimed as a reproduced failure. No architecture rewrite or singleton introduced.

Focused validation executed:

```sh
export JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home'
export ANDROID_HOME='/Users/paulbell/Library/Android/sdk'
./gradlew testDebugUnitTest --tests 'com.bellfamily.bastischool.audio.*' --tests 'com.bellfamily.bastischool.LegacySpeechTest' --tests 'com.bellfamily.bastischool.learning.prepositions.PrepositionsAudioTest' --tests 'com.bellfamily.bastischool.learning.seasons.SeasonsAudioTest' --tests 'com.bellfamily.bastischool.learning.wilma.WilmaAudioTest' --tests 'com.bellfamily.bastischool.learning.vocabulary.VocabularyAudioTest' --console=plain
git diff --check
```

**65/65 JVM tests passed; 0 failures/errors/skips**: AudioController 23,
SystemSpeechEngine 12, LegacySpeech 7, SpeechSanitizer 3, PrepositionsAudio 4,
SeasonsAudio 5, WilmaAudio 3, VocabularyAudio 4, CelebrationSound 4.
Covers ALL/QUESTIONS/OFF, repeated replacement, EN/DE/offline voice selection,
initialization/pending cancellation, stale/duplicate callbacks, close during init,
failed stop, adapter lifecycle/restore and independent celebration sound.
No additional tests duplicate these existing cases; actual Android service lifetime
and multi-client audible cancellation remain physical/instrumented platform gaps.

Reviewed the unchanged current-main Compose evidence from the preceding slice:
12 focused / 90 full emulator tests passed, including separate Listen/answer touch
and keyboard callbacks, disabled answer vs enabled Listen, route/language/recreation.
These tests do not prove vendor speech output (route tests commonly use OFF).
The unchanged full JVM baseline is 279/279; assembleDebug/lintDebug passed with
0 lint errors / 3 existing warnings / 2 informational findings. Those expensive
suites were **not rerun for this docs-only audit**. No emulator/device/browser run
was performed in this audit. Final diff check passed; only four documentation files
changed. No commit/push.

Recommended follow-up: narrowly test lazy creation within existing native engine
ownership, proving no unused engine at Home/OFF and correct first-use/init/cancel/close
behavior before extending the app. No new engine/service/global singleton is required
by this audit. Physically check EN↔DE/offline/missing voices, repeated Listen across
all four activities, rapid Options/Home/Back, background/recreation and actual resource
release on S24/Fire. Do not treat earlier learning-flow acceptance as this audio matrix.

## Vocabulary NAME text-choice adoption — 2026-09-26

Started clean main `98c62fe`. Only Vocabulary NAME / “What Is It?” text answers now
call the existing `NativeTextChoice`. The localized label, ordered ContentId,
`SessionAction.Answer(nextAttempt, id)` callback, `canAct && UNANSWERED` gate,
`answer-<id>` tag, fill width and existing **72dp minimum** are preserved. Shared
neutral outlined/bodyLarge/semibold/wrapping presentation replaces the filled answer
button. No component API, correctness styling, animation or extra semantics added.

FIND's filled glyph/picture choices and hint-revealed labels are unchanged. Separate
`Listen` / `Hören` controls keep their own ContentId callback and remain enabled
when an answer locks (subject to the same existing readiness gate). Explore, support,
prompts, feedback, completion, content/generation, reducers, restoration/progress,
audio and navigation are unchanged. No MainActivity, artwork, browser, dependency,
signing/versioning/distribution changes.

Added `VocabularyTextChoiceTest`: four EN/DE portrait / German landscape-left/right
cases at 1.5× font in bounded 280×480dp / 700×240dp viewports. Checks real authored
labels, shared semibold typography, no text overflow, Button semantics without a
redundant content description, >=72dp answer height, busy/save-failure gates, exact
submitted ContentId/AttemptId, wrong-answer lock/retry, Help retention, stable choices,
keyboard focus/Enter, correct lock, repeated-tap isolation, independent Listen before
and after locking, and Next/Home scroll reachability. Existing FIND/help/listen,
10-question German completion and route/restoration tests remain unchanged.

Commands (all Gradle commands use the environment below; instrumentation targets
only `emulator-5554`, never the data-bearing physical S24):

```sh
export JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home'
export ANDROID_HOME='/Users/paulbell/Library/Android/sdk'
export ANDROID_SERIAL=emulator-5554
./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.bellfamily.bastischool.ui.vocabulary.VocabularyScreenTest,com.bellfamily.bastischool.ui.vocabulary.VocabularyRouteTest,com.bellfamily.bastischool.ui.vocabulary.VocabularyTextChoiceTest,com.bellfamily.bastischool.ui.common.NativeTextChoiceTest --console=plain
./gradlew testDebugUnitTest assembleDebug lintDebug --console=plain
./gradlew connectedDebugAndroidTest --console=plain
git diff --check
```

- Focused instrumentation: **12/12 passed**, zero failures/skips (8 Vocabulary,
  4 shared NativeTextChoice cases).
- Full JVM: **279/279 passed**, zero failures/errors/skips.
- assembleDebug: **passed**. lintDebug: **passed**, **0 errors / 3 existing warnings /
  2 informational findings** (UnusedAttribute ×2, SetJavaScriptEnabled ×1;
  AutoboxingStateCreation ×2 information). No new findings.
- Full emulator instrumentation: **90/90 passed**, zero failures/errors/skips on
  Medium_Phone_API_35 / emulator-5554. No startup flake or rerun was needed.
- Final `git diff --check` and new-test-file whitespace checks: **passed**. A source
  comparison also confirms the FIND answer/Listen block is byte-identical to HEAD.

No physical acceptance claimed. S24/Fire still need visual comfort, TalkBack and
real-device large-font/orientation review of the neutral choices and separate Listen.
No browser tests needed: browser files unchanged. No commit or push. The existing
text-choice API is sufficient; image-choice presentation and TTS ownership remain
separate future work.

## Scene Description targeted visual/content cleanup — 2026-09-25

Started clean main `8e00cea` (bilingual slice committed/pushed). Directly inspected
Park 007 and Mountains 007's committed PNGs and all their runtime metadata.
Park's bridge child is not clearly climbing; model text now describes standing on
the rope bridge. Mountains' hikers do not establish uphill/downhill travel; wording
now describes hiking/walking on the path. Exactly **seven English + seven German
values** changed in those two files; every old/new phrase is in
`app/src/main/assets/SceneDescriptions/GERMAN_REVIEW.md`. The actual climbing-frame
noun remains valid and unchanged. No other learning targets or source fields changed.

Reviewed recurring German adult-support, starter/model/expansion, spatial/comparison,
sequence, classroom, helping/turn-taking and path phrases across nine categories.
No additional clear material correction was identified. This is targeted authored
review, not independent native-speaker acceptance or a new all-image visual audit.
Farm count and narrative/cropped-panel caveats remain documented. Open-ended child
descriptions are not constrained to the model sentences.

Schema stays 1; **content revision 2 → 3** records the changed authored meanings per
CONTENT_DATA_SPEC. Generated Kotlin and source fingerprint are refreshed; generator
API/implementation is unchanged. The original normalized English preservation hash
is unchanged: tests explicitly assert then reverse only documented revision 2/3
exceptions. A separate recursive comparison of all **91** source manifests/metadata
against HEAD found exactly the **14** intended scalar edits and no structural,
identity, ordering or other source-field changes. No PNG, manifest, prompt/reference,
UI, navigation, session/progress, audio, signing/distribution or browser changes.

Validation (JDK/SDK environment on both Gradle commands):

```sh
export JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home'
export ANDROID_HOME='/Users/paulbell/Library/Android/sdk'
python3 scripts/generate_scene_descriptions.py
python3 scripts/test_scene_descriptions.py
./gradlew testDebugUnitTest --tests 'com.bellfamily.bastischool.learning.scenedescription.*' --console=plain
./gradlew testDebugUnitTest assembleDebug lintDebug --console=plain
# Run this pair twice; compare generated bytes before/after each pair:
python3 scripts/generate_scene_descriptions.py
python3 scripts/generate_scene_descriptions.py --check
git diff --check
```

- Python: **22 passed / 0 failures/errors**.
- Focused JVM: **14 passed / 0 failures/errors/skips** (two new bilingual image-grounded regressions).
- Full JVM: **279 passed / 0 failures/errors/skips**, 38 suites.
- `assembleDebug`: **passed**. `lintDebug`: **passed**, **0 errors / 3 existing warnings /
  2 informational findings**: UnusedAttribute ×2, SetJavaScriptEnabled ×1;
  AutoboxingStateCreation ×2 informational. No new findings.
- Two generation/check cycles: **byte-identical**, 9 categories / 81 approved scenes.
  Generated-file SHA-256: `98571c6e456a7a0c875d1d45dcfca42fb179ba9069237027ff615e44b5fc2753`.
- `git diff --check`: **passed**. Only intended content/model revision, generated
  output, tests and documentation changed; no new/untracked files.
- Initial focused Gradle attempt hit sandbox `SocketException: Operation not permitted`
  before tests; approved outside-sandbox rerun passed. No test or production workaround.
- No browser, instrumentation or physical-device tests: no UI/platform behavior changed.

The catalogue is ready for a separately scoped open-ended Tell Me consumer. Suggested
next slice: read-only bilingual scene browsing with category/scene selection and local
image display, preserving authored support as optional adult reference; no grading,
speech input or new session/progress engine. This review does not implement that slice.
No commit/push performed for this work.

## Scene Description German completion — 2026-09-25

Started clean main `296d6ef`. Completed German teaching/support content for all
54 Wave 2/3 production scenes in all nine categories: **1,698 new German scalar/list
values**, plus **one German translation of the existing Farm Wave 1 .01 runtime
review caution** (1,699 total). All 81 approved scenes now expose both locales for
every present runtime text field. Technical learning-focus keys are not translated.
Existing independently authored Wave 1 lists remain unchanged: small/little and
below/under each consolidate into one German term in two words-to-model lists.
No missing examples/objectives were invented; no English fallback was introduced.

Minimal normalization uses the generator's existing `{en, de}` text pairs and
`{en: [...], de: [...]}` prompt lists. No third format/dependency/runtime parser.
Production validation now requires both locales, including purpose/focus/review
caution. Optional pure models still return null for unavailable German outside the
production pack. Scene schema stays 1; content revision advances from 1 to 2.

English source exception: direct inspection of Park 005 showed four yellow buckets
(one by the child plus three in a row). Corrected exactly two English fields from
three to four: sentenceModels[3] and expansionPrompts[1]. German matches four. All
other English runtime content, identities, image/metadata references and ordering
match the `296d6ef` normalized fingerprint. A separate full source-tree comparison
of all 55 edited metadata files also confirms no other English/technical changes.
No manifest, PNG, authoring prompt/reference, activity, session/progress/audio/UI,
signing/distribution or navigation changes.

`SceneDescriptions/GERMAN_REVIEW.md` records counts by category, natural German
choices, the exact English exception and scope. Visually inspected Park 005 plus
Wave 3 Park/Sky/Mountains 007–009 (ten images). Park 007 climbing and Mountains 007
uphill direction remain ambiguous in still images; retained the authored contract
and flagged owner/content review rather than inventing a visual fact. Other cautions
include cropped highest-position cues, narrative weather/turn-taking sequences and
the existing Farm chicken-count deviation. This is authored bilingual completeness
and structural validation, not independent native-speaker review, new all-image
visual acceptance or automatic grading permission.

Validation with JAVA_HOME `/Applications/Android Studio.app/Contents/jbr/Contents/Home`
and ANDROID_HOME `/Users/paulbell/Library/Android/sdk`:

- `python3 scripts/test_scene_descriptions.py`: **22 passed / 0 failures/errors**.
  Includes complete EN/DE traversal, original English/identity/order fingerprint
  (allowing only the two reviewed count corrections), existing malformed/reference
  fixtures, and missing/blank German subcases for title/purpose/targets/support in
  both Wave 2 and Wave 3. Existing authoring-only exclusion checks remain green.
- `python3 scripts/generate_scene_descriptions.py --check`: **81 scenes / 9 categories**,
  exactly nine each; output current.
- Twice consecutively ran `python3 scripts/generate_scene_descriptions.py` then
  `python3 scripts/generate_scene_descriptions.py --check`; compared generated bytes
  before/after each cycle: **identical**, SHA-256
  `99a5476be8292bafc19d49c2910276ddd314a34a806dd37314ae9a788683bb35`.
- `./gradlew testDebugUnitTest --tests 'com.bellfamily.bastischool.learning.scenedescription.*' --console=plain`:
  **12 passed / 0 failures/errors/skips**, BUILD SUCCESSFUL (9s).
- `./gradlew testDebugUnitTest assembleDebug lintDebug --console=plain`:
  **277 JVM passed / 0 failures/errors/skips**, BUILD SUCCESSFUL (43s), debug assembly
  passed. Lint **0 errors / 3 pre-existing warnings / 2 informational findings**:
  UnusedAttribute ×2, SetJavaScriptEnabled ×1; AutoboxingStateCreation ×2 info.
- `git diff --check` and new-file whitespace checks passed. No test failures/retries.
  Browser/instrumentation/device testing was not applicable to this content-only
  change; no physical install or physical acceptance claim.

Docs updated: CONTENT_DATA_SPEC, BACKLOG, this log, SESSION_HANDOFF, SceneDescriptions
README/VALIDATION/WAVE_3_STATUS and new GERMAN_REVIEW. Code/test updates are restricted
to the existing generator, bundled content, scene revision and scene tests. No commit
or push. Next recommended bounded slice: resolve the flagged visual-semantic content
ambiguities with owner review and native-speaker spot-checks before any Tell Me UI.

## Scene Description native content foundation — 2026-09-25

Started from clean main `48ca578` (81-scene asset library), preserving the committed
native support/text-choice work. Added a pure scene-specific repository, without
extending ContentRepository or changing any current activity. Semantic SceneId and
SceneCategoryId preserve source identity; immutable records expose canonical
LocalImageAsset, approved status, wave, authored title/purpose/focus, typed language
and adult-support groups, optional examples/expansions and the existing farm review
caution. Category/scene order follows the manifests. Unknown IDs return null/empty.

Chosen boundary: standard-library Python validation/generation into checked-in
Kotlin, consistent with bundled native packs; no runtime JSON or new dependency.
Only root/category manifest entries become records. Prompts, reference images,
unlisted files and authoring object/audit graphs do not become runtime content.
Generator rejects malformed JSON/duplicate keys, duplicate IDs, invalid schemas,
approval/wave/identity mismatches, missing canonical image/metadata references and
unknown teaching/support fields before writing. JVM validation checks immutable
records, repository references, PNG signatures and the source fingerprint. Generated
output is reproducible; do not hand-edit BundledSceneDescriptions.kt.

Metadata limitations found across all 81 records:
- Wave 1: 27 records with bilingual titles/target language/examples/adult support,
  integer wave and schemaVersion 1; learningFocus rather than purpose.
- Waves 2/3: 54 records with English-only title/purpose/target language/support,
  string wave identifiers and no explicit schemaVersion. Wave 2 manifest entries
  omit wave; the referenced metadata supplies it. These known formats normalize
  into the typed catalogue; unknown schema/wave values are rejected.
- Missing German is null/unavailable, never English fallback. Locale lists are
  not forced into positional translation pairs. No missing wording is invented.
- Farm tasks .01 retains its authored four-versus-three-chickens caution; do not
  use that scene for chicken counting. Authored examples are not grading rules.

Validation (JAVA_HOME `/Applications/Android Studio.app/Contents/jbr/Contents/Home`,
ANDROID_HOME `/Users/paulbell/Library/Android/sdk`):
- `python3 scripts/test_scene_descriptions.py`: **19 passed / 0 failures/errors**.
- `python3 scripts/generate_scene_descriptions.py --check`: **9 categories / 81
  approved scenes**, exactly nine each; generated Kotlin current.
- `./gradlew testDebugUnitTest --tests 'com.bellfamily.bastischool.learning.scenedescription.*' --console=plain`:
  **10 passed / 0 failures/errors/skips**, BUILD SUCCESSFUL (22s).
- `./gradlew testDebugUnitTest assembleDebug lintDebug --console=plain`:
  **275 JVM passed / 0 failures/errors/skips**, debug assembly and lint successful
  (1m 1s). Lint **0 errors / 3 pre-existing warnings / 2 informational findings**:
  UnusedAttribute ×2, SetJavaScriptEnabled ×1; AutoboxingStateCreation ×2 info.
- Initial sandboxed Gradle launch failed before tests with a local-socket
  `Operation not permitted`; the permitted rerun passed. No test/production workaround.
- `git diff --check` and untracked-source whitespace checks passed. Browser and
  instrumentation were not run: no browser/UI/Android behavior changed. No device
  installation or physical acceptance claimed.

Root SceneDescriptions README/VALIDATION/VISUAL_REVIEW now distinguish current
Wave 3 / 81-scene status from preserved historical Wave 1 visual-review evidence.
No PNG, source manifest/metadata, existing activity, audio/session/progress, signing
or distribution changes. No UI, route, ViewModel, asset loader, speech input/TTS,
automatic grading or scoring. No commit/push. Future work: reviewed German for the
54 English-only records and a separately bounded Tell Me consumer after its content
availability policy is agreed. Next suggested slice: bilingual content review for
one nine-scene category, preserving IDs/artwork and the six existing English-only
records' authored meaning. Do not start automatically.

## Shared text-answer choices — first two consumers — 2026-09-25

Started clean at `93b0120`, after both support slices were committed. Current backlog/roadmap still place the lightweight visual system ahead of new learning engines; chose its first text-answer choice slice, not an older handoff's completed support task. NativeTextChoice(label, onClick, modifier, enabled) shares neutral Material3 outlined surface/onSurface styling, 16dp corners, 64dp minimum height, 16dp horizontal/12dp vertical padding and centred semibold bodyLarge wrapping. Material retains disabled/ripple/focus/Button semantics. No fixed text height/line limit or extra interaction state.

Adopted at exactly two answer-rendering sites: Prepositions and Seasons quiz recognition/next/before. Labels, callbacks, attempt identity, enabled expressions, tags, row width/spacing and individual Listen controls are retained. Only the answer's presentation changes. NativeSupportMessage and its opt-in larger text remain unchanged; answer labels do not inherit that preference. No new correct/retry/selected visual states, content or scoring. Seasons Explore/order, Vocabulary, Wilma colours/order/follow, all artwork, completion, audio, progress, restoration, browser and signing/distribution remain unchanged.

Four new NativeTextChoiceTest cases cover English portrait, German portrait and both short landscape orientations at 1.5× font: long-label layout, Button/text semantics, 64dp targets, touch/Enter callbacks, focus, disabled no-op, independently enabled Listen and unchanged choice font while larger support text is enabled. Existing Prepositions/Seasons and shared support tests continue to cover real reducer transitions, wrong/retry/support/scoring and restoration; no existing tests changed or weakened.

Validation uses JAVA_HOME `/Applications/Android Studio.app/Contents/jbr/Contents/Home`, ANDROID_HOME `/Users/paulbell/Library/Android/sdk`, ANDROID_SERIAL `emulator-5554` (Medium_Phone_API_35 only).

- `./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.package=com.bellfamily.bastischool.ui.common,com.bellfamily.bastischool.ui.prepositions,com.bellfamily.bastischool.ui.seasons --console=plain`: **71 passed / 0 failures/errors/skips**, BUILD SUCCESSFUL (7m 23s).
- Reviewed English/German portrait and German landscape component captures: neutral rectangular choices remain distinct from filled Next and separate pill-shaped Listen; long labels wrap at 1.5× without shrinking. These isolated Material3 fixture captures are not full app/device acceptance. Reverse-landscape capture was incomplete despite passing interaction/layout assertions, so the new test now additionally waits for actual display rotation (90/270 degrees), rather than only the landscape configuration. No production workaround or weakened assertion.
- `./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.bellfamily.bastischool.ui.common.NativeTextChoiceTest --console=plain`: **4 passed / 0 failures/errors/skips**, BUILD SUCCESSFUL (36s) after adding the actual-rotation wait. Final reverse-landscape capture collected during the full run is complete and readable. No failed assertions or emulator restart occurred in this task.
- `./gradlew testDebugUnitTest assembleDebug lintDebug connectedDebugAndroidTest --console=plain`: **265 JVM + 86 instrumentation passed / 0 failures/errors/skips**, BUILD SUCCESSFUL (7m 45s). Debug assembly passed. Lint **0 errors / 3 existing warnings / 2 informational findings**: UnusedAttribute ×2 and SetJavaScriptEnabled ×1; AutoboxingStateCreation ×2 informational. Full coverage includes support-text settings, all four activities, completion and Wilma colour/follow regressions.
- `git diff --check` and new-file whitespace checks passed. No browser tests were run because browser sources are unchanged. No physical-device acceptance is claimed. Captures were read only from emulator-5554's test cache; no physical-device install, signing/version/distribution or artwork changes.

Exact consumer source-parity check reconstructs both original screens by reversing the two component calls/imports, confirming labels, callbacks, enabled gates, tags and row/Listen structure are unchanged.

Changed files: new ui/common/NativeTextChoice.kt; ui/prepositions/PrepositionsScreen.kt; ui/seasons/SeasonsScreen.kt; new androidTest/ui/common/NativeTextChoiceTest.kt; BACKLOG.md; BUILD_NOTES.md; SESSION_HANDOFF.md; UX_NAVIGATION_SPEC.md. No new architecture/framework/spec/dependency. Shared image choices, further state treatments, headers and progress presentation remain future bounded visual slices. Next concrete candidate: Vocabulary What Is It? text-only answer adoption, preserving picture choices and hint-revealed labels. Physical S24/Fire choice/action distinction, disabled contrast, TalkBack, portrait/landscapes and large-font scroll/touch review remain outstanding. Suggested commit: `feat: share native text choices in Prepositions and Seasons`. No commit/push or physical-device access.

## Minimal support setting — larger hints/retry guidance — 2026-09-25

Continued on `952db56` with the previous four-consumer support rollout still uncommitted; preserved that work. Selected a concrete existing presentation behavior instead of adding support states: Options now offers “Larger hints and retry guidance” / “Größere Hinweise und Hilfetexte”. Default Off exactly preserves bodyLarge. On multiplies only NativeSupportMessage font size and line height by 1.25, in addition to Android font scaling. The four activities keep authored text, visibility, support accounting and actions. Prompts, correct feedback, errors, Explore/examples, answer-embedded hints, individual Listen, completion and Wilma day colours/order/follow are unchanged.

The existing shell owns one Boolean (`basti_shell/largerSupportText`, absent=false), writes it through the existing SharedPreferences pattern, and provides LocalLargerSupportText to presentation. NativeSupportMessage's public function signature is unchanged. No reducer/session/progress/checkpoint/audio or WebView settings change. NATIVE_ARCHITECTURE_SPEC documents the narrow transitional storage exception and inclusion in the later DataStore migration; no extra persistence framework/dependency was introduced. Switch changes apply on returning from Options without regeneration or narration. This is a visual preference, never recorded as support use.

SupportTextSetting is one labelled, minimum-56dp toggle row with a non-interactive child Switch, naturally wrapping EN/DE text, no redundant contentDescription and no custom motion. NativeSupportMessage keeps its single non-interactive text node and unrestricted height. Four new layout cases exercise English portrait and German portrait/both short landscape orientations at 1.5× system font: opt-in/default/reversion, font and line-height scaling, unchanged prompt/default-provider text, support semantics, scroll reachability, switch focus/Enter activation. A real Prepositions route test verifies missing-key default, Options/recreation/relaunch persistence, visible hint sizing and byte-identical learning checkpoint after the setting change. Existing tests are preserved.

Validation uses JAVA_HOME `/Applications/Android Studio.app/Contents/jbr/Contents/Home`, ANDROID_HOME `/Users/paulbell/Library/Android/sdk`, ANDROID_SERIAL `emulator-5554`. No physical S24 access, signing/distribution/browser/artwork changes, commit or push.

- `./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.bellfamily.bastischool.ui.common.SupportTextSettingTest,com.bellfamily.bastischool.ui.common.SupportTextSettingRouteTest,com.bellfamily.bastischool.ui.common.NativeSupportMessageTest --console=plain`: **7 passed / 0 failures/errors/skips**, BUILD SUCCESSFUL (1m 4s).
- Initial test compilation required the experimental keyboard-test API opt-in. First executed focused run: 3 passed / 4 failed at the final Space-key assertion; Android's Material toggle responds to Enter, as used in existing action-button tests. The new test now explicitly asserts focus and uses Enter. No production workaround or existing test weakening. No emulator startup flake.
- `./gradlew testDebugUnitTest assembleDebug lintDebug connectedDebugAndroidTest --console=plain`: **265 JVM + 82 instrumentation passed / 0 failures/errors/skips**, BUILD SUCCESSFUL (8m 14s). Debug assembly passed. Lint: **0 errors / 3 existing warnings / 2 informational findings** (UnusedAttribute ×2, SetJavaScriptEnabled ×1; AutoboxingStateCreation ×2 informational). Kotlin also reports the existing VIBRATOR_SERVICE deprecation. Full instrumentation includes all four activities, previous support rollout, action buttons, celebration, Wilma colours/follow and the new setting cases.
- `git diff --check` and new Kotlin-file whitespace checks passed. Original Vocabulary/Wilma rollout source parity is preserved. Browser tests were not run because browser source is unchanged. No emulator restart/startup flake or physical-device test occurred. EN/DE wording was reviewed and layout/accessibility behavior exercised by the new tests; subjective device visual/TalkBack acceptance remains outstanding.

Files added/changed by this slice: MainActivity.kt; ui/common/NativeSupportMessage.kt; new ui/common/SupportTextSetting.kt; new androidTest/ui/common/SupportTextSettingTest.kt and SupportTextSettingRouteTest.kt; BACKLOG.md, BUILD_NOTES.md, SESSION_HANDOFF.md, UX_NAVIGATION_SPEC.md and NATIVE_ARCHITECTURE_SPEC.md. Prior uncommitted VocabularyScreen/WilmaScreen adoption and RemainingSupportPresentationTest remain intact.

Remaining physical checks: S24/Fire Options label/switch readability and TalkBack, 1.5×/larger system text with the preference enabled, both landscape orientations, support/action scroll reachability, preference retention after a normal restart/signed upgrade, and Basti's preference/readability judgement. No physical acceptance is claimed. Suggested commit: `feat: add opt-in larger native support text`.

## Support presentation rollout — Vocabulary and Wilma — 2026-09-24

Started clean main `952db56`. Adopted the existing NativeSupportMessage unchanged in six Text sites: Vocabulary wrong-attempt guidance and authored hint (Find/What is it), Wilma wrong-attempt guidance and authored hint (Find/Before–After), and Wilma ordering retry guidance and hint. Copy, EN/DE selection, visibility predicates, callbacks, tags and enabled rules are unchanged. Replacing only the six component names back to Text and removing the import reproduces both original source files exactly.

Intentionally excluded: Vocabulary hint-revealed answer labels, Explore descriptions/examples/sentence text, prompts, correct feedback, technical/storage/audio errors, completion, answer choices and per-option speakers. Wilma coloured day/order choices, placed segments, head/tail, per-day Listen, prompts/success/errors/completion and viewport follow remain unchanged. All seven canonical colour cues and existing colour/follow tests are preserved. No new state/support level/parent workflow, API/enum/variant, audio, progress/schema, learning/session, art, navigation or signing/version/distribution changes.

Twelve new RemainingSupportPresentationTest cases cover Vocabulary Find, Wilma Find and Wilma ordering, each in German 1.5× portrait/both short landscapes and English 1.5× portrait. They use real reducers to check initial absence, Replay not an attempt, Help visibility, wrong/retry timing, persistent support evidence, supported score/Next, ordering retention and reachable Home. Text layout and non-interactive semantics are checked without colour literals. Existing tests are untouched; original Vocabulary Name, Wilma Before–After, colour and auto-follow coverage remains in the suite. Tall Wilma quiz strip setup uses its accessible OnClick action in the constrained viewport, following the previous fixture pattern; existing touch tests are not replaced.

Validation environment:

```sh
export JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home'
export ANDROID_HOME='/Users/paulbell/Library/Android/sdk'
export ANDROID_SERIAL=emulator-5554
```

Medium_Phone_API_35 / Android 15 only. Stable S24 installation untouched.

- `./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.package=com.bellfamily.bastischool.ui.common,com.bellfamily.bastischool.ui.vocabulary,com.bellfamily.bastischool.ui.wilma --console=plain`: final focused run **62 passed / 0 failures/errors/skips**, BUILD SUCCESSFUL (6m 10s). Includes new twelve cases, shared support/action/completion tests, Vocabulary, Wilma day-colour and WilmaFollowTest coverage.
- `./gradlew testDebugUnitTest assembleDebug lintDebug connectedDebugAndroidTest --console=plain`: **265 JVM + 77 instrumentation passed / 0 failures/errors/skips**, BUILD SUCCESSFUL (7m 46s). Includes all existing activity, completion, colour and follow regressions. Debug assembly passed. Lint: **0 errors / 3 existing warnings / 2 informational findings** (UnusedAttribute ×2, SetJavaScriptEnabled ×1; AutoboxingStateCreation ×2 informational). No Compose startup flake or emulator restart was needed. The run completed during the session interruption; XML totals and final successful log were verified on 2026-09-25 rather than rerunning green tests.
- `git diff --check` and new-file whitespace checks passed. Exact source-parity check passed for both screens. Browser tests were not run because browser source is unchanged; signing/version/distribution configuration is unchanged.

Initial focused run: 58 passed / 4 failed (6m 7s). All four failures were in the new Vocabulary fixture: Help intentionally reveals the same word inside the clickable answer card and in the non-interactive hint, so a text-only selector matched two nodes. The test now selects the non-interactive message and separately asserts the answer-card label. No production behavior or existing test assertion changed. This was a test-selector defect, not an emulator startup flake.

Rendering review: inspected English/German portrait and German short-landscape captures for Vocabulary, Wilma quiz and Wilma ordering at 1.5× font. Neutral left-aligned support text remains separate from bold action buttons and coloured day controls. Text wraps without a fixed-height cap; small viewports require normal scrolling to see the whole support/action region, with reachability tested. Captures use the isolated Material3 test theme and omit Wilma artwork, so they verify support layout rather than full device visual acceptance. Captures were copied during the focused run with `adb -s emulator-5554 exec-out run-as com.bellfamily.bastischool cat cache/remaining-support-<surface>-<orientation>-<language>.png`; no physical device was accessed.

Exact changed files:
- `app/src/main/java/com/bellfamily/bastischool/ui/vocabulary/VocabularyScreen.kt`
- `app/src/main/java/com/bellfamily/bastischool/ui/wilma/WilmaScreen.kt`
- `app/src/androidTest/java/com/bellfamily/bastischool/ui/common/RemainingSupportPresentationTest.kt` (new)
- `BACKLOG.md`
- `BUILD_NOTES.md`
- `SESSION_HANDOFF.md`
- `UX_NAVIGATION_SPEC.md`

Audit: one small non-interactive text component still covers authored retry/hint messages in all four native activities; no extension is justified. Answer-embedded cues/labels and all day controls remain custom. This bounded text-presentation rollout is implemented, not the entire future support ladder/settings. Physical S24/Fire review remains: calmness/readability, larger text/both landscapes, scroll/touch separation and TalkBack, plus Basti's day-colour recognition. Earlier accepted learning/artwork/upgrade evidence is not reopened. Next bounded P1 task may define a minimal support-settings contract for one existing concrete behavior; do not implement speculative modes. Suggested commit: `feat: adopt shared support messages in Vocabulary and Wilma`. No commit/push or next feature.


## Shared support presentation — first two consumers — 2026-09-24

Started from clean main `a2a750e` (action-button rollout committed). Added `NativeSupportMessage(text, modifier)` and adopted it only for six child-facing support text sites: Prepositions wrong-attempt retry guidance and authored hint; Seasons quiz retry guidance/hint (shared by recognition/next/before), and ordering retry guidance/hint. Exact text, visibility predicates, existing tags and all button callbacks/enabled rules are unchanged. Correct feedback, prompts, technical error messages, Explore, completion, answer/scene/image layout and How to play remain separate.

Implementation is deliberately one Text node with a neutral Material3 surfaceVariant/onSurfaceVariant rounded background (16dp), 12dp padding, bodyLarge type and allocated-width wrapping; no fixed height/maxLines. A visible container separates support from the prompt without error colours, symbols, motion or extra labels. Natural Text semantics preserve reading order and caller tags, without duplicate content descriptions, focus, live announcements or click actions. NativeActionButton remains separate. Retry guidance and hints are existing content uses, not newly invented learning categories: both need the same presentation, so there is no unnecessary category enum. Neither consumer exposes a genuinely distinct stronger-help state; no parent-help workflow was added.

No reducer, support tracking, progress schema, scoring, checkpoint, audio, navigation, canonical artwork, Wilma colour, signing/version/distribution or browser changes. No existing tests removed or weakened. Vocabulary/Wilma adoption is deferred. Shared commonality is the calm authored-text container; content, visibility, support accounting and actions remain activity-specific. The API is ready for bounded later adoption with no extension presently needed.

Validation environment:

```sh
export JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home'
export ANDROID_HOME='/Users/paulbell/Library/Android/sdk'
export ANDROID_SERIAL=emulator-5554
```

Only Medium_Phone_API_35 (Android 15) is used; stable S24 installation is untouched.

- `./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.bellfamily.bastischool.ui.common.NativeSupportMessageTest,com.bellfamily.bastischool.ui.common.SupportPresentationTest --console=plain`: **14 passed / 0 failures/errors/skips**, BUILD SUCCESSFUL (2m 1s). Two shared component tests plus twelve actual screen/reducer cases: Prepositions, Seasons quiz and Seasons ordering, each in German 1.5× portrait/both short landscapes and English 1.5× portrait. Tests check exact text/timing, no duplicate interactive semantics, natural long-text growth, Replay/hint/attempt/retry accounting, supported scoring/Next, hint retention, ordering placement retention and reachable Home/actions. No pixel-colour assertions.
- `./gradlew testDebugUnitTest assembleDebug lintDebug connectedDebugAndroidTest --console=plain`: **265 JVM + 65 instrumentation passed / 0 failures/errors/skips**, BUILD SUCCESSFUL (6m 51s). Includes all existing Seasons, Prepositions, action-button, celebration, Wilma and Vocabulary tests. Debug assembly passed. Lint: **0 errors / 3 existing warnings / 2 informational** (UnusedAttribute ×2, SetJavaScriptEnabled ×1; AutoboxingStateCreation ×2 informational). No emulator startup flake or retry occurred in this task.
- `git diff --check` and new-file whitespace checks passed. Source parity check reconstructs both original screens exactly by replacing NativeSupportMessage with Text and removing its import: confirms no text, predicate, tag, callback, button or scene change. Browser tests are omitted because browser sources are unchanged. No signing/distribution configuration changed.
- Rendering: reviewed EN/DE portrait and German short-landscape support regions for Prepositions, Seasons quiz and Seasons ordering, captured from the emulator tests via `adb -s emulator-5554 exec-out run-as com.bellfamily.bastischool cat cache/support-<surface>-<orientation>-<language>.png`. Neutral containers separate normal-weight, left-aligned support text from bold action buttons; no error symbols/colours. Long authored Seasons hints naturally require vertical scrolling at 1.5×; text is not shrunk and tests reach Retry/Help/Next/Home. Fixtures use Material3 default theme and omit Seasons artwork; these are text/layout checks, not whole-app/device visual acceptance. Initial capture attempted after focused-test cleanup found the app already removed; captures were successfully collected during the full run, with no extra app install or test rerun.

Changed files:
- `app/src/main/java/com/bellfamily/bastischool/ui/common/NativeSupportMessage.kt` (new)
- `app/src/main/java/com/bellfamily/bastischool/ui/seasons/SeasonsScreen.kt`
- `app/src/main/java/com/bellfamily/bastischool/ui/prepositions/PrepositionsScreen.kt`
- `app/src/androidTest/java/com/bellfamily/bastischool/ui/common/NativeSupportMessageTest.kt` (new)
- `app/src/androidTest/java/com/bellfamily/bastischool/ui/common/SupportPresentationTest.kt` (new)
- `BACKLOG.md`
- `BUILD_NOTES.md`
- `SESSION_HANDOFF.md`
- `UX_NAVIGATION_SPEC.md`

Remaining physical S24/Fire checks: subjective calmness/contrast/readability, full artwork/answer/support hierarchy, both landscapes, larger text, scroll/touch separation and TalkBack reading order. Existing accepted learning/artwork/upgrade checks remain accepted absent regression. No hardware acceptance is claimed. Suggested next bounded P1 task: adopt the same text primitive in existing Vocabulary/Wilma retry/hint surfaces after review, preserving their semantics and coloured choices. Suggested commit: `feat: share support messages in Seasons and Prepositions`. No commit/push or next-task implementation.


## Native action-button rollout — 2026-09-24

Started from clean main `ebe76eb`. Presentation-only adoption of the unchanged NativeActionButton in three screens (25 call sites):

- Prepositions (9): PRIMARY Next; SECONDARY Replay, Help, attempt Retry, save Retry and How to play; NAVIGATION Home and legacy fallback in active/completed views.
- Vocabulary (8): PRIMARY Next; SECONDARY Explore/practice Replay, sentence Listen, Help, attempt Retry and load/save Retry; NAVIGATION Home.
- Wilma (8): PRIMARY quiz Next; SECONDARY Replay, quiz/order Help and Retry, load/save/image Retry; NAVIGATION Home.

All labels, callbacks, enabled expressions, test tags, existing modifiers and screen hierarchy retained. The component adds its existing 56dp minimum height/16dp rounded geometry and allocated-width wrapping label; previously compact supportive actions now fill available width. No new role/API/theme/dependency. Three roles are sufficient across completion, Seasons and these three activities; layout width/spacing remain caller-owned. Answer cards, per-option speakers, modes/chips and Wilma colour-cued choices intentionally remain custom. WilmaStrip/auto-follow and palette are unchanged. No learning/session/progress/audio/navigation logic, signing/version/distribution configuration or canonical artwork changed.

New ActivityActionAdoptionTest parameterizes Prepositions, Vocabulary, Wilma Find and Wilma Order over portrait and both landscape orientations: 12 cases, German 1.5× font, 320×480dp / 700×240dp. Checks button labels/no text overflow, 56dp targets, Material Button semantics, keyboard Replay, callbacks, support/attempt separation, wrong/retry/correct/Next, busy/save-failure gates, Home availability, Vocabulary sentence Listen and Prepositions introduction/legacy link. Existing tests are unchanged. Roles are verified by the source mapping and existing shared-component tests, not new test-only semantics or duplicated colour literals.

Environment for every Gradle command below:

```sh
export JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home'
export ANDROID_HOME='/Users/paulbell/Library/Android/sdk'
export ANDROID_SERIAL=emulator-5554
```

Only Medium_Phone_API_35 (Android 15) was used. No stable S24 installation was accessed.

- Initial `./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.bellfamily.bastischool.ui.common.ActivityActionAdoptionTest --console=plain`: 10 passed / 2 failed. Diagnostic rerun with an explicit correct-answer state assertion: same 10/2. These new tests attempted a center-coordinate click on the unmodified tall Wilma strip in a deliberately 240dp-high viewport. The new fixture now uses the segment's accessible OnClick action for that setup step; correct-answer/Next assertions remain, and existing Wilma touch tests remain unchanged. No production behavior was changed to satisfy this fixture.
- `./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.package=com.bellfamily.bastischool.ui.common,com.bellfamily.bastischool.ui.prepositions,com.bellfamily.bastischool.ui.vocabulary,com.bellfamily.bastischool.ui.wilma --console=plain`: **39 passed / 0 failures/errors/skips**, BUILD SUCCESSFUL (3m 56s). Includes all 12 new cases, shared buttons/completion celebration, existing activity tests, Wilma colours and WilmaFollowTest.
- First full `./gradlew testDebugUnitTest assembleDebug lintDebug connectedDebugAndroidTest --console=plain`: 265 JVM passed; instrumentation 50 passed / 1 failed. Existing NativeActionButtonTest.allRolesExposeButtonSemanticsTargetsAndRespectDisabledState reported “No compose hierarchies found” at startup (it passed in the focused run); no production assertion failed. Restarted only the emulator without loading snapshots, retaining all assertions/tests.
- Final fresh-emulator `./gradlew testDebugUnitTest assembleDebug lintDebug connectedDebugAndroidTest --console=plain`: **265 JVM + 51 instrumentation passed / 0 failures/errors/skips**, BUILD SUCCESSFUL (6m 2s). Debug APK assembly passed; lint completed with **0 errors / 3 warnings / 2 informational findings**: UnusedAttribute ×2, SetJavaScriptEnabled ×1, AutoboxingStateCreation ×2 informational. XML reports independently checked after the interrupted session resumed. The earlier single Compose-startup failure did not reproduce; recorded as transient emulator/test infrastructure evidence, with no production fix or test weakening.
- Final `git diff --check`, new-file whitespace and protected-path checks passed. All 25 adopted sites retain original tags; excluded drawing/choice helpers and Wilma auto-follow compare unchanged. No additional suite was rerun after resuming because the in-flight final run had already completed successfully.

Rendering review: saved test captures using `adb -s emulator-5554 exec-out run-as com.bellfamily.bastischool cat cache/actions-<surface>-<orientation>.png` to `/private/tmp/basti-actions-*.png`. Reviewed all four surfaces in portrait/short landscape with German 1.5× text and the existing primary/secondary theme colours. Filled green Next is distinct from tonal support and outlined Home; no migrated label clipping or overlap. Captures are scrolled action-region views, not whole-screen hardware acceptance. The isolated Wilma fixture omits artwork; existing Wilma image tests remain in the regression. Existing narrow-column Wilma day/Listen words can still wrap within words at 320dp/1.5×; those excluded controls were not redesigned. Subjective readability remains a physical check.

Exact changed files:
- `app/src/main/java/com/bellfamily/bastischool/ui/prepositions/PrepositionsScreen.kt`
- `app/src/main/java/com/bellfamily/bastischool/ui/vocabulary/VocabularyScreen.kt`
- `app/src/main/java/com/bellfamily/bastischool/ui/wilma/WilmaScreen.kt`
- `app/src/androidTest/java/com/bellfamily/bastischool/ui/common/ActivityActionAdoptionTest.kt` (new)
- `BACKLOG.md`
- `BUILD_NOTES.md`
- `SESSION_HANDOFF.md`
- `UX_NAVIGATION_SPEC.md`

Remaining: S24/Fire physical visual/touch/TalkBack/focus review in both landscapes and larger text; re-test Wilma's already-implemented colour cues with Basti. Prior owner-accepted Seasons/Wilma/celebration-art/upgrade behavior remains closed absent regression. No browser tests needed because browser sources are unchanged. No signing/version guards rerun for this presentation-only change; their configuration is untouched. Suggested next bounded P1 slice: choice/image-card contract using two concrete consumers, without altering semantic answers or Wilma cues. No next feature started. Suggested commit: `feat: adopt shared action buttons across native activities`. No commit/push.


This file records build/test evidence and should not be treated as a product or architecture specification.

## Wilma selectable weekday colour cues — 2026-09-24

Clean baseline was `d0a8c94` (Seasons action buttons already committed), preserving the newer main rather than reverting to the prompt's `702f00f`. Real physical child-use observation supplied by the owner: generic day-choice controls were confusing. This bounded UI fix reinforces Wilma's fixed day-colour mapping in selectable strip labels (Explore/Find Day/Before–After) and ordering choices. Placed/read-only labels, head/tail, speakers, geometry, tags, callbacks, enabled conditions, prompts, state/generation/order/restore/auto-follow, progress/audio/navigation/celebration stay unchanged.

Canonical semantic mapping remains CoreContent weekday colourCue: Monday green, Tuesday red, Wednesday yellow, Thursday blue, Friday purple, Saturday orange, Sunday pink. No prior RGB constants existed. New UI-only WilmaDayColours samples the committed segment art into seven swatches keyed by those references; see ART_DIRECTION for exact values. No PNG changed; no runtime image-derived colour computation or broad colour framework. White text on purple; black on the other six. Active contrast ratios (Monday–Sunday): 10.67, 5.35, 15.21, 9.00, 5.05, 7.69, 6.93. Disabled backgrounds retain 25% day colour over theme surface, with contrasting neutral text; both active/disabled variants pass 4.5:1 on light/dark test surfaces. Existing selection border and Material/selectable press/focus handling remain; no correctness-only colour signal.

Validation environment: `JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home'`, `ANDROID_HOME='/Users/paulbell/Library/Android/sdk'`, `ANDROID_SERIAL=emulator-5554`. Medium_Phone_API_35 Android 15 only; physical S24 installation untouched.

- `./gradlew testDebugUnitTest --tests 'com.bellfamily.bastischool.ui.wilma.*' --tests 'com.bellfamily.bastischool.learning.wilma.*' connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.package=com.bellfamily.bastischool.ui.wilma --console=plain`: **17 JVM + 11 emulator tests passed**, zero failures/errors/skips, BUILD SUCCESSFUL (1m 33s). Includes WilmaFollowTest and original Find/Before–After/ordering/retry/restore coverage. Initial compile-only failure in the new test used lateinit with inline Color; fixed with an initialized local, no assertions removed.
- Intermediate validation exposed timing-sensitive single-pixel checks: first full run had 265 JVM passes and two new UI colour failures; subsequent combined runs had one colour failure, then two colour failures plus one existing celebration test reporting no Compose hierarchy at startup. The production palette was not changed to satisfy tests. Final colour tests clear focus, settle the Compose clock, then wait up to five seconds for the actual rendered resting fill and require the canonical colour over more than half of sampled pixels. Rounded borders/text are not mistaken for the fill; colour tolerance is unchanged. Focus/keyboard callbacks are checked separately. Restarted only the emulator without loading snapshots after the startup issue; no existing test was changed or disabled.
- `./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.package=com.bellfamily.bastischool.ui.common,com.bellfamily.bastischool.ui.wilma --console=plain`: final **20 passed / 0 failures/errors/skips**, BUILD SUCCESSFUL (3m 27s), including the existing celebration startup case, all new colour checks and auto-follow.
- Diagnostic/rendering run on emulator only: installed the debug/test APKs with `adb -s emulator-5554 install -r` and ran `adb -s emulator-5554 shell am instrument -w -e class com.bellfamily.bastischool.ui.common.NativeActionButtonTest,com.bellfamily.bastischool.ui.wilma.WilmaDayColoursScreenTest com.bellfamily.bastischool.test/androidx.test.runner.AndroidJUnitRunner`: **7 passed (34.597s)**. Captured control/portrait/landscape PNGs via emulator `exec-out run-as com.bellfamily.bastischool cat cache/...`. This preceded the final sampling synchronization change; production UI was identical.
- Render review: bright canonical ordering fills, black text on yellow/orange/pink and white on purple, clearly paler disabled Sunday, unchanged neutral Listen controls. Short landscape labels are clear; at narrow 320dp portrait with German 1.5× font, long names still wrap within words (existing geometry retained), so physical reading/usability review remains important. No artwork was used in these isolated choice captures; original Wilma reference was viewed separately to compare the cue hues. No physical acceptance claimed.
- `./gradlew testDebugUnitTest assembleDebug lintDebug connectedDebugAndroidTest --console=plain`: final **265 JVM + 39 emulator tests passed, 0 failures/errors/skips**, BUILD SUCCESSFUL (4m 18s). Includes every existing activity/completion/auto-follow regression and final rendering-synchronization assertions.
- Final lint XML: **0 errors / 3 warnings / 2 informational** (`UnusedAttribute` ×2, `SetJavaScriptEnabled` ×1; `AutoboxingStateCreation` ×2). No suppression/baseline changes.
- `git diff --check`, new-file whitespace and protected-path checks passed; all existing Wilma test tags and auto-follow code compare unchanged. Browser tests not rerun because browser sources are unchanged. Signing/version/distribution checks not rerun for this UI-only change; their configuration is unchanged.
- New JVM test covers exact semantic cue order, seven distinct swatches and text contrast in both states. Three new UI tests compare actual rendered pixels against WilmaDayColours, preserve labels/selection/keyboard callbacks, block disabled input, and exercise ordering wrong/retry/placement in German 1.5× portrait/short landscape. Existing tests unchanged. Rendering captures use isolated ordering controls without artwork; original segment artwork was inspected separately for palette correspondence.

Exact files changed:
- `app/src/main/java/com/bellfamily/bastischool/ui/wilma/WilmaScreen.kt`
- `app/src/main/java/com/bellfamily/bastischool/ui/wilma/WilmaDayColours.kt` (new)
- `app/src/test/java/com/bellfamily/bastischool/ui/wilma/WilmaDayColoursTest.kt` (new)
- `app/src/androidTest/java/com/bellfamily/bastischool/ui/wilma/WilmaDayColoursScreenTest.kt` (new)
- `ART_DIRECTION.md`
- `BACKLOG.md`
- `BUILD_NOTES.md`
- `SESSION_HANDOFF.md`

Physical follow-up: re-test the reported recognition confusion with Basti; judge seven-colour distinction, text/disabled contrast and focus/press visibility on S24 and Fire Max, portrait/landscape/large font/TalkBack. Do not infer educational benefit or physical acceptance from tests. Suggested next bounded task: this child/device usability check and fixes only if a defect is found. Suggested commit: `fix: reinforce Wilma weekday colours in selectable controls`. No commit/push.

## Seasons adoption of shared action buttons — 2026-09-24

Started clean main at `702f00f`. Reused NativeActionButton unchanged in ten SeasonsScreen non-answer call sites:

- SECONDARY: Replay in Explore, quiz and ordering (three); Help and attempt Retry in quiz/ordering (four); common load/save/image retry (one).
- PRIMARY: quiz Next (one).
- NAVIGATION: non-completion Home (one). Completion continues using the already-migrated shared completion screen.

All labels, callbacks, enabled expressions, test tags and existing modifiers retained. Source parity check compared each migrated callback/enabled expression and all test tags against HEAD. Shared geometry supplies at least 56dp height; Help/retry now take the available content width through the existing shared label geometry. The same vertically scrollable structure and order remain. Answer cards, season selection cards, ordering cards, per-choice Listen buttons, mode FilterChips, placed-season cards and Days & Seasons hub were not converted. Excluded helper bodies compare unchanged. No state/audio/progress/navigation/signing/versioning/artwork/common-component changes, no commit/push.

Added four SeasonsActionButtonTest instrumented tests for callback/attempt/support behavior, keyboard Replay, button semantics/56dp targets, load/save/image/busy/language rules, ordering Help/Retry, disabled Next and Home availability, plus German 1.5× text at 320×480dp portrait and 700×240dp in both landscape orientations. TextLayoutResult checks retain all labels without overflow; actions remain scroll-reachable. Existing tests unchanged; no exact-color assertions or new role semantics added solely for tests.

Validation environment: `JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home'`, `ANDROID_HOME='/Users/paulbell/Library/Android/sdk'`, `ANDROID_SERIAL=emulator-5554`. Android 15 Medium_Phone_API_35 emulator only; stable S24 not touched.

- `./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.package=com.bellfamily.bastischool.ui.seasons,com.bellfamily.bastischool.ui.common --console=plain`: **21 passed / 0 failures/errors/skips**, BUILD SUCCESSFUL (4m 8s): 12 Seasons (8 existing + 4 new), 9 ui.common (button/celebration).

- `./gradlew testDebugUnitTest assembleDebug lintDebug connectedDebugAndroidTest --console=plain`: **264 JVM + 36 emulator tests passed, 0 failures/errors/skips**, BUILD SUCCESSFUL (4m 3s). All native activity/completion regressions included.
- Lint: **0 errors / 3 warnings / 2 informational**. `UnusedAttribute` ×2, `SetJavaScriptEnabled` ×1; `AutoboxingStateCreation` ×2. No new suppression or baseline change.
- For rendering retrieval after Gradle removed the test installation: `adb -s emulator-5554 install -r app/build/outputs/apk/debug/app-debug.apk`; `adb -s emulator-5554 install -r app/build/outputs/apk/androidTest/debug/app-debug-androidTest.apk`; `adb -s emulator-5554 shell am instrument -w -e class com.bellfamily.bastischool.ui.seasons.SeasonsActionButtonTest com.bellfamily.bastischool.test/androidx.test.runner.AndroidJUnitRunner`: **4 passed (24.321s)**. Retrieved `cache/seasons-actions-landscape.png` and `cache/seasons-actions-reverse.png` using emulator-only `exec-out run-as com.bellfamily.bastischool cat`.
- Inspected both short-landscape rendering captures at German 1.5× font: Next has the primary filled emphasis, Home is clearly outlined/readable, labels remain uncut and controls separate in the existing scroll layout. Portrait and both landscapes also have automated text-overflow/target/reachability assertions for Replay, Help, Retry, Next and Home. No claim of physical screen-reader or hardware acceptance.
- `git diff --check`, new-file whitespace, callback/enabled/tag parity and protected-path diff checks passed. Shared button/completion source, canonical assets, learning/session/audio/progress/navigation and signing/versioning/distribution remain unchanged. No browser tests rerun because browser sources did not change; no unrelated version-policy rerun required.

Exact files changed:
- `app/src/main/java/com/bellfamily/bastischool/ui/seasons/SeasonsScreen.kt`
- `app/src/androidTest/java/com/bellfamily/bastischool/ui/seasons/SeasonsActionButtonTest.kt` (new)
- `BACKLOG.md`
- `BUILD_NOTES.md`
- `SESSION_HANDOFF.md`
- `UX_NAVIGATION_SPEC.md`

New styling needs physical visual/touch/screen-reader review on S24 and Fire Max. Existing accepted Seasons/Wilma/artwork behavior is not reopened absent a regression; broader P0 acceptance remains separate. Two bounded consumers now use NativeActionButton: shared completion and ordinary Seasons actions. Suggested next slice: suitable non-answer actions in Prepositions only; no card redesign or support-system changes. Suggested commit: `feat: adopt shared action buttons in Seasons`.

## First P1 shared completion action buttons — 2026-09-24

Started clean at `3c52a1c`. Added `NativeActionButton(label, role, onClick, modifier, enabled)` with PRIMARY filled, SECONDARY tonal, NAVIGATION outlined Material3 roles. Uses existing theme colors/type, 16dp corners, 16dp horizontal/10dp vertical padding, 56dp minimum growing height and centered semibold wrapping labels. Text fills allocated width; callers should supply appropriate width constraints. No custom animation/dependency/theme framework.

Adopted only in NativeCompletionScreen: Play again primary, Home navigation, Replay and save retry secondary. Existing pinned structure, tags, labels, callbacks, enabled state, optional balloons and resource ownership remain unchanged. Narrow Replay now shares the 56dp minimum (previously 48dp). Save retry uses the same available-width label geometry. No individual activity, learning/session/progress/audio/navigation/signing/version/artwork changes. No commit/push.

Validation environment: `JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home'`, `ANDROID_HOME='/Users/paulbell/Library/Android/sdk'`, `ANDROID_SERIAL=emulator-5554`. Only Medium_Phone_API_35 Android 15 emulator used; no physical installation/data touched.

- `./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.package=com.bellfamily.bastischool.ui.common --console=plain`: final **9 passed / 0 failed/skipped**, BUILD SUCCESSFUL (54s). Four new button tests plus five existing celebration tests. Earlier new large-font assertions failed twice per run because centered paragraph width exceeded the measured label box; full-width text allocation fixed this, with the overflow assertions retained. Existing tests were not weakened.
- `./gradlew testDebugUnitTest assembleDebug lintDebug connectedDebugAndroidTest --console=plain`: **264 JVM + 32 emulator tests passed**, **0 failures/errors/skips**, BUILD SUCCESSFUL (3m 29s). Includes all Prepositions/Seasons/Wilma/Vocabulary completion regressions. No new pure JVM test is needed for a Compose-only presentation API; the existing full JVM suite remains green.
- Lint: **0 errors / 3 warnings / 2 informational**. Existing `UnusedAttribute` ×2, `SetJavaScriptEnabled` ×1; `AutoboxingStateCreation` ×2. No suppression/baseline changes.
- Gradle removes its test installations/cache after instrumentation. To retrieve review captures, installed only on the emulator with `adb -s emulator-5554 install -r app/build/outputs/apk/debug/app-debug.apk` and `adb -s emulator-5554 install -r app/build/outputs/apk/androidTest/debug/app-debug-androidTest.apk`, then ran `adb -s emulator-5554 shell am instrument -w -e class com.bellfamily.bastischool.ui.common.NativeActionButtonTest com.bellfamily.bastischool.test/androidx.test.runner.AndroidJUnitRunner`: **4 passed (15.597s)**. Retrieved `cache/action-portrait.png` and `cache/action-landscape.png` using emulator-only `exec-out run-as com.bellfamily.bastischool cat`.
- Inspected actual renderings at 320×480dp portrait and 700×240dp short landscape with German 1.5× font. Labels readable and uncut, primary filled green clearly dominant, outlined Home active/readable, tonal Replay available; pinned controls separate from balloons. New tests verify semantic button roles, enabled/disabled touch behavior, independent callbacks, keyboard focus/Enter, 56dp+ height/48dp+ width, no text layout overflow, and Home remaining enabled when Replay/Play again are disabled.
- `git diff --check` and new-file whitespace checks passed. Browser tests not rerun: browser code/assets unchanged, as requested. Distribution configuration unchanged; no signing guard rerun needed for this presentation-only slice.

Exact changed files:
- `app/src/main/java/com/bellfamily/bastischool/ui/common/NativeActionButton.kt` (new)
- `app/src/main/java/com/bellfamily/bastischool/ui/common/NativeCompletionCelebration.kt`
- `app/src/androidTest/java/com/bellfamily/bastischool/ui/common/NativeActionButtonTest.kt` (new)
- `BACKLOG.md`
- `BUILD_NOTES.md`
- `SESSION_HANDOFF.md`
- `UX_NAVIGATION_SPEC.md`

Remaining: physical visual/large-font/orientation/touch/screen-reader review of the new button styling on S24 and Fire Max. No new hardware acceptance claimed; prior accepted Seasons/Wilma/clean-art results remain closed absent regression. The component is ready for later constrained-width adoption, not automatically rolled out elsewhere. Suggested next bounded slice: adopt Replay/Help/Retry in one ordinary activity using the same presentation API, with no support behavior/settings redesign. Suggested commit: `feat: add shared native completion action buttons`.

## P0 acceptance documentation and existing-run results — 2026-09-24

Inspected clean main `3efcb04` / implementation `d3ec6a9`. Updated only BACKLOG.md, BUILD_NOTES.md, SESSION_HANDOFF.md and TESTING_QA_SPEC.md. No code, artwork, signing/version/distribution changes; no commit/push. Current acceptance ledger supersedes historical outstanding-work statements below.

Owner-reported S24 passes after latest stable install: Seasons Explore, What Comes Next, What Comes Before, Winter → Spring and Spring ← Winter boundaries, Build the Year, wrong choices retaining correct placements, partial restore, completed restore, completion actions/celebration, and Wilma ordering auto-follow. Do not infer unreported orientation/font/audio/offline/accessibility/process-death or file-level progress checks. The remaining matrix and Fire Max checklist are in TESTING_QA_SPEC.md. Fire Max has not passed acceptance. P0 is not yet closed.

An automated run requested immediately before this docs-only task was already underway; it completed successfully and was not repeated for documentation edits:

- Environment: `JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home'`, `ANDROID_HOME='/Users/paulbell/Library/Android/sdk'`, `ANDROID_SERIAL=emulator-5554`.
- `./gradlew testDebugUnitTest assembleDebug lintDebug connectedDebugAndroidTest --console=plain`: BUILD SUCCESSFUL in 3m 45s; XML totals **264 JVM / 28 emulator passed, 0 failures/errors/skips**. Some build/unit tasks were up-to-date; instrumentation ran on Medium_Phone_API_35 Android 15 only. Full suite includes Seasons, WilmaFollowTest and CompletionCelebrationTest; no additional focused rerun was needed after the scope changed to docs.
- `npm test -- --reporter=line`: **55 passed (59.4s)**.
- `python3 -m unittest discover -s scripts -p 'test_*.py'`: **5 passed**. Distribution guard results remain the prior six-pass evidence; not rerun in this documentation pass.
- Lint: **0 errors / 3 warnings / 2 informational** (`UnusedAttribute` ×2, `SetJavaScriptEnabled` ×1; `AutoboxingStateCreation` ×2). No fixes or suppressions required.
- `git diff --check`: passed after documentation edits.

Read-only ADB in the preceding verification attempt found serial R3CXA08L3KY but returned no com.bellfamily.bastischool package/version, including personal/work-profile queries. That observation did not verify or disprove the owner's later physical report; installed version was not independently confirmed by this run. No physical install/uninstall/data clear or debug instrumentation was performed. The reported downgrade error is not an application test failure; keep stable physical testing and emulator automation separate.

P1 preparation only: shared completion action-button roles/geometry in the existing component are the smallest first visual-system slice; likely files are new ui/common/NativeActionButton.kt, existing ui/common/NativeCompletionCelebration.kt, new Android UI component tests, and existing CompletionCelebrationTest.kt. All four native activity completion screens benefit without four integrations or state rewrites. Preserve pinned positions/current labels/tags/callbacks; test minimum targets, German wrapping at large font, short landscape, enabled/focus/keyboard semantics, and existing route/celebration regressions. No new animation/framework or support implementation.

## Seasons Next/Before/Build the Year and Wilma auto-follow — 2026-09-23

Started with clean main at `5bf2383`, then continued the interrupted local changes while preserving newer commits `a8877b5` (clean celebration PNGs) and `56e837a` (authoritative consolidated roadmap). The roadmap/artwork/signing/versioning/distribution files are unchanged. No commit/push or destructive Git operation.

### Implemented behavior and reuse decisions

- Existing Explore and recognition Practice remain, including the original activity/revision/journal. Added NEXT and BEFORE as independent deterministic five/ten-question durable rounds. Every four-candidate cycle visits all seasons, explicitly including Winter → Spring and Spring ← Winter. The scene is the anchor, not the answer. Three distractors represent choosing the anchor, reversing direction, or skipping a season; all are canonical seasons, never unrelated random content.
- Build the Year has exactly four placements, a deterministic non-identity scramble and Spring–Summer–Autumn–Winter display order. Its EN/DE introduction explicitly describes a cycle and chooses Spring for this display; completion reiterates Winter → Spring. No holiday/weather claims were introduced. Correctly placed cards remain after mistakes; Help/Replay, retries, repeated-tap locks, semantic task IDs and completion evidence follow the existing patterns.
- Extracted only `OrderedPlacement` (scramble, invariant validation, one placement transition) for the two real consumers. Wilma's seed behavior, IDs, action envelopes and seven-step journal format remain unchanged. Content and bounded storage adapters stay activity-specific, avoiding a generic game engine. Seasons ordering persists exact scramble/steps plus pending final-attempt/completion effects before publication. Retry/recreation deduplicate the same IDs; corrupt files are preserved.
- Progress model/codec now accepts four-step completion without changing schema-1 field layout or existing records. Old builds cannot read new four-step completion records: downgrade over these records is unsupported. Next/Before journals are separate from recognition; phase selection restores by stable enum name. New-mode restoration/language synchronization/retry stays silent. Shared audio still enforces ALL/QUESTIONS/OFF including Replay; no direct Compose TTS or file I/O.
- Native mode controls/cards use the existing screen style. All completed practice/order modes reuse the pinned shared celebration/actions; Explore does not. Placed season images remain visible as cards and use the unchanged canonical PNGs. The ViewModel caches at most four images and decodes them off-thread at half resolution.
- Wilma's ordering strip follows the latest correct placement with a cancellable 400ms horizontal animation after layout. Restored/initial presentation and viewport changes snap to the growing end without a distracting scroll animation. Wrong attempts/recomposition do not move it. Explore/other Wilma strips and learning rules are unchanged.
- Preserved the eight original season narrations in a fixed exact test fixture after the intentional roadmap consolidation removed its inline prose. No content regression assertion was dropped. The existing celebration test caught replacement images exceeding its original 200px decoded-dimension bound; the loader now derives sampling from image bounds instead of always using 2. No cleaned artwork, reveal logic, test limit or completion styling was changed.

### Focused validation and exact file inventory

Gradle environment: `JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home'`, `ANDROID_HOME='/Users/paulbell/Library/Android/sdk'`; all instrumented commands additionally use `ANDROID_SERIAL=emulator-5554`. The physical phone was excluded. Emulator: `Medium_Phone_API_35`, Android 15, headless/audio disabled.

- `./gradlew testDebugUnitTest --tests 'com.bellfamily.bastischool.learning.seasons.*' --tests 'com.bellfamily.bastischool.learning.wilma.*' --tests 'com.bellfamily.bastischool.learning.progress.*' --tests 'com.bellfamily.bastischool.learning.content.SeasonContentTest' connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.bellfamily.bastischool.ui.common.CompletionCelebrationTest --console=plain`: **91 JVM + 5 celebration tests passed**, zero failures/errors/skips, BUILD SUCCESSFUL (47s).
- `./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.package=com.bellfamily.bastischool.ui.seasons --console=plain`: **8 passed**, zero failures/skips, BUILD SUCCESSFUL (1m 36s). Existing three screen/one route tests plus three progression screen/one progression route test. Covers Next EN five, Before DE ten, ordering wrong/help/retry/retained cards, native Options/language/recreation, completed-state restore, celebration and immediately visible completion controls in portrait/both landscapes. Bitmap nullability in the new test was corrected before this passing run; no test removed.
- `./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.bellfamily.bastischool.ui.wilma.WilmaFollowTest --console=plain`: **3 passed**, zero failures/skips, BUILD SUCCESSFUL (55s). Portrait 320dp, landscape/reverse-landscape 640dp × short 220dp strip, German 1.5× text; restored partial strip, successive growth, stable restore position and final segment. Final full run also uses strengthened unclipped-layout bounds assertions.
- `npm test -- --reporter=line`: **55 passed (53.2s)**. Browser runtime/tests unchanged.
- `python3 -m unittest discover -s scripts -p 'test_*.py'`: **5 passed**.
- `python3 scripts/check_distribution_build.py`: **6 passed** (expected release/bundle missing-credential rejection, invalid/overflow version rejection, maximum valid code configuration, release graph guard). No real signing material supplied or altered, no distribution build attempted.

Final full validation (same environment and explicit emulator serial):

- `./gradlew testDebugUnitTest assembleDebug lintDebug connectedDebugAndroidTest --console=plain`: **BUILD SUCCESSFUL in 3m 24s; 264 JVM and 28 emulator tests passed, 0 failures/errors/skips**. Includes existing Prepositions, Seasons, Wilma, Vocabulary, celebration and strengthened Wilma full-segment visibility assertions.
- Final lint XML: **0 errors, 3 warnings, 2 informational findings**. Warnings: `UnusedAttribute` ×2, `SetJavaScriptEnabled` ×1. Information: `AutoboxingStateCreation` ×2. No lint suppression/baseline/rule changes.
- Debug APK SHA-256: `4636781fdeb982541e6e69b754f5a2ea8a2bc75b24b99f665505f92f00d1650f`.
- `git diff --check` and untracked Kotlin whitespace checks passed. Protected-path diff is empty for the roadmap, assets, signing/build/workflow configuration and distribution scripts. No staged changes; main remains at `56e837a`.

31 changed files (21 modified tracked, 10 new), unstaged. Suggested commit: `feat: expand Seasons cycle learning and follow Wilma ordering`.

- `BACKLOG.md`
- `BUILD_NOTES.md`
- `CONTENT_DATA_SPEC.md`
- `NATIVE_ARCHITECTURE_SPEC.md`
- `PROGRESS_TRACKER_SPEC.md`
- `SESSION_HANDOFF.md`
- `TESTING_QA_SPEC.md`
- `app/src/androidTest/java/com/bellfamily/bastischool/ui/seasons/SeasonsProgressionRouteTest.kt`
- `app/src/androidTest/java/com/bellfamily/bastischool/ui/seasons/SeasonsProgressionScreenTest.kt`
- `app/src/androidTest/java/com/bellfamily/bastischool/ui/seasons/SeasonsRouteTest.kt`
- `app/src/androidTest/java/com/bellfamily/bastischool/ui/wilma/WilmaFollowTest.kt`
- `app/src/main/java/com/bellfamily/bastischool/MainActivity.kt`
- `app/src/main/java/com/bellfamily/bastischool/learning/content/SeasonContent.kt`
- `app/src/main/java/com/bellfamily/bastischool/learning/progress/ProgressCodec.kt`
- `app/src/main/java/com/bellfamily/bastischool/learning/progress/ProgressModels.kt`
- `app/src/main/java/com/bellfamily/bastischool/learning/seasons/SeasonsAudio.kt`
- `app/src/main/java/com/bellfamily/bastischool/learning/seasons/SeasonsContent.kt`
- `app/src/main/java/com/bellfamily/bastischool/learning/seasons/SeasonsCycle.kt`
- `app/src/main/java/com/bellfamily/bastischool/learning/seasons/SeasonsOrder.kt`
- `app/src/main/java/com/bellfamily/bastischool/learning/seasons/SeasonsOrderHost.kt`
- `app/src/main/java/com/bellfamily/bastischool/learning/sequencing/OrderedPlacement.kt`
- `app/src/main/java/com/bellfamily/bastischool/learning/wilma/WilmaOrder.kt`
- `app/src/main/java/com/bellfamily/bastischool/ui/common/CelebrationArtViewModel.kt`
- `app/src/main/java/com/bellfamily/bastischool/ui/seasons/SeasonsScreen.kt`
- `app/src/main/java/com/bellfamily/bastischool/ui/seasons/SeasonsViewModel.kt`
- `app/src/main/java/com/bellfamily/bastischool/ui/wilma/WilmaScreen.kt`
- `app/src/test/java/com/bellfamily/bastischool/learning/content/SeasonContentTest.kt`
- `app/src/test/java/com/bellfamily/bastischool/learning/seasons/SeasonsAudioTest.kt`
- `app/src/test/java/com/bellfamily/bastischool/learning/seasons/SeasonsCycleTest.kt`
- `app/src/test/java/com/bellfamily/bastischool/learning/seasons/SeasonsOrderTest.kt`
- `app/src/test/java/com/bellfamily/bastischool/learning/seasons/SeasonsProgressionHostTest.kt`

### Physical evidence supplied by the owner; not repeated here

S24 same-key in-place upgrade is **proven**, `1003901 / 1.1.39.1` → `1004501 / 1.1.45.1`, certificate SHA-256 `bea808b0c0b891d73e61b739fd43f361a952d5297892318821b97ce91b553507`. The cleaned celebration artwork in `a8877b5` is also physically verified on S24. These are no longer outstanding signing-setup/transparency-cleanup tasks. This implementation did not install, uninstall or clear the attached physical phone; Android tests target the emulator explicitly.

Updated 2026-09-24: owner has accepted the new Seasons flows, placement retention, normal partial/completed restore, completion/celebration and Wilma auto-follow. Remaining S24 checks are the unreported broader matrix in TESTING_QA_SPEC, including both landscapes/large font and file-level progress after restart/normal signed upgrade. Separately review subjective motion and image legibility, audible EN/DE voice/pop volume and Sound Off, TalkBack/keyboard/accessibility, background/process lifecycle. Fire Max still needs the full equivalent acceptance sweep and same-key upgrade proof. Emulator results do not establish those checks. Missing-season/clue tasks, support settings/presentation, visual-system/button redesign and unrelated roadmap work were not started.


## Shared native completion celebration — 2026-09-23

Continued the interrupted uncommitted celebration implementation, then resumed on `main` at `b3313a3` after the owner's wave 1–3 animal-library commit. Preserved all newer roadmap/README/art commits and existing Kotlin/test changes. No pull/rebase/reset/clean/restore/discard, commit or push; no signing credentials/configuration, version allocation, applicationId, canonical PNGs or legacy source changed.

### Implementation and review

- Legacy audit: six glyph balloons, brief surprises and WebAudio tones existed in `app.js`/`index.html`; native screens had separate inline completion branches. The legacy code/tests remain intact.
- `NativeCompletionScreen` now shares completion across Prepositions, Seasons Practice, Wilma Find/Before–After/Ordering and Vocabulary practice. Play again/Home/Replay are pinned before the optional scrollable celebration. Explore never shows balloons. Existing mode/fallback actions remain; Wilma's completed seven-day strip/count is retained.
- Exactly five stable slots rotate a curated semantic pool deterministically by completion ID. A six-second, phase-offset gentle float is shared; one tap starts ~100ms anticipation, then a jump and eight local fading confetti pieces within a 720ms bounded reveal. Settled animals remain visible and have no click action. Repeated captured activation cannot repop. Clipped reward bounds keep decoration away from actions/system insets. Android animator-scale zero simplifies motion; background stops the float and settles a pending reveal.
- Uses unchanged `Animals/canonical/{dinosaur,snake,crocodile,whale,fish}.png` from `b3313a3`, with canonical semantic IDs/bilingual Vocabulary names. No glyph/emoji reveal remains. `CelebrationArtViewModel` decodes the five images off-thread with sample size 2, retains a bounded Activity-scoped map through configuration recreation, and supplies Compose through `LocalCelebrationArt`. Missing art degrades to the localized name. No asset I/O occurs in Compose. No additional art is needed for this pool. Later owner update: the corrected artwork in `a8877b5` is physically verified on S24; that transparency issue is closed.
- `CelebrationSound` is a small owner-checked SFX port using existing AudioMode: ALL/QUESTIONS permit a manual pop; OFF blocks it. One lazy quiet 45ms ToneGenerator replaces prior tones, never requests focus or touches TTS. Host navigation/background/settings/Replay/new round/phase/disposal cancel or release it. Compose sends an intent only; optional sound failure cannot block learning.
- Reward state uses ordinary remember, never rememberSaveable/checkpoints/progress. No session, score, mastery, dedupe, storage or audio-speech contracts were rewritten. A real durable-host unit test completes/persists a round before any pop, then pops/resets/restores and proves unchanged checkpoint bytes and six deduplicated learning records. Optional UI reset after Options/recreation is permitted; restored learning stays silent and locked.
- Accessibility: localized balloon action labels; revealed canonical animal descriptions; individual keyboard/semantic activation; no popped action; immediately visible navigation at 320×480 and 700×240 dp with German 1.5× font in Compose tests. Five image targets are decoded/rendered in an additional instrumented test. No heavy animation dependency, network, neural TTS, new activity or reward economy.
- Validation exposed and fixed the removed Wilma completed-strip regression. Old tests now assert completion actions are displayed immediately instead of attempting to scroll their new pinned parent. Keyboard testing explicitly enters keyboard input mode before focus; required experimental test API opt-ins were added. The real-image marker was moved outside cleared semantics. No assertion/test was removed or weakened.

### Final automated validation

All Gradle commands used `JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home'` and `ANDROID_HOME='/Users/paulbell/Library/Android/sdk'`.

- Focused JVM selection: `./gradlew testDebugUnitTest --tests 'com.bellfamily.bastischool.ui.common.*' --tests 'com.bellfamily.bastischool.audio.CelebrationSoundTest'` — **9 passed, 0 failures/errors/skips**. The first combined run subsequently failed instrumented-test compilation on an opt-in, fixed before the passing emulator runs. All nine are also included in the final full JVM result below.
- `./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.bellfamily.bastischool.ui.common.CompletionCelebrationTest --console=plain` — **5 passed, 0 failures/skips**, BUILD SUCCESSFUL (40s).
- `./gradlew testDebugUnitTest assembleDebug lintDebug connectedDebugAndroidTest --console=plain` — **BUILD SUCCESSFUL (2m 52s)**; **247 JVM passed** and **21 emulator tests passed**, all **0 failures/errors/skips**. Includes all existing Prepositions, Seasons, Wilma and Vocabulary suites. Emulator: `Medium_Phone_API_35`, Android 15, headless/audio disabled.
- Final lint XML: **0 errors, 3 warnings, 2 informational findings**. Warnings: UnusedAttribute 2 (existing manifest), SetJavaScriptEnabled 1 (legacy surface). Information: AutoboxingStateCreation 2 (existing shell settings). No suppression/baseline/rule changes. Existing VIBRATOR_SERVICE compiler deprecation remains.
- `npm test -- --reporter=line` — **55 passed (54.3s)**.
- `python3 -m unittest discover -s scripts -p 'test_*.py'` — **5 passed**. Existing `python3 scripts/check_distribution_build.py` — **6 passed** during this task (missing credentials for APK/bundle, invalid/overflow code rejection, maximum valid code, guard in release task graph). No credentials fabricated or signed distribution generated.
- `git diff --check` and untracked Kotlin whitespace checks passed. Scope checks prove no diff in signing/version files, scripts, application assets, roadmap or art direction. No staged changes.
- Debug APK: `app/build/outputs/apk/debug/app-debug.apk`; SHA-256 **d1d80a8071bb4582a6b65090effe58f07fab9e56df49b640376ae236d200a491**. Ordinary local debug signing; not a distribution/physical-upgrade acceptance artifact.

### Exact changed-file inventory

27 files: 19 modified tracked files, 8 new Kotlin/test files, all unstaged on `main` at `b3313a3`. No commit/push. Suggested message: `feat: add shared native completion celebration`.

- `BACKLOG.md`
- `BUILD_NOTES.md`
- `NATIVE_ARCHITECTURE_SPEC.md`
- `SESSION_HANDOFF.md`
- `UX_NAVIGATION_SPEC.md`
- `VOICE_AUDIO_SPEC.md`
- `app/src/androidTest/java/com/bellfamily/bastischool/ui/common/CompletionCelebrationTest.kt`
- `app/src/androidTest/java/com/bellfamily/bastischool/ui/prepositions/PrepositionsRouteTest.kt`
- `app/src/androidTest/java/com/bellfamily/bastischool/ui/prepositions/PrepositionsScreenTest.kt`
- `app/src/androidTest/java/com/bellfamily/bastischool/ui/seasons/SeasonsRouteTest.kt`
- `app/src/androidTest/java/com/bellfamily/bastischool/ui/seasons/SeasonsScreenTest.kt`
- `app/src/androidTest/java/com/bellfamily/bastischool/ui/vocabulary/VocabularyRouteTest.kt`
- `app/src/androidTest/java/com/bellfamily/bastischool/ui/vocabulary/VocabularyScreenTest.kt`
- `app/src/androidTest/java/com/bellfamily/bastischool/ui/wilma/WilmaRouteTest.kt`
- `app/src/androidTest/java/com/bellfamily/bastischool/ui/wilma/WilmaScreenTest.kt`
- `app/src/main/java/com/bellfamily/bastischool/MainActivity.kt`
- `app/src/main/java/com/bellfamily/bastischool/audio/CelebrationSound.kt`
- `app/src/main/java/com/bellfamily/bastischool/audio/android/AndroidPopSound.kt`
- `app/src/main/java/com/bellfamily/bastischool/ui/common/CelebrationArtViewModel.kt`
- `app/src/main/java/com/bellfamily/bastischool/ui/common/CelebrationState.kt`
- `app/src/main/java/com/bellfamily/bastischool/ui/common/NativeCompletionCelebration.kt`
- `app/src/main/java/com/bellfamily/bastischool/ui/prepositions/PrepositionsScreen.kt`
- `app/src/main/java/com/bellfamily/bastischool/ui/seasons/SeasonsScreen.kt`
- `app/src/main/java/com/bellfamily/bastischool/ui/vocabulary/VocabularyScreen.kt`
- `app/src/main/java/com/bellfamily/bastischool/ui/wilma/WilmaScreen.kt`
- `app/src/test/java/com/bellfamily/bastischool/audio/CelebrationSoundTest.kt`
- `app/src/test/java/com/bellfamily/bastischool/ui/common/CelebrationStateTest.kt`

### Physical acceptance checklist from the celebration implementation

Status correction: S24 same-key upgrade and cleaned-art transparency were subsequently verified by the owner; see the newest entry. Fire Max and broader functional/accessibility checks remain open.

On **S24 Ultra and Fire Max**, validate airplane-mode operation; five visible non-obstructing balloons; calm float; single pop; recognizable animal jump/settle; brief local confetti; no repop; immediately usable Play again/Home/Replay; Sound Off silence and optional tone loudness; EN/DE TalkBack/keyboard labels; portrait and both landscapes; larger text, touch targets, insets and image edges; Options/Back/background/return; process recreation without duplicate completion/progress; next activity; same-key higher-version signed install-over-existing-app retaining settings/progress. Emulator has audio disabled and does not prove audible or physical acceptance. Do not uninstall/wipe as an upgrade test.





## Vocabulary completion and stable APK upgrade workflow — 2026-09-23

Resumed in the repository root on `main` at `dbaa8d4`. Preserved all interrupted Vocabulary changes and the newer committed completion-celebration roadmap text. No Vocabulary implementation change was needed; no balloon celebration or other activity was started. No commit, push or pull/rebase was performed. No physical installation was modified or cleared; emulator instrumentation used its normal test-install/cleanup lifecycle.

### Signing audit and implementation

- `app/build.gradle` previously used fixed code 1/name 1.0, ordinary SDK debug signing and no release signing configuration. Local debug builds use the persistent key at `~/.android/debug.keystore`. The GitHub workflow built only debug APKs and provided neither a persistent keystore nor an Android debug-key cache; hosted runners therefore did not establish a stable certificate across runs.
- Earlier physical evidence in this file records `INSTALL_FAILED_UPDATE_INCOMPATIBLE`. The current local debug APK certificate SHA-256 is `7a118e4624854245cb62c73466e2e37fa2da603786e1ed68b92360c1d44c0938`; the tracked historical v1.0.0 APK certificate is `13033774c1654f3e878ebd00dd7c1ff1ac835a8a82324b2413309f965851a8a4`. Both signatures verify, but the certificates differ. No physical device is currently attached, so the currently installed S24/Fire certificate was not re-read. A fixed/equal version code alone does not prove a signature mismatch or require uninstall; it also failed to provide an ordered distribution stream.
- Existing `release` now reads private signing inputs from environment variables or identically named Gradle properties. Debug remains independent. `verifyDistributionSigning` blocks release APK/bundle packaging without all four credentials, an existing keystore and an explicit code greater than 1. Values are not logged. No key/password/alias was invented, generated, embedded or committed, and no secret setup was performed remotely.
- Manual main-branch workflow dispatch with `distribution=true` builds a verified release APK after JVM/debug/lint and browser jobs pass. Required repository secrets: `BASTI_KEYSTORE_BASE64`, `BASTI_STORE_PASSWORD`, `BASTI_KEY_ALIAS`, `BASTI_KEY_PASSWORD`. The decoded file is permission-restricted in RUNNER_TEMP, excluded from artifacts/cache, and removed by trap plus an always-run cleanup step. Private signing is not available to PR jobs. Signed builds use no daemon/configuration cache.
- CI version is `1_000_000 + 100 * run_number + run_attempt`; name is `1.1.<run>.<attempt>`. Attempts 1–99 and Android's 2,100,000,000 code ceiling are validated. New runs exceed prior runs; attempts within a run increase. Do not redistribute an older run's rerun after a newer run, reset the workflow counter, or mix locally allocated higher codes without advancing the stream. Always compare with installed version before upgrade.
- Artifact names distinguish `Basti-debug-only-<run>-<attempt>` from `Basti-stable-signed-v<code>`. Local defaults are code 1/name 1.1-dev, ordinary debug key, unchanged applicationId `com.bellfamily.bastischool`. README documents private local inputs, key backup, exact GitHub setup and allocation constraints. TESTING_QA_SPEC documents a non-destructive baseline→higher-code upgrade procedure and the current non-debuggable progress-inspection limitation.
- One final owner-approved cross-certificate reinstall may be necessary if the original signing key cannot be recovered/retained. It erases local data and is not an upgrade test; no cross-signature export/import exists. Do not uninstall to bypass errors during validation. After transition, same-key/higher-code installs are the intended data-preserving path. Later owner update: the S24 transition/upgrade is proven (see the newest entry); Fire Max remains outstanding.

### Validation after build configuration changes

Toolchain: Android Studio JBR, SDK `/Users/paulbell/Library/Android/sdk` (same environment as the Vocabulary evidence below).

- Focused Vocabulary command from the previous entry: **33/33 passed**.
- `./gradlew testDebugUnitTest assembleDebug lintDebug connectedDebugAndroidTest --console=plain`: **BUILD SUCCESSFUL (2m 27s)**. JVM **238 passed**, emulator **16 passed**, all **0 failures/errors/skipped**. Debug APK assembled successfully. Vocabulary, Prepositions, Seasons and Wilma tests remain intact.
- `npm test -- --reporter=line`: **55 passed (49.5s)**. Legacy/browser sources and assets unchanged.
- `python3 -m unittest discover -s scripts -p 'test_*.py'`: **5 passed** (first version/name, new-run ordering, rerun ordering, invalid counters, Android maximum).
- `python3 scripts/check_distribution_build.py`: **6 passed**. Release APK and bundle without credentials correctly fail (exit 1), invalid/overflow versions correctly fail (exit 1), maximum valid code configures (exit 0), and release dry-run includes the guard (exit 0). The script explicitly blanks signing inputs, never fabricates a key or prints credentials, and now runs in CI.
- Workflow YAML parses (three jobs); every run step passes `bash -n`. No hosted workflow was dispatched, no permanent keystore/secrets were available, and an actual permanently signed release APK was **not** built. Successful private signing and real install-over-data remain setup/acceptance gaps, not claimed passes.
- Final lint XML: **0 errors / 3 warnings / 2 informational findings**: UnusedAttribute 2, SetJavaScriptEnabled 1; information AutoboxingStateCreation 2. The earlier 10-warning report included GradleDependency 6 and OldTargetApi 1 advisories not emitted in this final report. No lint suppression/rule/baseline change. Existing Kotlin VIBRATOR_SERVICE deprecation remains.
- Current debug APK package/code/name verified with aapt: `com.bellfamily.bastischool`, `1`, `1.1-dev`. SHA-256: `09fe028145227a97886dab993d47733ffa0192be0813f26d6aee08e42407dead`. apksigner verifies the local debug signature; this is **not** a stable-distribution APK.
- Signing-file ignore probes pass for keystores, p12/pfx, private keys/PEM, signing/key property files and environment files. No tracked private signing material or actual credential literals were introduced. `git diff --check`, new-file whitespace and final scope/security review passed. Working tree: 13 modified tracked files and 15 new files, all unstaged; main remains at `dbaa8d4`..

Historical owner setup (superseded for the current S24 stream by the proof in the newest entry): create/retain and securely back up the permanent keystore, set the four GitHub repository secrets, dispatch main's distribution build, verify the saved certificate fingerprint, then test without uninstalling per TESTING_QA_SPEC. S24 Ultra/Fire Max signing transition/data-preservation, audible voices, actual process death, physical accessibility and original Vocabulary art remain outstanding. Neural TTS, celebration implementation, cloud, dashboard and unrelated migrations were not started.

Exact combined file inventory (28 files):

- `.github/workflows/build-apk.yml`
- `.gitignore`
- `BACKLOG.md`
- `BUILD_NOTES.md`
- `CONTENT_DATA_SPEC.md`
- `NATIVE_ARCHITECTURE_SPEC.md`
- `README.md`
- `SESSION_HANDOFF.md`
- `TESTING_QA_SPEC.md`
- `UX_NAVIGATION_SPEC.md`
- `app/build.gradle`
- `app/src/androidTest/java/com/bellfamily/bastischool/ui/vocabulary/VocabularyRouteTest.kt`
- `app/src/androidTest/java/com/bellfamily/bastischool/ui/vocabulary/VocabularyScreenTest.kt`
- `app/src/main/java/com/bellfamily/bastischool/MainActivity.kt`
- `app/src/main/java/com/bellfamily/bastischool/ShellNavigation.kt`
- `app/src/main/java/com/bellfamily/bastischool/learning/models/VocabularyDefinition.kt`
- `app/src/main/java/com/bellfamily/bastischool/learning/vocabulary/VocabularyAudio.kt`
- `app/src/main/java/com/bellfamily/bastischool/learning/vocabulary/VocabularyContent.kt`
- `app/src/main/java/com/bellfamily/bastischool/learning/vocabulary/VocabularySelectionStore.kt`
- `app/src/main/java/com/bellfamily/bastischool/ui/vocabulary/VocabularyScreen.kt`
- `app/src/main/java/com/bellfamily/bastischool/ui/vocabulary/VocabularyViewModel.kt`
- `app/src/test/java/com/bellfamily/bastischool/VocabularyNavigationTest.kt`
- `app/src/test/java/com/bellfamily/bastischool/learning/vocabulary/VocabularyAudioTest.kt`
- `app/src/test/java/com/bellfamily/bastischool/learning/vocabulary/VocabularyContentTest.kt`
- `app/src/test/java/com/bellfamily/bastischool/learning/vocabulary/VocabularyHostTest.kt`
- `scripts/check_distribution_build.py`
- `scripts/distribution_version.py`
- `scripts/test_distribution_version.py`


## Native Vocabulary Booster starter slice — 2026-09-22

Base: clean `main` at `0ac4711` (native Wilma committed). Confirmed repository root, read AGENTS/source-of-truth hierarchy and audited existing vocabulary, native activities, shared content/session/audio/progress and DurableSessionHost before editing. No reset, pull/rebase, commit or push. All legacy source/tests/assets and existing native activities are preserved.

Audit and scope:

- Vocabulary Booster previously had no dedicated activity: its Home card fell through to Animal Actions. Legacy content includes bilingual animal records, 53 Verb Explorer lessons and six initial-letter target words (dinosaur, snake, whale, horse, crocodile, fish). Those six familiar nouns form this small native slice, with natural separately authored EN/DE prompts and short animal/action examples. Legacy `croc` becomes canonical `animal.crocodile`; no runtime text/filename identity or translation is used.
- Available production PNGs are Seasons/Wilma, not standalone animal illustrations. No image was generated, fabricated, renamed, compressed or repurposed. The six existing animal glyphs are explicitly typed temporary migration visuals. Missing original language-neutral illustrations: dinosaur, snake, whale, horse, crocodile, fish. Review visual distinguishability, EN/DE wording and educational quality before production acceptance. The roadmap's broader roughly 50–80-word curriculum remains open.
- Explore selects an item, displays its localized name/visual and short example, supports word Replay and sentence Listen, and invites an unscored sentence of the child's own. Browsing does not emit learning events. One animal-category metadata record is sufficient; a category quiz would be filler with this single-category set, so none is implemented.
- Find the Word combines spoken/written word-to-picture recognition. What Is It? reverses the mapping using a visual and four authored word choices. Both use stable semantic answers and deterministic 5/10 rounds. A finite shuffled six-item cycle visits all candidates before repetition; each question has four distinct animal choices and exactly one correct answer. Help reveals Find picture labels; explicit Retry is calm, Replay is not an attempt, answers lock/score once and task-count completion is idempotent. No timer, lives, penalty, mastery-star presentation or speech/reading-mastery claim.
- The existing Learn Home card opens the native route and describes the animal starter set. Back returns Home; Options returns to the same activity. Existing Animal Actions, Letters, Verb Explorer, Prepositions, Seasons and Wilma routes remain intact. Compose uses semantic labels, separate answer/Listen controls, minimum 56dp control heights and scrollable completion; it does not call TTS/filesystem/WebView.
- VocabularyViewModel reuses two unchanged DurableSessionHost instances, one per practice mode, on one worker. Separate version-1 browsing/quiz journals retain selected item, phase, exact task/choice order, score/index, retry/support and completed state. Language/settings do not regenerate active rounds. New rounds use current 5/10 settings. Restored or returned sessions are silent.
- Shared audio receives authored words, sentences, instructions, feedback, Help and Replay. ALL/QUESTIONS/OFF semantics are unchanged; OFF includes manual controls. Navigation/background/language changes revoke ownership; late callbacks only affect the current diagnostic ticket, never session state. Missing matching offline voices remain explicit failures with no cross-language/network fallback.
- The shared durable host commits checkpoint plus pending attempt/completion before publishing an accepted transition, delivers shared progress and acknowledges it. Failed/uncertain writes remain retryable with identical event IDs; loaded journals reload/retry before accepting more actions, and unopened practice journals retry on entry. No generic queue/background service was added. Corrupt/incompatible data is kept with Retry/Home available; storage capacity and broader repair/retention remain existing limitations.

Validation uses `JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home'` and `ANDROID_HOME='/Users/paulbell/Library/Android/sdk'`:

- Focused `./gradlew testDebugUnitTest --tests 'com.bellfamily.bastischool.learning.vocabulary.*' --tests 'com.bellfamily.bastischool.VocabularyNavigationTest' --console=plain`: **33 passed, 0 failures/errors/skipped** (content/selection 6, two-mode host integration 22, audio 4, navigation 1). Includes 21 seeds × 2 modes × 2 round lengths, exact bilingual IDs/visual mapping, invalid data/references, durable unanswered/answered/retry/support/completed restoration, uncertain-write recovery, stale writers, same-key failed-delivery retry, audio policy/language/stale callbacks and silent restore.
- Full JVM: **238 passed, 0 failures/errors/skipped** (205 existing + 33 new). `assembleDebug` and `lintDebug` passed. Final command/evidence: `./gradlew testDebugUnitTest assembleDebug lintDebug connectedDebugAndroidTest --console=plain`: BUILD SUCCESSFUL (3m 4s); its final report was recovered after the usage interruption.
- Full `npm test -- --reporter=line`: **55 passed (51.5s)**. Browser source/tests unchanged.
- Emulator Compose/navigation: **16 passed, 0 failures/errors/skipped** (12 existing + 4 Vocabulary), API 35 / Android 15 arm64 on `Medium_Phone_API_35`, headless/audio disabled. Tests cover all Explore entries/examples, separate Listen/answer actions, Help/Retry, five-question English recognition, ten-question German naming at 320dp/1.5 font scale, reachable completion, actual Home route, mode round-trips, language/Options/system and visible Back, background/return, recreation, portrait/both landscape requests and no-WebView assertion. These checks are not proof of true process death, audible voice quality or physical accessibility.
- Lint: **0 errors / 10 warnings / 2 informational findings**, unchanged: GradleDependency 6, UnusedAttribute 2, OldTargetApi 1, SetJavaScriptEnabled 1; information AutoboxingStateCreation 2. Existing VIBRATOR_SERVICE Kotlin deprecation remains.
- APK SHA-256: `280e3077c283cbe8f1139485dc1834263ac6e6668ac0eda0dca8f8144385b2e7` (before the subsequent signing/version workflow change below). Final `git diff --check` and added-file whitespace check: passed. No existing test was weakened or removed.

Physical validation remains outstanding on **Samsung S24 Ultra and Fire Max**: airplane-mode launch; installed/missing EN/DE offline voices; ALL/QUESTIONS/OFF including word/sentence/option Listen and Replay; image/word clarity and correct semantic matches; portrait/both landscapes; large text, safe insets, touch targets, TalkBack/keyboard/Switch Access; Options/system/visible Back; background/return; actual process recreation for Explore and unanswered/answered/retry/completed rounds; 5/10 completion; progress/pending-effect recovery after restart and normal same-signature APK upgrade. Emulator audio is disabled. Original-art acceptance, bilingual human review, broader vocabulary/categories/contexts and foundation storage recovery remain follow-ups. No physical acceptance, neural TTS, cloud, dashboard or unrelated migration is claimed.

Exact file inventory (20 files):

- `BACKLOG.md`
- `BUILD_NOTES.md`
- `CONTENT_DATA_SPEC.md`
- `NATIVE_ARCHITECTURE_SPEC.md`
- `SESSION_HANDOFF.md`
- `UX_NAVIGATION_SPEC.md`
- `app/src/androidTest/java/com/bellfamily/bastischool/ui/vocabulary/VocabularyRouteTest.kt`
- `app/src/androidTest/java/com/bellfamily/bastischool/ui/vocabulary/VocabularyScreenTest.kt`
- `app/src/main/java/com/bellfamily/bastischool/MainActivity.kt`
- `app/src/main/java/com/bellfamily/bastischool/ShellNavigation.kt`
- `app/src/main/java/com/bellfamily/bastischool/learning/models/VocabularyDefinition.kt`
- `app/src/main/java/com/bellfamily/bastischool/learning/vocabulary/VocabularyAudio.kt`
- `app/src/main/java/com/bellfamily/bastischool/learning/vocabulary/VocabularyContent.kt`
- `app/src/main/java/com/bellfamily/bastischool/learning/vocabulary/VocabularySelectionStore.kt`
- `app/src/main/java/com/bellfamily/bastischool/ui/vocabulary/VocabularyScreen.kt`
- `app/src/main/java/com/bellfamily/bastischool/ui/vocabulary/VocabularyViewModel.kt`
- `app/src/test/java/com/bellfamily/bastischool/VocabularyNavigationTest.kt`
- `app/src/test/java/com/bellfamily/bastischool/learning/vocabulary/VocabularyAudioTest.kt`
- `app/src/test/java/com/bellfamily/bastischool/learning/vocabulary/VocabularyContentTest.kt`
- `app/src/test/java/com/bellfamily/bastischool/learning/vocabulary/VocabularyHostTest.kt`


## Native Wilma’s Week — 2026-09-22

Base: clean `main` at `b607b39` (committed native Seasons). Confirmed repository root and read AGENTS.md/source-of-truth documents, current native hosts/screens, canonical weekday records and all Wilma assets before editing. No reset, pull/rebase, commit or push. Seasons and Prepositions behavior/foundations are preserved; the only Seasons screen-file change is adding Wilma to the shared chooser.

Implementation:

- Days & Seasons now offers Wilma’s Week / Wilmas Woche, Seasons and the existing legacy calendar fallback. Native Wilma Back returns to the chooser; Options returns to its exact origin. Legacy app.js/assets/tests remain unchanged.
- Explore assembles a separate neutral head, seven semantic weekday segments in canonical Monday–Sunday order and neutral tail. Visible labels come from CoreContent; selecting/highlighting a day and Replay use authored short day speech. A whole-character overview and horizontal strip with large targets keep the sequence understandable on narrow displays. Colour accompanies position/name/speech rather than defining identity. No progress is recorded for browsing.
- Find Day and Before/After reuse shared deterministic 5/10 sessions and DurableSessionHost. Task selection varies by seed; Wilma’s answer/segment order remains canonical rather than shuffling her body. Cyclic relationships derive from the repository, including Sunday→Monday and Monday←Sunday. Help, explicit Retry, Replay, score locks and task-count completion reuse the existing native policy. Language changes do not replace tasks.
- Put the Week in Order uses a small pure Wilma-specific state/reducer with an actual persisted seven-ID scramble and seven placement states. Tap-to-place removes only correctly placed candidates. Wrong attempts keep the placed prefix, with calm Retry/Help. Actions carry task/attempt identity, so duplicates cannot place or score twice. Completion is seven placements, independent of the 5/10 quiz setting. No drag precision, timers, lives, punishment or mastery-star presentation.
- Today/Yesterday/Tomorrow is deferred: explicit anchor selection and teaching support need a separate progression step. No weekday answer comes from the device clock.
- Shared audio controller governs authored EN/DE instructions, generic feedback, manual day/option/Help/Replay and completion. OFF is silent including manual controls. Background/navigation/language changes cancel ownership; restoration/retry is silent and stale callbacks cannot mutate state. No direct Android TTS from Compose and no new speech engine.
- Separate versioned Explore, Find, Relations and Order checkpoints live in private no-backup storage. Quiz journals use DurableSessionHost unchanged. Ordering’s bounded checksummed journal saves the next state plus pending placement/completion before publishing it, supports uncertain-write reload/stale-writer rejection and retries shared progress IDs. It can retain both final-placement and completion events. Failed delivery pauses learning actions while navigation/Retry remains usable. Corrupt/incompatible records are preserved. Opening another phase does not erase an unfinished phase.
- Shared progress records recognition, before/after and sequence skills with honest Wilma context IDs, language, attempts/retries and support. The only shared persistence extension permits seven-step CompletionEvent records alongside five/ten; binary schema layout and existing data remain unchanged. Older app versions reject seven-step completions rather than partially rewriting them; downgrade is unsupported. Returning to Learn during unanswered practice records Help without an incorrect attempt. No dashboard, cloud, personal/device profiling or new generic framework.
- All ten committed PNGs (plus README) are byte-identical to HEAD. Head/tail/reference have no weekday ContentId. Original assets are decoded off main with in-memory sampling, without file compression/renaming/replacement. Physical image/memory/touch acceptance remains outstanding.

Validation uses `JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home'` and `ANDROID_HOME='/Users/paulbell/Library/Android/sdk'`:

- Focused `./gradlew testDebugUnitTest --tests 'com.bellfamily.bastischool.learning.wilma.*' --tests 'com.bellfamily.bastischool.WilmaNavigationTest' --console=plain`: **17 passed, 0 failures/errors/skipped**. Canonical content/assets 4, ordering state 4, durable integration 5, audio 3, navigation 1. Includes a 21-seed × 2-phase × 2-round generation matrix, all cycle boundaries, exact bilingual/colour mapping, actual durable file recreation, same-key failed delivery, seven-step completion, support/retry retention, stale journals/callbacks, malformed/incompatible checkpoints and silent restore.
- Final `./gradlew testDebugUnitTest assembleDebug lintDebug connectedDebugAndroidTest --console=plain`: **BUILD SUCCESSFUL (2m 24s)**. JVM: **205 passed, 0 failures/errors/skipped** (188 existing + 17 new). Debug assembly passed.
- Emulator instrumentation: **12 passed, 0 failures/errors/skipped** (7 existing + 5 Wilma) on `Medium_Phone_API_35`, Android 15/API 35 arm64, headless/audio disabled. Wilma tests cover seven semantic day targets/head non-clickability, EN→DE selection retention, speaker/Replay/answer isolation, Help/wrong/Retry, five-question Find completion, German ten-question Before/After and seven-step ordering at 320dp/1.5 font scale, reachable completion controls, real chooser/Options/Back/Seasons routing, Activity recreation, unanswered/answered quiz retention, partial ordering identity/scramble/steps, background/return, portrait/both landscape requests and explicit no-WebView assertion. No existing tests were weakened or removed. This does not establish real process-death, voice quality, physical accessibility or Fire acceptance.
- Lint: **0 errors / 10 warnings / 2 informational findings**, unchanged. Warnings: GradleDependency 6, UnusedAttribute 2, OldTargetApi 1, SetJavaScriptEnabled 1; information: AutoboxingStateCreation 2. Existing VIBRATOR_SERVICE Kotlin deprecation remains. No unrelated dependency upgrade.
- APK SHA-256: `f14e375e5d1532c31d03e6fd9f92e53e4bad069ad6836efb4a322881c9d365e3`. Manually installed/launched on the emulator after tests and visually inspected portrait Explore: neutral head, separate labelled interactive days and whole-week reference remain recognisable. Review capture was temporary, outside the repository. `git diff --check` and added-file trailing-whitespace checks passed.
- Full `npm test -- --reporter=line`: **55 passed (53.2s)**. Existing browser tests unchanged.
- Initial instrumentation compilation caught a nullable test-fixture bitmap decode; corrected with an explicit non-null check. The first emulator run then caught answered weekday targets still appearing enabled despite the reducer preventing duplicate scoring. The actual UI enablement was corrected; the assertion was retained.

Physical checks remain outstanding on **Samsung S24 Ultra and Fire Max**, and do not block this implementation batch: airplane-mode install/launch; EN/DE installed and missing offline voices; ALL/QUESTIONS/OFF including Replay; repeated Replay/segment taps; separate head and exactly seven correctly coloured/ordered body segments; image clarity and horizontal discoverability; portrait/both landscapes; large fonts, insets, touch targets, TalkBack/keyboard/Switch Access; Options/system/visible Back; background/return; actual process recreation for selected/unanswered/answered/completed quiz and partial/completed ordering; 5/10 completion; progress and pending effects after restart and normal same-signature upgrade. No hardware, audible-quality or Fire-compatibility claim is made. Capacity/corrupt-file recovery and broader retention/migration remain existing foundation limitations; legacy fallback stays available.



Changed-file inventory for Wilma (25 files):

- `BACKLOG.md`
- `BUILD_NOTES.md`
- `CONTENT_DATA_SPEC.md`
- `NATIVE_ARCHITECTURE_SPEC.md`
- `PROGRESS_TRACKER_SPEC.md`
- `SESSION_HANDOFF.md`
- `app/src/androidTest/java/com/bellfamily/bastischool/ui/wilma/WilmaRouteTest.kt`
- `app/src/androidTest/java/com/bellfamily/bastischool/ui/wilma/WilmaScreenTest.kt`
- `app/src/main/java/com/bellfamily/bastischool/MainActivity.kt`
- `app/src/main/java/com/bellfamily/bastischool/ShellNavigation.kt`
- `app/src/main/java/com/bellfamily/bastischool/learning/progress/ProgressCodec.kt`
- `app/src/main/java/com/bellfamily/bastischool/learning/progress/ProgressModels.kt`
- `app/src/main/java/com/bellfamily/bastischool/learning/wilma/WilmaAudio.kt`
- `app/src/main/java/com/bellfamily/bastischool/learning/wilma/WilmaContent.kt`
- `app/src/main/java/com/bellfamily/bastischool/learning/wilma/WilmaOrder.kt`
- `app/src/main/java/com/bellfamily/bastischool/learning/wilma/WilmaOrderHost.kt`
- `app/src/main/java/com/bellfamily/bastischool/learning/wilma/WilmaSelectionStore.kt`
- `app/src/main/java/com/bellfamily/bastischool/ui/seasons/SeasonsScreen.kt`
- `app/src/main/java/com/bellfamily/bastischool/ui/wilma/WilmaScreen.kt`
- `app/src/main/java/com/bellfamily/bastischool/ui/wilma/WilmaViewModel.kt`
- `app/src/test/java/com/bellfamily/bastischool/WilmaNavigationTest.kt`
- `app/src/test/java/com/bellfamily/bastischool/learning/wilma/WilmaAudioTest.kt`
- `app/src/test/java/com/bellfamily/bastischool/learning/wilma/WilmaContentTest.kt`
- `app/src/test/java/com/bellfamily/bastischool/learning/wilma/WilmaHostTest.kt`
- `app/src/test/java/com/bellfamily/bastischool/learning/wilma/WilmaOrderTest.kt`

## Native Seasons migration — 2026-09-22

Base: `main` at `e3bacd6` (committed native Prepositions). Resumed the interrupted Seasons changes after checking repository root, AGENTS.md, status, history and diff. Preserved all work; no reset, pull/rebase, commit or push. Existing browser tests, legacy code and production assets are unchanged.

Legacy audit: `renderTime()` mixes cyclic weekday before/after questions (roughly 55%) with a four-choice season quiz using emoji. It has no dedicated season Explore lessons and does not use the canonical production PNGs/descriptions. Prompts are “Which season is this?” / “Welche Jahreszeit ist das?”; Hint identifies the season, Replay repeats the prompt, option speakers are isolated, correct answers score once, wrong answers allow retry without deductions and rounds use 5/10 questions. Existing browser mode/navigation/audio/completion coverage remains intact.

Implemented:

- Native Days & Seasons chooser leads to Seasons Learn/Practise or the existing legacy calendar activity. System/visible Back from Seasons returns to the chooser, then Home. Options retains its origin. No fake Wilma activity was added.
- Explore selects each canonical `season.*` record and displays its authored EN/DE name/description and original 4:3 illustration. Selection explicitly speaks the canonical description; Replay repeats it. First opening/restoration is silent. Browsing does not create progress events.
- Practice uses shared deterministic finite generation, visiting all four seasons before repeating, with five/ten tasks and stable four-choice ordering. Authored question speech enumerates that exact order. Correct answers lock/score once; wrong answers use explicit Retry without penalty; Help uses the canonical description. Returning to Learn during an unanswered task marks hint support without an attempt. Task-count progress and calm completion follow the existing native pattern, with reachable Play again/Home and no SFX/timer/lives.
- Native ViewModel/audio/session boundaries preserve task identity, choices, score, attempts/support, selected season and phase through supported Options/recreation/navigation. Future settings do not mutate a round. Shared controller applies ALL/QUESTIONS/OFF, manual explanation/Replay/option speech, language-safe offline selection and owned cancellation; stale callbacks cannot change learning state. Missing speech/image/save availability is explicit. Images decode on a worker and cache at most two; Compose uses the original aspect ratio and ContentScale.Fit.
- Extracted only the existing Prepositions write-ahead host into `DurableSessionHost`, injecting activity content/generation/validation. Its Prepositions adapter keeps the existing journal schema/path and behavior. Seasons has a separate atomic browsing checkpoint and quiz journal in private no-backup storage. An accepted transition durably retains its progress effect before publication; failed/uncertain delivery retries with the same identity, and completion deduplicates. Pending quiz delivery resumes when the quiz is loaded or Retry is selected; Explore alone does not start a background job. Corrupt/incompatible files remain preserved with Retry/Home/legacy access. No direct persistence/TTS in Compose, no new dependencies, no general migration framework.
- Canonical names, all eight spoken descriptions and all four asset paths remain authored in the existing content pack, not copied into Compose. Byte comparison against HEAD confirmed every Seasons PNG unchanged (1448×1086). Spring blossom/sparser foliage and Summer dense canopy remain distinct; identity is semantic, not colour/path.

Validation uses `JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home'` and `ANDROID_HOME='/Users/paulbell/Library/Android/sdk'`:

- Focused `./gradlew testDebugUnitTest --tests 'com.bellfamily.bastischool.learning.seasons.*' --tests 'com.bellfamily.bastischool.learning.prepositions.*' --tests 'com.bellfamily.bastischool.learning.content.SeasonContentTest' --console=plain`: **46 passed, 0 failures/errors/skipped**, BUILD SUCCESSFUL (8s). Includes 19 new Seasons tests, 19 existing Prepositions tests and 8 existing canonical-season tests. An initial compile check found an AndroidViewModel application-context access error, corrected before this passing run.
- Full `./gradlew testDebugUnitTest assembleDebug lintDebug connectedDebugAndroidTest --console=plain`: **BUILD SUCCESSFUL (1m 55s)**. JVM: **188 passed, 0 failures/errors/skipped** (167 existing + 21 new). Debug APK assembled successfully.
- Instrumentation: **7 passed, 0 failures/errors/skipped** (3 existing + 4 Seasons) on `Medium_Phone_API_35`, Android 15/API 35 arm64 emulator, headless/audio disabled. Covers all canonical Explore names/descriptions/real PNG aspect ratios, separate Listen/answer actions, Hint/wrong/Retry, five-question completion, German ten-question completion at 320dp/1.5 font scale, real native route, Options/Back, EN→DE selection identity, Activity recreation, quiz checkpoint retention, landscape/reverse-landscape/portrait requests, chooser return and no-WebView assertion. Pure tests additionally reconstruct disk repositories, test unanswered/answered/completed checkpoints, same-key failed attempt/completion redelivery, failures before/after journal commit, stale-host rejection, corrupt-file preservation and stale audio callbacks. Activity recreation/JVM reconstruction are not physical process-death proof.
- Full `npm test -- --reporter=line`: **55 passed (59.6s)**. No existing browser tests weakened or removed.
- Lint: **0 errors / 10 warnings / 2 informational findings**, unchanged from baseline. Warnings: GradleDependency 6, UnusedAttribute 2, OldTargetApi 1, SetJavaScriptEnabled 1. Information: AutoboxingStateCreation 2. Existing Kotlin VIBRATOR_SERVICE deprecation remains. No unrelated dependency upgrades.
- `git diff --check` and added-file whitespace checks passed. APK SHA-256: `7f797e6e83aa07ee4d7630650230b9857a7a78be22d3e82c38ad054dae9e8b9b`.

Physical acceptance remains outstanding on **Samsung S24 Ultra and Fire Max**. On each: airplane mode; installed EN/DE and missing offline voices; ALL/QUESTIONS/OFF (including silent Replay); repeated Replay/selection; portrait and both landscapes; larger fonts, safe insets, TalkBack and full-scene clarity/no cropping; Explore/Practice/legacy chooser, Options/visible/system Back; background/return; actual process recreation for selected/unanswered/answered/completed states; five/ten completion; progress and pending-delivery retry after app restart and normal same-signature upgrade. Also review 4:3 image memory/performance on Fire. Emulator tests do not establish audible quality, physical lifecycle/upgrade acceptance or Samsung/Fire compatibility. Storage capacity/corruption recovery UI remains a separate foundation limitation; no record is silently deleted. Legacy fallback stays available. No Wilma, neural TTS, dashboard or unrelated migration.

Changed files for this migration:

- `BACKLOG.md`
- `BUILD_NOTES.md`
- `NATIVE_ARCHITECTURE_SPEC.md`
- `SESSION_HANDOFF.md`
- `app/src/androidTest/java/com/bellfamily/bastischool/ui/seasons/SeasonsRouteTest.kt`
- `app/src/androidTest/java/com/bellfamily/bastischool/ui/seasons/SeasonsScreenTest.kt`
- `app/src/main/java/com/bellfamily/bastischool/MainActivity.kt`
- `app/src/main/java/com/bellfamily/bastischool/ShellNavigation.kt`
- `app/src/main/java/com/bellfamily/bastischool/learning/prepositions/PrepositionsHost.kt`
- `app/src/main/java/com/bellfamily/bastischool/learning/seasons/SeasonsAudio.kt`
- `app/src/main/java/com/bellfamily/bastischool/learning/seasons/SeasonsContent.kt`
- `app/src/main/java/com/bellfamily/bastischool/learning/seasons/SeasonsSelectionStore.kt`
- `app/src/main/java/com/bellfamily/bastischool/learning/session/DurableSessionHost.kt`
- `app/src/main/java/com/bellfamily/bastischool/ui/seasons/SeasonsScreen.kt`
- `app/src/main/java/com/bellfamily/bastischool/ui/seasons/SeasonsViewModel.kt`
- `app/src/test/java/com/bellfamily/bastischool/SeasonsNavigationTest.kt`
- `app/src/test/java/com/bellfamily/bastischool/learning/seasons/SeasonsAudioTest.kt`
- `app/src/test/java/com/bellfamily/bastischool/learning/seasons/SeasonsContentTest.kt`
- `app/src/test/java/com/bellfamily/bastischool/learning/seasons/SeasonsHostTest.kt`

## Native Prepositions migration — 2026-09-22

Source: `main` at `9b247e5` (`feat: add durable native progress event storage`). Began clean; after the usage-limit interruption, reconfirmed root, AGENTS.md, status/diff/history and preserved the four untracked implementation files. No reset, pull/rebase, commit or push. Existing foundation tests, legacy source/assets and browser tests remain unchanged.

Legacy audit (before implementation):

- `renderPosition()` and `positionScenes` in `app.js` select snake, dinosaur, dragon or crocodile with one of six relations. Reference phrases are on the rock / auf dem Stein; under the table / unter dem Tisch; behind the rock / hinter dem Stein; next to the rock / neben dem Stein; in the box / in der Kiste; between the two rocks / zwischen den beiden Steinen.
- Four unique choices include the correct relation. EN/DE questions enumerate displayed choices in the same order. Correct feedback names the actual animal/reference phrase. Hint shows that phrase; option speakers never answer. Replay repeats instruction/question. Wrong answers allow another try without deduction; correct answers lock and increment score once. Rounds support 5/10 questions; completion offers Continue/Home immediately, score/stars and optional balloon tones.
- Home `positions` previously opened the bundled WebView; mixed rounds also include positions. Art is CSS rock/table/box shapes and platform animal emoji, not separate PNGs. Existing `tests/prepositions.spec.js` covers all 24 bilingual combinations and scene geometry; broader speech/navigation/completion browser tests also apply.

Implemented:

- Canonical activity content repository with six `position.*` choices, 24 `scene.prepositions.*` / `task.prepositions.*` records, skill/context IDs, authored bilingual subject/article/phrase and separate display/speech contracts. Native object geometry derives from the semantic relation and reference count. Seeded finite selection creates five/ten distinct scenes with stable four-choice order. The calendar pack is unchanged.
- Compose `PrepositionsScreen`, retained `PrepositionsViewModel` and the existing native shell route. No WebView exists on this route. Large separate answer/listen controls, Replay, Help, explicit Retry, Next, How to play, Home and Play again; portrait/width-adaptive scene/answers and scrolling for short height/large fonts. Insets come from the existing shell Scaffold.
- Shared reducer/checkpoint/progress/audio APIs are used without rewriting those foundations. Wrong answers now use the shared explicit Retry action; hints can be spoken on request. Task-count progress and calm completion replace the prominent legacy star/mastery-style display, per UX_NAVIGATION_SPEC.md; internal score remains exact. No native balloon/SFX subsystem is introduced. Temporary animal glyphs deliberately preserve legacy imagery pending artwork acceptance.
- A bounded version-1 activity journal atomically saves checkpoint plus at most one pending progress event **before** publishing accepted state. Worker-thread delivery uses stable event/session keys; successful delivery is acknowledged in another journal write. Failure retains evidence and blocks further answers until retry; navigation/fallback stays usable. Retry re-reads uncertain commits. Atomic last-loaded-byte comparison prevents an older host overwriting newer state. Journal corruption/incompatibility is preserved, with calm Retry/Home/fallback rather than deletion. The only foundation change exposes the existing Android atomic commit adapter internally for reuse.
- Options, Home, language changes, backgrounding and recreation retain supported state and cancel obsolete speech. Returning/restoring is silent; re-entering after a cold launch resumes the disk checkpoint. New round settings apply only to Play again, which creates a new ID. Shared system TTS remains offline/language-safe; missing voice failures have visual guidance. Tutorial heard state is language/version/reset-epoch specific and only follows current successful playback; Sound Off/interruption do not consume it.
- Legacy `positions`, mixed rounds, checkpoints, all original tests and assets remain available. “Use previous version” starts that separate fallback. No Wilma/Seasons UI, Follow the Instructions, dashboard, neural TTS, new game engine, Room, DI framework or network dependency.

Validation (JDK from `JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home'`, SDK from `ANDROID_HOME='/Users/paulbell/Library/Android/sdk'`):

- Focused `./gradlew testDebugUnitTest --tests 'com.bellfamily.bastischool.learning.prepositions.*' --tests 'com.bellfamily.bastischool.PrepositionsNavigationTest' --console=plain`: **20 passed / 0 failures / 0 errors / 0 skipped**, BUILD SUCCESSFUL (5s). Content 4, host 11, audio 4, navigation 1. Tests include 102 seed/round combinations, exact choice order/text, native reference geometry, incomplete content rejection, correct-once scoring, wrong/retry/support/language metadata, unanswered/answered/completed restoration, actual temporary-file progress/journal recreation, failures before/after journal replacement, stable completion deduplication, corrupt journal preservation and stale-host rejection.
- Final `./gradlew testDebugUnitTest assembleDebug lintDebug connectedDebugAndroidTest --console=plain`: **BUILD SUCCESSFUL (55s)**. JVM XML: **167 passed / 0 failures / 0 errors / 0 skipped**. Debug assembly passed.
- Instrumentation: **3 passed / 0 failures / 0 errors / 0 skipped** on existing `Medium_Phone_API_35`, Android 15/API 35 arm64 emulator, started headlessly with audio disabled. English Replay/speaker/Hint/wrong/Retry/completion isolation; German 10-question round at 320dp/1.5 font scale with reachable completion controls; actual MainActivity route, Options visible/system Back, Activity recreation, both landscape requests/portrait, Home/re-entry, EN→DE task/score retention and explicit no-WebView assertion. Activity recreation/orientation requests and JVM repository reconstruction are not physical process-death acceptance. The emulator's image does not add a Google Play dependency to the app.
- Full `npm test -- --reporter=line`: **55 passed (49.0s)**; legacy tests unchanged. Node emitted module.register deprecation and NO_COLOR/FORCE_COLOR notices.
- Lint: **0 errors / 10 warnings / 2 informational findings**. Warnings: GradleDependency 6, UnusedAttribute 2, OldTargetApi 1, SetJavaScriptEnabled 1. Information: AutoboxingStateCreation 2. The three additional GradleDependency notices concern the aligned test Compose BOM and AndroidX test runner/ext-junit versions; no unrelated dependency upgrade was attempted. Existing VIBRATOR_SERVICE Kotlin deprecation remains.
- `git diff --check` and new-file trailing-whitespace checks passed. APK: `app/build/outputs/apk/debug/app-debug.apk`, SHA-256 `c48575b1b62a322537ce50d0299a1520841cef1508ab914036bd8637af57caab`.

Exact changed-file inventory for this migration (25 files):

- `BACKLOG.md`
- `BUILD_NOTES.md`
- `CONTENT_DATA_SPEC.md`
- `NATIVE_ARCHITECTURE_SPEC.md`
- `PROGRESS_TRACKER_SPEC.md`
- `SESSION_HANDOFF.md`
- `TESTING_QA_SPEC.md`
- `VOICE_AUDIO_SPEC.md`
- `app/build.gradle`
- `app/src/androidTest/java/com/bellfamily/bastischool/ui/prepositions/PrepositionsRouteTest.kt`
- `app/src/androidTest/java/com/bellfamily/bastischool/ui/prepositions/PrepositionsScreenTest.kt`
- `app/src/main/java/com/bellfamily/bastischool/MainActivity.kt`
- `app/src/main/java/com/bellfamily/bastischool/ShellNavigation.kt`
- `app/src/main/java/com/bellfamily/bastischool/learning/models/PrepositionDefinition.kt`
- `app/src/main/java/com/bellfamily/bastischool/learning/prepositions/PositionGeometry.kt`
- `app/src/main/java/com/bellfamily/bastischool/learning/prepositions/PrepositionsAudio.kt`
- `app/src/main/java/com/bellfamily/bastischool/learning/prepositions/PrepositionsContent.kt`
- `app/src/main/java/com/bellfamily/bastischool/learning/prepositions/PrepositionsHost.kt`
- `app/src/main/java/com/bellfamily/bastischool/learning/progress/android/AndroidProgressRepository.kt`
- `app/src/main/java/com/bellfamily/bastischool/ui/prepositions/PrepositionsScreen.kt`
- `app/src/main/java/com/bellfamily/bastischool/ui/prepositions/PrepositionsViewModel.kt`
- `app/src/test/java/com/bellfamily/bastischool/PrepositionsNavigationTest.kt`
- `app/src/test/java/com/bellfamily/bastischool/learning/prepositions/PrepositionsAudioTest.kt`
- `app/src/test/java/com/bellfamily/bastischool/learning/prepositions/PrepositionsContentTest.kt`
- `app/src/test/java/com/bellfamily/bastischool/learning/prepositions/PrepositionsHostTest.kt`

Physical acceptance checklist — run on **Samsung S24 Ultra and Amazon Fire Max** before removing the fallback:

1. Record device/OS, APK/signature, system TTS engine and installed EN/DE offline voices. Test clean QA installation and a normal same-signature `adb install -r` upgrade without clearing data; do not overwrite an incompatible user installation.
2. In airplane mode, open/resume Prepositions, hear EN and DE questions/choice pronunciation, Replay, hints, introduction and feedback. Verify All versus Questions-only; OFF must silence automatic/manual narration and remain visually usable. Remove/disable one offline language in a controlled QA configuration and confirm explicit guidance, no wrong-language/network fallback; restore settings afterward.
3. Review all six relation geometries and four animal glyphs for clear meaning on each device, including occlusion for behind/in, table legs for under and two rocks for between. Check native fallback availability and unchanged legacy behavior.
4. Exercise portrait, both landscape orientations, larger font, gesture/three-button navigation, cutout/insets, German wrapping, TalkBack/focus and separated speaker/answer targets. Check Replay and completion/Home/Play again remain reachable without shrinking targets.
5. Check unanswered, wrong/retry/hint and answered states through repeated Options/Back (visible and system), language changes, Home/re-entry, background/return, rotation and process recreation. Task ID/order, attempts/support, index and score must survive; no old narration, double score or duplicated completion. Change 5/10 preference mid-round and confirm only the next round changes.
6. Complete both 5- and 10-question rounds after independent and supported attempts. Inspect local debug repository records by event/session ID (no dashboard is added), restart the app and repeat after the normal signed upgrade: saved attempts/completion must remain once. Test pending delivery and retry with controlled storage-failure injection, including interruption around journal replacement and progress acknowledgement; confirm no accepted event disappears. Actual power-loss/fsync durability is not proven by JVM fault injection or Activity recreation.

## Minimal durable native Progress Tracker foundation — 2026-09-22

Source: clean `main` at `148e756` (`feat: add native learning sessions with checkpoint restoration`). Confirmed repository root, AGENTS.md, status/history and authoritative documents before editing. Existing content/audio/session foundations, legacy routes, assets and tests were preserved. No commit or push.

Implemented six source files under `learning/progress`: `ProgressModels.kt`, `ProgressCodec.kt`, `FileProgressRepository.kt`, `AtomicProgressStorage.kt`, `SessionProgressRecorder.kt`, and `android/AndroidProgressRepository.kt`. Four new test files: `ProgressFixtures.kt`, `ProgressRepositoryTest.kt`, `ProgressCodecTest.kt`, `SessionProgressRecorderTest.kt`.

Typed attempt/completion evidence preserves semantic IDs, session/activity/content versions, skill/context/difficulty, language on attempts, choice/outcome, retries and support separately. Stable attempt/session completion keys deduplicate across repository recreation and changed completion delivery IDs. Conflicting duplicates fail explicitly. Queries filter skill/session/activity/kind and use stable acceptance sequence with optional newest-first limits.

Version-1 bounded deterministic binary snapshots include checksum and strict validation, capped at 10,000 records / 16 MiB. Exclusive process/file locks, synced temporary data, atomic replacement and directory sync provide the local storage boundary. Android uses application-context no-backup storage and system rename/fsync behind the pure storage interface. Corrupt/incompatible/capacity/I/O/clock/conflict failures are explicit; existing data is not silently reset or pruned. Duplicate retries reconfirm durability even after uncertain replacement. No new dependency, Room, network, profiling or telemetry.

The worker-thread session-effect adapter validates against the frozen plan and returns completion acknowledgements for the current delivery. It does not alter the reducer or audio. This remains unwired: native hosts still need delivery/checkpoint coordination and retention of failed effects. Checkpoints are not a durable attempt outbox. No dashboard, rewards, activity migration, settings rewrite, Wilma/Seasons UI, Follow the Instructions or neural TTS.

Validation used `JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home'` and `ANDROID_HOME='/Users/paulbell/Library/Android/sdk'`:

- `./gradlew testDebugUnitTest --tests 'com.bellfamily.bastischool.learning.progress.*' --console=plain`: **31 passed, 0 failures/errors/skips**, BUILD SUCCESSFUL (6s). Repository 15, codec 8, session adapter 8. Initial compile found an unavailable Android `O_DIRECTORY` constant; adapter now uses supported read-only directory open, and all subsequent checks passed.
- `./gradlew testDebugUnitTest assembleDebug lintDebug --console=plain`: **147 passed, 0 failures/errors/skips**, **BUILD SUCCESSFUL (17s)**; assembleDebug and lintDebug passed.
- `npm test -- --reporter=line`: **55 passed (51.1s)**. Node emitted module.register deprecation and NO_COLOR/FORCE_COLOR notices; no test failure.
- Lint XML: **0 errors, 7 warnings, 2 informational findings**, unchanged categories: OldTargetApi 1, UnusedAttribute 2, GradleDependency 3, SetJavaScriptEnabled 1; AutoboxingStateCreation informational 2.
- `git diff --check` and new-source trailing-whitespace checks passed.
- Debug APK: `app/build/outputs/apk/debug/app-debug.apk`; SHA-256 `77baf8cb2f3cc46b77d0d3bdc4cb8f08e8495314e77dc3a945f7aeabc378db3b`.

Tests use real JVM temporary files with atomic replacement and injected failures before rename, after rename and during directory sync; they cover concurrency, durable restart, duplicate/conflicting delivery, filters, metadata, empty/corrupt/unknown-version/oversized stores, deterministic serialization, restored completion retry and five-/ten-task outcomes. These are not physical Android power-loss or backup/restore tests. Samsung/Fire filesystem/process acceptance remains outstanding. Full-file rewrite/linear query costs and bounded retention require reassessment before sustained live history; capacity currently reports failure without deletion.

## Shared native choice-session framework — 2026-09-22

Source: `main` at `4c254c4` (`feat: add shared native audio foundation`). Started clean, then resumed after the usage-limit interruption with the five existing untracked session source files intact. Reconfirmed repository root, AGENTS.md, history, source-of-truth docs, status and current work before continuing. No reset, pull/rebase, discard, commit or push.

Implementation:

- Added five pure Kotlin files under `learning/session`: `SessionModels.kt`, `SessionReducer.kt`, `TaskGenerator.kt`, `SessionCheckpoint.kt`, `LearningSession.kt`. Typed session/activity/task/attempt/skill/context/completion IDs; immutable complete task plans and state; canonical content IDs for ordered answers; authored EN/DE display/speech; 5/10 round policies; explicit answer/retry/hint/parent-help/Replay/Next/language/completion actions.
- Correct answers lock and score once; wrong answers follow RETRY (explicit retry) or LOCK policy without score deduction. Duplicate/stale attempts, retries, Next and completion acknowledgements are guarded. Support is distinct from attempts and retained across retries; Replay after answering does not rewrite independence. Session settings/task order are frozen, and language changes preserve the exact task/score.
- Finite seeded candidate generation sorts by semantic ID, shuffles cycles/choices deterministically and rejects invalid/empty/duplicate/missing-reference content. No unbounded candidate search or silent replacement. Generator tests cover 100 seed/round combinations as well as stable insertion-order-independent output.
- Version-1 binary checkpoints cap input at 100,000 bytes and save actual task snapshots, not a seed to regenerate. Restoration validates activity/content compatibility, references, field/count bounds, enums/booleans, index/score/progress/phase consistency and trailing/truncated input. Answer/support/retry/completion state survives exactly. No platform serialization, automatic speech or completion re-emission.
- Pure effects expose attempt metadata and logical completion requests for the future shared progress repository. Completion delivery is pending/acknowledged/failed with explicit idempotent retry identity; no persistence, rewards or navigation side effects occur. Exactly-once durable writes still require repository deduplication by attempt/session ID.
- `LearningSession` coordinates the existing `AudioController`, without changing the audio foundation. Start/new instruction, feedback, Hint and Replay use authored speech and existing policy. Hint uses MANUAL and Replay uses REPLAY. Runtime guards reject stale speech callbacks; speech cannot answer/score/complete a task. Background/disposal cancels owned audio; resume/restore/language change are silent. Completion acknowledgement does not stop summary playback.
- No new dependency, platform/UI code, Room, settings migration, activity migration or change to MainActivity, LegacySpeech, ShellNavigation, WebView recovery, existing native content/audio code, assets or existing tests. No Wilma/Seasons UI, Follow the Instructions or neural TTS.

Validation:

- Focused `JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home' ANDROID_HOME='/Users/paulbell/Library/Android/sdk' ./gradlew testDebugUnitTest --tests 'com.bellfamily.bastischool.learning.session.*' --console=plain`: **43 passed / 0 failures / 0 errors / 0 skipped**, BUILD SUCCESSFUL (4s). Breakdown: SessionReducerTest 14, SessionCheckpointTest 12, TaskGeneratorTest 6, LearningSessionTest 11. Shared fixture source is `SessionFixtures.kt`.
- Tests cover exact EN/DE unanswered/answered restoration, hints/retries/support, score/index, pending/acknowledged/failed completion restoration, no regeneration, malformed/truncated/random/oversized checkpoint input, incompatible schema/activity/content, invalid references/counters/score/booleans, immutable collections, five-/ten-task completion, duplicate scoring/events, missing hints, canonical identity, future settings isolation, audio policies and silent restore during initialization.
- Full `JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home' ANDROID_HOME='/Users/paulbell/Library/Android/sdk' ./gradlew testDebugUnitTest assembleDebug lintDebug --console=plain`: final **BUILD SUCCESSFUL** (11s); XML confirms **116 passed / 0 failures / 0 errors / 0 skipped** (43 new + 73 existing). `assembleDebug` and `lintDebug` passed. Focused and full native checks were repeated after correcting Hint speech metadata; existing tests were not weakened.
- Full `npm test -- --reporter=line`: **55 passed / 0 failed** (50.6s). Node emitted module.register deprecation and colour-environment notices, not test failures. Browser code/assets remained unchanged throughout, including the final native-only Hint metadata correction.
- Lint XML: **0 errors / 7 warnings / 2 informational findings**, unchanged categories: OldTargetApi (1), UnusedAttribute (2), GradleDependency (3), SetJavaScriptEnabled (1), AutoboxingStateCreation information (2).
- Debug APK: `app/build/outputs/apk/debug/app-debug.apk`, SHA-256 `606140525f9e0e073998fbded196cfb589ed2598b5185588bce2612070f4d49e`.
- `git diff --check` passed; all ten new Kotlin files separately checked for trailing whitespace/newline. Imports are limited to the existing pure content/audio contracts and JDK utilities/byte streams. No Android/Compose/WebView/JavaScript dependency in the session package.

Limits/follow-up: this is an unwired choice-session foundation. The first migration must add a lifecycle-aware screen owner, saved-state host storage/restart handling and shared settings/completion UI. Skill registry/scene contracts and persistent attempt/completion/reward storage remain follow-up work. Checkpoints are not an attempt journal; the host must persist emitted events with deduplication before claiming durable progress. Native session recovery remains separate from the legacy WebView checkpoint. No physical device validation was performed; Samsung S24/Fire Max rotation, process recreation, navigation/audio and wider existing P0 checks remain outstanding. These pure tests do not establish Android saved-state integration or hardware compatibility.

## Shared native audio foundation — 2026-09-22

Source: clean `main` at `b6f0661` (`feat: add shared native weekday and season content foundation`). Confirmed repository root, source-of-truth hierarchy and recent history before editing. No existing changes to preserve at start. This checkpoint remains uncommitted; no push.

Implementation (one app module; no new dependency):

- Added pure `audio/SpeechContracts.kt`, `DefaultAudioController.kt` and `SpeechSanitizer.kt`: typed all/questions/off policy, automatic/manual/Replay and speech kinds, content-language reuse, opaque context/request ownership, terminal outcomes, request/owner/session cancellation and native speech safety. `ContentText.speech` and authored localized descriptions convert directly into requests without reading display text.
- Context tokens are revoked on task/phase/language change or owner/session cancellation. A single current request waits for initialization; eligible newer requests replace, never queue. Response/manual priority blocks delayed instructions even after feedback finishes; a new task/phase opens a fresh context. Policy-muted feedback still cancels obsolete narration. Settings changes cancel forbidden playback. Return/restoration does not speak. Generated opaque IDs, detach-before-stop and terminal guards reject stale/duplicate engine callbacks; result observers run after transitions settle and can safely request Replay.
- `audio/SystemSpeechEngine.kt` is the pure coordinator behind a small `SystemTtsPort`. It caches installed offline voices once per initialization, prefers en-GB/de-DE and deterministically chooses another voice only in the same language. Missing language, rejected voice selection, playback failure and engine unavailability are explicit outcomes. A failed stop disables further playback. Close is terminal and releases the port.
- `audio/android/AndroidSystemSpeechEngine.kt` implements the port with Android TextToSpeech, application context only, main-thread callbacks, verified voice selection and QUEUE_FLUSH. Initialization callbacks are posted until assignment is safe; close drops pending callbacks and shuts down TTS. No network/alternate-language fallback or voice downloads. This new engine is not instantiated by existing screens.
- Shared test-source `FakeSpeechEngine.kt` records sanitized text, language/context, kind, trigger and cancellation; tests control readiness, success/failure and deliberately late/duplicate callbacks. `SystemSpeechEngineTest` uses a fake platform port to exercise the actual voice/lifecycle coordinator without Android mocks. Existing tests were preserved unchanged.
- MainActivity, LegacySpeech, WebView routes, browser assets, content foundation, artwork, manifest and dependencies are unchanged. No activity migration, neural TTS, Voice Lab, Wilma/Seasons UI, Follow the Instructions, tutorial persistence or settings rewrite.

Validation (Android Studio JDK, JVM target 17; local Android SDK):

- Focused `JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home' ANDROID_HOME='/Users/paulbell/Library/Android/sdk' ./gradlew testDebugUnitTest --tests 'com.bellfamily.bastischool.audio.*' --console=plain`: final **38 passed / 0 failures / 0 errors / 0 skipped**, BUILD SUCCESSFUL (3s): 23 AudioControllerTest, 12 SystemSpeechEngineTest, 3 SpeechSanitizerTest. Initial compile check exposed a nullable inferred Unit return; corrected before passing tests. A new Kotlin data-class copy-visibility warning was also removed; no suppression/test weakening.
- Focused coverage includes every mode/kind/trigger, repeated Replay/option replacement, delayed instructions after feedback, muted feedback, pending initialization replacement/cancellation, EN/DE authored speech, owner/session/request/controller isolation, return silence, exactly-once completion, reentrant observers, engine failure, installed/offline voice filtering and stable cached selection, absent language in either direction, failed selection/playback/stop, disposal and speech sanitation.
- Full `JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home' ANDROID_HOME='/Users/paulbell/Library/Android/sdk' ./gradlew testDebugUnitTest assembleDebug lintDebug --console=plain`: **BUILD SUCCESSFUL** (13s). Native XML: **73 passed / 0 failures / 0 errors / 0 skipped** (38 new + 35 existing). `assembleDebug` and `lintDebug` passed.
- Full `npm test -- --reporter=line`: **55 passed / 0 failed** (50.0s). Node emitted its module.register deprecation and colour-environment notices; no test failures.
- Lint XML: **0 errors / 7 warnings / 2 informational findings**, unchanged: OldTargetApi (1), UnusedAttribute (2), GradleDependency (3), SetJavaScriptEnabled (1), AutoboxingStateCreation information (2).
- Debug APK: `app/build/outputs/apk/debug/app-debug.apk`, SHA-256 `2a42f27896359df8ec546cac752e11e8e6ff18d21ac78368e8669ae04b5b5185`.
- `git diff --check` passed; new source/test files also checked for whitespace. Pure audio imports only shared content models; Android APIs are confined to the adapter. No existing source or test was removed or weakened.

Limits/follow-up: this is an unwired audio foundation, not native activity acceptance. The first migration must wire ownership cancellation at background/navigation boundaries, close the controller on disposal, open fresh contexts on question/phase/language changes, retain authored Replay text and react to explicit failures. Requests/tokens are ephemeral, never saved-state objects; restore silently. Real Android service callbacks, installed voice behavior, audible EN/DE quality, missing voices, interruption and silence still require Samsung S24/Fire Max airplane-mode/lifecycle validation. JVM fakes and compilation do not establish device compatibility. Existing physical P0 gaps remain open. System TTS is not isolated phoneme teaching. Enhanced engines and SFX migration remain outside this slice.

## First shared native content/data foundation — 2026-09-22

Source: existing session work begun at `ba22b15`, completed on `e6004e2` after the newer roadmap/Seasons commits. No pull, rebase, reset or discard. The newer roadmap, art direction, Wilma artwork and four Seasons PNGs were preserved. Changes are uncommitted for review; no push.

Implementation (one app module, no new dependencies):

- Pure Kotlin `learning/models/ContentModels.kt`: stable semantic `ContentId`, distinct `AssetId`, EN/DE `ContentLanguage`/`LocalizedText`, explicit display/speech `ContentText`, positive schema/revision `ContentVersion`, and immutable colour/weekday/season/image-reference records. Required bilingual fields reject blanks instead of falling back. No Android, Compose, Activity, WebView, JavaScript, preferences or file-loading dependency.
- `learning/content/ContentRepository.kt`: small synchronous interface and validated immutable bundled implementation; ID-sorted enumeration and deterministic nullable lookup, explicit weekday and season order, cyclic previous/next weekdays, defensive collection snapshots. Validation rejects duplicate IDs, incomplete/unknown calendar sets, invalid weekday order, missing/wrong-type colour references and unresolved/duplicate image references. Asset paths must be relative/local; pure validation resolves the manifest, while tests verify actual files.
- `CoreContent.kt` and `SeasonContent.kt`: schema 1/revision 1, 18 records (7 colours, 7 weekdays, 4 seasons) and 4 image references. Weekdays use the exact canonical IDs, separately authored EN/DE labels and prescribed colour cues. Colour/artwork never determines identity. Weekdays contain no Wilma asset references. Seasons provide short bilingual display/spoken names and separately authored long descriptions copied exactly from the master roadmap, preserving spring new growth/blossom versus summer full canopy. Season assets are referenced by stable semantic asset IDs; filenames are replaceable metadata. No real-date/hemisphere inference is introduced.
- No activity is migrated or wired to this repository yet. No native playback engine/sanitizer, Wilma/Seasons UI, Follow the Instructions, Focus & Flex, progress storage or broad game framework was introduced. Existing routes, MainActivity, legacy assets/code and all prior tests are unchanged.
- Hygiene: six tracked `.DS_Store` paths removed from Git and `.DS_Store` added to `.gitignore`. Locally recreated Finder metadata was retained as ignored files; no legitimate app asset was removed. No PNG compression/optimization.

Validation:

- Focused `JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home' ANDROID_HOME='/Users/paulbell/Library/Android/sdk' ./gradlew testDebugUnitTest --tests 'com.bellfamily.bastischool.learning.content.*' --console=plain`: **20 passed / 0 failed** (12 ContentRepositoryTest + 8 SeasonContentTest), BUILD SUCCESSFUL (20s). The earlier weekday-only checkpoint also passed before the Seasons extension.
- New tests cover bilingual blanks, display/speech separation and German characters; invalid IDs/versions/paths; exact weekday IDs/names/colours/order and all seven cyclic neighbours; unknown IDs; missing/wrong-type/duplicate references; insertion-order-independent lookup and immutable input/output snapshots; season IDs/labels, all eight exact roadmap narrations, canonical PNG paths/signatures, asset replacement independent of identity and missing image references.
- Full `JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home' ANDROID_HOME='/Users/paulbell/Library/Android/sdk' ./gradlew testDebugUnitTest assembleDebug lintDebug --console=plain`: **BUILD SUCCESSFUL** (21s). Native unit XML: **35 passed / 0 failures / 0 errors / 0 skipped** (20 new + 15 preserved). `assembleDebug` and `lintDebug` passed.
- Full `npm test -- --reporter=line`: **55 passed / 0 failed** (50.1s). No existing test weakened or removed.
- Lint: **0 errors / 7 warnings / 2 informational findings**, unchanged categories: OldTargetApi (1), UnusedAttribute (2), GradleDependency (3), SetJavaScriptEnabled (1), AutoboxingStateCreation information (2).
- Debug APK: `app/build/outputs/apk/debug/app-debug.apk`, SHA-256 `eaf0d877f6292a1af3e7bb2f503e00f63d6be8149216d1ad4b8f16130b80c431`. All four season PNGs match both HEAD Git blobs and packaged APK bytes. Native content imports are limited to its own models and JDK collections.
- `git diff --check` and staged diff check passed; tracked `.DS_Store` list is empty. New Kotlin files also checked for trailing whitespace.

Remaining work/limits: the repository is a data foundation, not a migrated learning surface. Add skill/vocabulary/grammar, scene/task, phonics and verb lesson contracts only as needed by the first migration; native audio/session/progress remain separate P1 work. Schema validation cannot establish educational or linguistic quality, and a future asset loader must handle file-read failures. No new physical-device acceptance was claimed for this data-only addition; prior Samsung/Fire gaps remain. Canonical narration tests intentionally require the roadmap and authored data to stay in agreement.

## Samsung physical P0 pass and landscape top-bar fix — 2026-09-22

Source: `6e44e10` plus `fix: keep native navigation clear of landscape system bars`. Device: **Samsung Galaxy S24 Ultra SM-S928B, Android 16 / API 36**, 1440×3120 physical resolution, density override 560 dpi (reported physical density 600), three-button system navigation. Tested portrait and both landscape directions, system font scales 1.0 and 1.3. This is a partial Samsung acceptance pass, not complete S24/Fire release validation.

The normal APK could not update the existing installed app: `INSTALL_FAILED_UPDATE_INCOMPATIBLE` (different signing key). The original installation/data were preserved. A temporary checkout built the same source with **only applicationId changed to `com.bellfamily.bastischool.p0qa`**, then installed it alongside the existing app. No package-ID change was made in the repository. The final QA and normal builds have identical MainActivity source and all three packaged web assets. The production-package upgrade path remains unverified. The QA copy remains installed; the original app was not uninstalled or cleared.

Physical finding/fix: the native top bar applied only status-bar insets. In landscape, the German Options label extended to x=3022 while the right system navigation bar began at x=2952, visibly covering part of Options. The top bar now applies the top and horizontal safe-drawing insets, including side navigation/cutouts, without bottom padding. This follows the [Material 3 top-bar inset contract](https://developer.android.com/develop/ui/compose/system/material-insets). After the fix, the full Options touch target is [2422,133]–[2938,301], clear of the right bar [2952,0]–[3120,1440]. Reverse landscape and portrait measurements also passed for both Options and Back. Home/Options were physically retested on the corrected build. No learning/audio/animation logic changed.

Device evidence (ADB UI input, UIAutomator hierarchy/screenshots and live debug-WebView state comparisons; no mocked audio engine):

- Home → Options → system Back returned Home. Quiz → Options → system/visible Back preserved the unanswered question, then the answered question, choices, answer lock and score. English → German translated the same “climb/klettern” question with score 1 and correct answer monkey retained; German Options round-trip also preserved it.
- Quiz-linked lesson → Options → Back returned the lesson; another Back returned the exact answered quiz. Library → Options → Back and standalone lesson → library → native Home passed. Back at native Home returned to the Samsung launcher.
- Rotation and a system font-scale change preserved the answered quiz. Backgrounded the app, then `am kill com.bellfamily.bastischool.p0qa`; confirmed no remaining app PID before reopening the existing task. PID changed **27592 → 31395**. It restored native Options with the same hidden quiz; Back returned the exact question DOM/state/score. No active speech or pending narration remained after restoration. This is actual saved-task process recovery, not force-stop/relaunch.
- Completed the existing five-question round (5/5), then used Continue with the native ten-question preference and completed 10/10; ten reward stars appeared. Landscape completion kept Replay/Continue/Home above the reward area. Screenshots of the English quiz and German Options at font scale 1.3 were reviewed; long quiz content remains scrollable. The WebView keeps its existing textZoom=100 policy, so native system-font enlargement is not a claim of equivalent web-text enlargement.
- The user confirmed clear **English narration**, clear **German Replay in airplane mode with Wi-Fi off**, and clear **English “jump” lesson playback in airplane mode with Wi-Fi off**. Device logs show the app selected/bound `com.google.android.tts` (Samsung's private engine was unavailable to the app). Exact installed voice IDs were not extracted; no Samsung-engine compatibility claim is made.
- The user confirmed complete silence during **Sound Off** Replay, option speaker, answers, completion and balloon interaction. Live state showed no active speech, no created balloon AudioContext and zero active tones. Narration timers settled without playback. This is an audible spot-check, not exhaustive missing-voice/interruption coverage.
- Original device settings restored and read back: airplane mode 0, Wi-Fi 1, mobile data 1, font scale 1.0, accelerometer rotation 0, user rotation 0. No global speech-engine/voice settings changed. An intermittent UIAutomator dump termination/missing-node result was retried against the live UI; it was not counted as an app failure or a pass.

Automated validation of the fix:

- `npm test -- --reporter=line`: **55 passed / 0 failed** (50.2s); existing tests unchanged.
- `JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home' ANDROID_HOME='/Users/paulbell/Library/Android/sdk' ./gradlew testDebugUnitTest assembleDebug lintDebug --console=plain`: **BUILD SUCCESSFUL** (11s), unit XML **15 passed / 0 failures / 0 errors / 0 skipped**; assembleDebug/lintDebug passed.
- Lint: **0 errors / 7 warnings / 2 informational findings** (unchanged). Existing VIBRATOR_SERVICE compiler deprecation remains.
- Separate QA build: assembleDebug passed (4s); upgrade of the QA copy succeeded. Normal debug APK SHA-256: `cbeaff6529e67999b32803eb962728e0666f9956573dac66c93597f4dc076266`. Physically tested fixed QA APK SHA-256: `7c2181dd902e1da6c1b8466fd1742799d50a4dfd5db714e705125c104c637777`.
- `git diff --check`: passed. The regression for this small platform-layout fix is the measured physical inset matrix above; no test that merely mirrors the inset expression was added.

Remaining physical P0: Amazon Fire Max (not connected/tested); Samsung gesture navigation, TalkBack/Switch Access and full touch/large-font/content matrix; missing-voice behavior, Questions Only and exhaustive speech-safety/interruption/reset cases; all activity/number/calendar boundaries and all recreation origins/languages. Audio spot-checks and one real process-recovery case do not close these wider matrices. No neural TTS, animation/video assets or broad native migration was started. No push performed.

## P0 native navigation/session recovery — 2026-09-21

Source: clean `main` at `a7dd258` plus local checkpoint `fix: preserve sessions across navigation and recreation`. No push requested or performed.

Audit: native Options destroyed the current WebView and always returned Home; the shell had no saved route/session. Language changes regenerated a random question under the existing score/answer state. Existing lesson-aware web Back, speech cancellation, tutorial reset and WebView disposal were retained.

Changes: one hidden/paused WebView survives Options; Home disposes it. Native route/Options origin and the latest synchronous bridge checkpoint are stored in Android saved state. Versioned, bounded recovery reproduces the question/choices, round/index, score, answer/feedback state and lesson origin, without replaying speech or awarding answers. Language changes retain question identity; round changes apply to the next round and number-range changes to subsequent questions. Invalid recovery returns Home with bilingual restart guidance. Back requests are coalesced and obsolete callbacks ignored. See NATIVE_ARCHITECTURE_SPEC.md for compatibility/version policy and limits.

Validation:

- Focused `npm test -- tests/navigation.spec.js tests/audio-reliability.spec.js --reporter=line`: **24 passed / 0 failed** (10.3s).
- Full `npm test -- --reporter=line`: **55 passed / 0 failed** (47.9s).
- New browser coverage exercises every quiz in EN/DE, answered/unanswered questions, hints/retries, five-/ten-question progress, repeated Options/Back, Home/library/lesson origins, fresh-page checkpoint restoration, hidden native-shell restoration, completion, language/range changes, silent resume/Replay, no double score and malformed/incompatible/inconsistent checkpoint rejection. All 44 prior browser tests remain unchanged.
- `JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home' ANDROID_HOME='/Users/paulbell/Library/Android/sdk' ./gradlew testDebugUnitTest assembleDebug lintDebug --console=plain`: **BUILD SUCCESSFUL**. Final run 3s; native compilation/unit execution succeeded in the preceding 10s run, and was UP-TO-DATE in the final asset-only rebuild.
- Native unit XML: **15 passed / 0 failures / 0 errors / 0 skipped** (8 navigation/checkpoint/Back tests plus 7 preserved audio tests). These test production pure Kotlin policies; they do not instantiate Compose, WebView or Android saved-state lifecycle.
- `assembleDebug`: **passed**. `lintDebug`: **passed, 0 errors / 7 warnings / 2 informational findings**. Warning categories unchanged: OldTargetApi (1), UnusedAttribute (2), GradleDependency (3), SetJavaScriptEnabled (1); information: AutoboxingStateCreation (2). Kotlin retains the existing VIBRATOR_SERVICE deprecation warning.
- APK `app/build/outputs/apk/debug/app-debug.apk` SHA-256: `761096405f4e36c8e19dcfa3b1dda5d156ff68a99568f53d0f8a34d81ba4f2f2`. Packaged `app.js`, `index.html` and `legacy-session.js` match source byte-for-byte.
- `git diff --check`: passed.
- Intermediate checks caught and corrected a Kotlin receiver/name collision, restored correct-answer CSS ordering, a test fixture's retained round setting and inconsistent completion checkpoint acceptance. No existing test was weakened.

No physical Samsung S24 or Amazon Fire Max validation was performed. Remaining checks: system/visible Back and rapid Options interactions from Home, unanswered/answered quizzes, quiz-linked lessons, library and completion; rotate/recreate/background and recover an OS-saved task with each origin, in both languages; verify exact score/answer lock, one learning surface, silent resume and actual offline audio. Browser reload and pure JVM tests are not physical lifecycle proof. Force-stop/new-task recovery and durable Progress Tracker records are outside this legacy saved-state implementation. Broader P0 device layout/insets/font/accessibility/audio acceptance remains outstanding. No neural TTS, animation/video assets or broad Compose migration work was started.

## P0 completion/reward layout — 2026-09-21

Source: clean `ff57c8b` plus local checkpoint `fix: keep completion actions visible on small screens`.

Completion now places Replay and Continue/Home before the reward area. Individual star spans wrap without clipping; the plain localized summary remains accessible while decorative trophy/stars are hidden from screen readers. Optional balloons occupy their own region below the rewards and cannot cover navigation. Duplicate web headers/quiz controls are hidden only during completion and restored on leaving/restarting. Completion resets scroll and focuses its heading, so keyboard navigation reaches Replay, Continue and Home before balloons. Scoring, reward count and speech policy are preserved.

Validation:

- Focused `npm test -- tests/completion.spec.js --reporter=line`: **4 passed / 0 failed** (2.9s). Layout matrix: EN/DE × scores 0/5, 2/5, 5/5, 10/10 × six viewports (320×480, 360×640, 568×320, 640×240, 800×1280, 1280×800). Checks cover star containment/wrapping, immediate unobstructed ≥48px controls, exact summary, no horizontal overflow and scroll reset.
- Additional coverage: 200% CSS text in three small viewports, reduced motion, keyboard order/summary Replay, immediate Continue/Home without balloon interaction, and restored quiz layout after Continue. CSS text enlargement is browser evidence, not Android system-font validation.
- Full `npm test -- --reporter=line`: **39 passed / 0 failed** (39.5s), including existing audio, Prepositions and learning regressions.
- Visual review: German ten-star completion at 320×480 and 568×320, plus 200% text at 640×240. Navigation remains visible; optional rewards/summary may extend below the fold and remain scrollable on very short/large-text screens.
- Android Studio JDK 21: `JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home' ANDROID_HOME='/Users/paulbell/Library/Android/sdk' ./gradlew testDebugUnitTest assembleDebug lintDebug --console=plain`: **BUILD SUCCESSFUL** (3s), assembleDebug/lintDebug passed. Native unit task was UP-TO-DATE with its unchanged **7 passing tests**.
- Lint: **0 errors / 7 warnings / 2 informational findings**, unchanged categories from the audio checkpoint.
- APK assets match `app.js` and `index.html` byte-for-byte. APK SHA-256: `bbd255dcc53400899ab4963ae5b3a90d287679672d5b3478b56dcca37b4c4321` at `app/build/outputs/apk/debug/app-debug.apk`.
- Initial sandboxed Chromium launch failed on permissions. Authorized runs passed; an intermediate focused run was interrupted to correct the test's repeated fresh-shell setup.

No physical Samsung S24/Amazon Fire Max testing was performed. Device insets, real system font scaling, TalkBack/touch and both orientations remain outstanding. No neural TTS or native migration was started. Next implementable P0: Letters display-case consistency and bilingual initial-letter/sound review.

## P0 Prepositions correctness — 2026-09-21

Source: clean `231f875` plus the local checkpoint `fix: align preposition scenes and bilingual narration`. No native migration or neural audio work.

Changes: six relation records now bind the reference object/count to authored EN/DE phrases. Spoken choices are the actual four displayed choices in display order (including “in” when offered). Correct feedback and hints name the table, box or two rocks accurately, using German dative phrases and capitalized subjects. Scene accessibility text describes the same relation. Responsive spacing prevents next-to clipping/between overlap; the animal stays within the table legs in under scenes.

Validation:

- Focused `npm test -- tests/prepositions.spec.js --reporter=line`: **3 passed / 0 failed** (10.9s). Exhaustive matrix: 6 relations × 4 animals × 2 languages = 48 cases, covering actual choice ordering, Replay, speaker isolation, hints, retries and score/feedback. Geometry checks cover all six relations at 320×700, 360×800, 800×1280 and 1280×800.
- Full `npm test -- --reporter=line`: **35 passed / 0 failed** (38.8s), preserving audio and learning regressions.
- Browser visual review: inspected all six narrow-screen scenes as a montage; stacking, containment and object separation were visible as intended. This is Chromium/macOS rendering, not Android font/device evidence.
- Android Studio JDK 21: `JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home' ANDROID_HOME='/Users/paulbell/Library/Android/sdk' ./gradlew testDebugUnitTest assembleDebug lintDebug --console=plain`: **BUILD SUCCESSFUL** (4s). `assembleDebug` and `lintDebug` passed. Unchanged native unit task was UP-TO-DATE, retaining its **7 passed / 0 failures / 0 errors** result.
- Lint XML: **0 errors / 7 warnings / 2 informational findings**, same warning categories as the audio checkpoint below.
- Packaged `app.js` and `index.html` match current source byte-for-byte.
- APK: `app/build/outputs/apk/debug/app-debug.apk`; SHA-256 `ad708db0798064966dc96deb7668f344c70e67616a4239758d807d256fdb596b`.
- Initial focused browser launch was sandbox-blocked; authorized Chromium runs produced the results above.

Samsung S24 and Amazon Fire Max physical scene/voice review remains outstanding. Emoji remain temporary artwork; no native Prepositions migration or varied-context content expansion is claimed. Next implementable P0: completion/reward layout on narrow/short screens.

## P0 audio reliability — 2026-09-21

Source: local changes based on clean `eb5b68e`, committed as `fix: harden audio policy and TTS lifecycle`. Protected checkpoints `f72c5f7` (speech safety) and `796359e` (product priorities) remain intact. No neural engine, Voice Lab, downloaded model or personality pack was introduced.

Final automated evidence:

- Focused: `npm test -- tests/speech.spec.js tests/audio-reliability.spec.js --reporter=line`: **20 passed, 0 failed** (6.6s).
- Full: `npm test -- --reporter=line`: **32 passed, 0 failed** (30.9s). All original tests remain; old force-through-Off expectations deliberately follow the new policy. Coverage includes all 53 bilingual lessons, seven quiz modes, sanitation and pointer/Enter/Space speaker isolation.
- `JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home' ANDROID_HOME='/Users/paulbell/Library/Android/sdk' ./gradlew testDebugUnitTest assembleDebug lintDebug --console=plain`: **BUILD SUCCESSFUL** (10s).
- Native unit tests: **7 passed, 0 failures, 0 errors, 0 skipped**. They exercise the actual pure Kotlin legacy lifecycle helper: latest-only readiness, cancellation, stale callbacks, initialization/playback failure, EN/DE switching, locale preference, same-language fallback and exclusion of network/uninstalled voices. They do not instantiate Android TextToSpeech or prove audible output.
- `assembleDebug`: **passed**, APK at `app/build/outputs/apk/debug/app-debug.apk`.
- `lintDebug`: **passed, 0 errors / 7 warnings / 2 informational findings**. Warnings: OldTargetApi (1), UnusedAttribute (2), GradleDependency (3), SetJavaScriptEnabled (1). Information: AutoboxingStateCreation (2). Separately, Kotlin emits one pre-existing VIBRATOR_SERVICE deprecation warning.
- APK SHA-256: `1b998f60584d730dbf5ba89265b84ef4b2a2275e18d374dddbea6f4bd19e3fff`.
- JDK: Android Studio bundled JDK 21; source/bytecode target remains 17. Initial sandbox runs failed on Chromium Mach-port permissions and Gradle socket initialization; authorized runs outside the sandbox produced the passes above.

Speech mocks establish policy/ownership requests, not Samsung/Fire compatibility. No physical device was tested. Samsung S24 and Amazon Fire Max checks remain required: airplane-mode EN/DE voices, absent language data, first-use readiness, rapid Replay/options, pause/resume, Home/Back/lesson return, durable reset before first activity, actual silence in Off and audible clarity/sanitization. Full native Options return/session recovery remains wider P0; leaving the learning surface currently disposes it and Options returns Home. No legacy migration gate is declared closed.

## Evidence scope

The V1 results below are historical verification from 2026-09-20, before the Compose shell and subsequent P0 work. They do not establish current native behavior. Source determines current implementation; master specs determine direction.

The [historical audit](TECHNICAL_AUDIT.md) records a later hybrid build at `290ff03`: build/lint passed with 0 errors / 6 warnings and 9 browser tests passed. The prior session handoff records the subsequent answer/audio isolation patch: build/lint passed and 12 browser tests passed. These results were not rerun during Documentation Pass 1 (2026-09-21).

No physical S24/Fire validation is recorded. Browser tests exercise legacy assets with mocked speech, not Compose, Android Back/recreation, device insets or actual TTS output.

## Historical hybrid audit verification (2026-09-20)

Retained from the prior handoff; these observations describe the audit revision, before the answer/audio isolation fix:

- `JAVA_HOME=/home/paul/.local/share/basti-tools/jdk17 ./gradlew assembleDebug lintDebug --console=plain`: successful, 0 lint errors / 6 warnings. First sandboxed attempt failed on network-interface initialization; escalated run passed in 2m41s.
- Existing Playwright suite: 9/9 passed. Uses mocked Android speech; does not establish actual device audio or Compose behavior.
- Focused bilingual matrix: seven quiz modes × English/German × all/questions/off. Automatic speech present in all/questions and absent in off; four answer speakers rendered.
- Tested scores 0/5, 2/5, 5/5, 10/10: generated star count and text agree. Double correct tap awards only once; Continue resets session. Ten-star visual layout still clips on phones.
- Confirmed keyboard speaker activation submits an answer; correct speaker + Enter sets score=1 and answered=true.
- Confirmed manual speech bypasses Sound Off; tutorials marked heard while off; fetch/chase select old animation family; preposition sentences reference wrong objects.
- `adb devices` outside sandbox: no devices attached. No physical S24/Fire validation.
- Latest published release is v1.0.0, an older artifact; current debug APK ~8.5MB versus tracked V1 APK ~48KB. Version remains code 1/name 1.0.


The subsequent P0 patch added English/German coverage across seven quiz modes for pointer/Enter/Space audio activation, Tab order and repeat scoring. The handoff recorded 12 browser tests passing in 2.8 minutes and a passing build/lint run.

## Historical V1 fixes (2026-09-20)

- Fixed invalid quoting in the quiz's Learn this verb action and lesson speech
  button (including the owl explanation containing `'hoo'`).
- Resizing now updates the layout indicator without regenerating questions,
  resetting answers, or replacing an open lesson with the library.
- Both lesson return buttons and Android Back return to the same quiz question.
  Repeated clicks on a correct answer cannot award extra points.
- Cancelled delayed speech when navigating away or backgrounding the app.
- Added Android TTS service discovery and selection of installed offline voices.
- Blocked WebView network loads and external navigation; retained no INTERNET
  permission and no Google Play Services dependencies.
- Added system-bar insets for Android 15 and preserved Back navigation there.
- Corrected repeated English maths wording, singular agreement in both languages,
  the German horse picture/word mismatch, plural counting questions and German
  reflexive wording for slithering. These are corrections to simple existing
  content; arithmetic difficulty has not increased.
- Weekday questions now include the Sunday/Monday boundary.
- Mixed rounds draw from shuffled sets so a short round contains varied activities.
- Validated stored language/round/number settings and bounded small choice sets.
- Made spatial scenes clearer with CSS objects and proper occlusion for in/behind;
  under now uses a table, and between uses two rocks.
- Added distinct upside-down, climbing and curling animation variants.
- Improved narrow-screen text wrapping, button sizes, accessible button labels,
  live feedback, switch state and reduced-motion support.
- Escaped the Android app-name apostrophe, added a Gradle wrapper, limited local
  build memory, and updated CI to install explicit SDK packages, build and lint
  with the wrapper, and fail if the APK is missing.
- Added repeatable Playwright checks as development dependencies only.

## Historical V1 verification

Verified on 2026-09-20 against the V1 artifact, not current main:

- Final Playwright run: **9 passed (1.0 minute)**.

- `./gradlew assembleDebug lintDebug` with the local complete JDK 17: **passed**.
  The checksum-pinned wrapper was used for the final build.
- Android lint: **0 errors, 3 warnings**. Two warnings note that newer manifest
  attributes are ignored on older Android releases; the third notes JavaScript
  is enabled in the intentional local WebView. See `verification/android-lint.txt`.
- APK signature validation: **passed**, with v1 and v2 signing.
- Packaged `assets/index.html` and `assets/app.js`: byte-for-byte identical to
  the source files used for that historical build.
- APK manifest inspection: Android 6+ (minimum API 23), target API 35,
  exported launcher Activity, and VIBRATE as the only permission. No network
  permission or Google Play Services runtime libraries.
- Offline browser checks cover persisted English/German settings, all seven
  quiz modes through completion, wrong-answer retries, same-question lesson
  return before/after answering, browser viewport resizing without regeneration, all 53 lessons
  in both languages including replay buttons, manual speech with automatic
  speech off, cancellation on exit, and invalid stored settings.
- Number checks exercise 2,100 generated questions across ceilings 10, 20, 50,
  100, 101, 200 and 9,999, plus 2,100 arithmetic questions. Choices remain unique
  and within bounds; object counts stay at 20 or below; arithmetic stays within 10.
- Layout checks cover 320×700, 360×800, 800×1280 and 1280×800 in both languages,
  including all lessons. Phone/tablet previews are in `verification/`.

APK output: `app/build/outputs/apk/debug/app-debug.apk`.
Published APK: `releases/v1.0.0/Basti-Learning-Adventure-V1-debug.apk`.
Its SHA-256 is recorded in `verification/apk-sha256.txt`.

## Device checks still required

At historical verification time no Android phone/tablet was attached, and the
verification host lacked `/dev/kvm` for an accelerated Android emulator. Native launch, touch behavior, audio output,
system Back and insets must still be checked on the Samsung and Fire devices.
Browser tests exercise the actual packaged assets offline, with a mock native
speech bridge; they cannot prove the device's TTS engine or installed voices.

For spoken questions, install English and German offline voice data using the
device's TTS settings. The historical implementation did not guarantee a safe fallback for missing voices. The P0 reliability implementation above now rejects missing-language requests; actual offline speech still requires device testing. Visual activities and Hint remain available.

Artwork still uses system emoji and lightweight CSS. The emoji appearance and
availability depend on the device's fonts. Some lessons share general motion
families rather than bespoke illustrations of each action.

The original verification was local. The historical CI also built/linted the
source and ran the then-current nine browser tests. The version 1 release
contains that historical APK; it does not represent current main.
The published APK retains its original debug signature. CI build artifacts
use an ephemeral debug key and are separate test builds.

## Build/test commands

With JDK 17 and the Android SDK configured (see README.md):

```sh
./gradlew assembleDebug lintDebug
npm ci
npx playwright install chromium
npm test
```

Generated APK: `app/build/outputs/apk/debug/app-debug.apk`. Historical release
checksum and screenshots in `verification/` apply only to their original artifact.

## Technical references

The retained Android Gradle Plugin 8.7.3/Gradle 8.9 combination follows the
[Android compatibility table](https://developer.android.com/build/releases/agp-8-7-0-release-notes).
TTS discovery and offline voice filtering follow the
[Android TTS engine documentation](https://developer.android.com/reference/android/speech/tts/TextToSpeech.Engine).
## Follow the Instructions v1.1 (2026-09-27)

The approved Follow object pool is now six animals: the original crocodile,
dinosaur, snake and fish plus the existing canonical horse and whale artwork and
Vocabulary wording. Each task still renders exactly four image targets, selected
from a finite deterministic target/set catalogue. Activity revision is **2** and
content version is **1.2**. The host accepts revision-1/content-1.1 journals through
a frozen legacy repository, preserving their exact task choices and progress; new
rounds use revision 2.

Validation: focused JVM `*Follow*` **4/4**; focused Follow instrumentation
**2/2** on `Medium_Phone_API_35`; full JVM **321/321**; `assembleDebug` passed;
`lintDebug` passed with the repository's existing **0 errors, 3 warnings and 2
informational findings**. A package-filtered instrumentation run made before
these tests existed completed **0/0**. The later full emulator run started 119
tests and reproduced one existing `ActivityActionAdoptionTest` display assertion
failure at the vocabulary orientation case, then stopped progressing at 59/119;
no Follow test failed. No production change was made for that unrelated emulator
failure. No physical S24/Fire acceptance is claimed.
