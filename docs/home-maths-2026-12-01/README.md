# Maths browsing sections — 2026-12-01–03

Checkpoint 2 of the [approved consolidation plan](../CONSOLIDATION_PLAN.md), requested
by the owner's “next job”. Baseline `69cbe3e998d9218f5529dc69ccbe43a9bd001e97`,
initially clean main. Work resumed after the server interruption; no installs/tests
were repeated based on unknown process state. No new commit/push requested. No agents.

## Resulting browsing structure

The existing Numbers & Maths category shows four illustrated sections on the same
scrollable page. All 20 activities remain directly selectable, without prerequisites,
mandatory progression, collapsed choices, a new Home page key or an adaptive ranking.
Existing exercise artwork illustrates section headings; no new bitmap assets.

| Section (English / German) | Existing Home IDs in display order |
| --- | --- |
| Count and compare / Zählen und vergleichen | count, subitising, quantityMatch, compareQuantity, numberOrder |
| Build and change groups / Mengen legen und verändern | countingTray, buildFive, buildTen, makeFive, quantityChange, conservation |
| Add and take away / Dazulegen und wegnehmen | numberStories, addTogether, subtraction, math, addChallenge, mixedAddition |
| Patterns and length / Muster und Längen | patternBuilder, lengthComparison, lengthOrder |

Descriptions distinguish recognising/order, building missing parts/changing groups,
small/larger sums and picture stories, and patterns/length. These are browsing hints,
not new skill taxonomy or mastery claims. Make 5 remains choice-based missing-part
practice; Build 5/10 remain egg construction; Counting Tray builds requested groups;
One More/Less changes quantities; Number Stories applies construction in contexts.
No mechanics are merged. Existing card labels/descriptions and artwork remain intact.

[Section metadata](../../app/src/main/java/com/bellfamily/bastischool/ui/home/HomeMathsSection.kt)
references existing IDs; [Home rendering](../../app/src/main/java/com/bellfamily/bastischool/ui/home/HomeBrowseScreen.kt)
uses the unchanged card registry and dispatch. The canonical Maths category ID list
is unchanged; only the grouped visual order differs. The All Activities list and
other category pages remain unchanged. Heading artwork is decorative, headings
retain accessibility semantics, and narrow/large-text windows stack artwork/copy.

No learning route, activity/skill ID, journal schema/bytes, reducer, progress rule,
audio engine, speech policy or navigation parent is changed. Options/language and
browsing scroll still use the existing category:MATHS state. Activity-root Back/Home
retain their safe Home destinations. Existing Numbers/Easy Maths remain web routes.

## Verification status

- Initial build/JVM/assemblies/lint passed before the final copy/test additions.
  [Original build](evidence/build1.log). Final runtime JVM result: 752/752; assemblies/lint pass.
  Build 2 ran the full JVM suite; subsequent builds changed only Android test/capture
  code, with identical production APK bytes. [Summary](evidence/build-validation.json).
- JVM partition guard checks all 20 IDs exactly once against the unchanged category;
  existing independent Home identity/destination tests remain in the full suite.
- New component cases exercise EN 1× phone, DE 2× phone, DE 1.5× short landscape and
  DE 2× tablet landscape, readable section text, heading semantics, all 20 card
  actions and unchanged 36-card All Activities. Results: 4/4 passed. [Strict result](evidence/local-layouts.json).
- New production EN/DE cases use keyboard entry, partial counting-tray work, actual
  recreation, language change, Options/Home/re-entry, unchanged journal/progress
  bytes during browsing, and restored browse position. Results: 2/2 passed. [Strict result](evidence/local-navigation.json).
- Existing retained Numbers Options/recreation DOM/question check: 1/1 passed,
  [strict result](evidence/local-compatibility.json). Complete final selection: 49/49 passed, zero failures/errors/skips, 233.227s.
  [Raw runner](evidence/local-configured.txt), [strict summary](evidence/local-configured.json).
  The six new Maths cases extend the old 42-case selection to 48; the focus-handoff
  regression below adds one more, for 29 classes / 49 expected cases without dropping
  prior classes. Focused new cases overlap this final selection; Numbers is separate.

## Capture window readiness found during regression

The first complete selection was 47/48: all six Maths cases passed, but the existing
capture fixture hit its immediate resumed/focused-window guard after an Activity
handoff. [Original runner](evidence/local-configured-window-focus.txt),
[derived summary](evidence/local-configured-window-focus.json). This is separate from
learning behavior and the historical Compose disposal investigation.

A controlled Dialog focus handoff reproduces the same old guard failure (0/1).
The test deliberately releases focus after 500ms; that delay simulates the handoff
and is not in the helper. [Fail-before runner](evidence/local-focus-before.txt),
[original helper](evidence/NativeReviewCapture.focus-before.kt.txt),
[identities](evidence/focus-before-identities.json). The helper now waits up to 5s
for the same single resumed/attached/focused-window predicate before requiring its
existing two committed frames and expected-screen assertions. It does not retry or
substitute screenshots. The controlled regression passes 1/1 afterward, including
actual blue saved-pixel verification. [Pass-after](evidence/local-focus.json),
[final build](evidence/build6-focus-fix.log). The final 49-case selection passes; see the result above.

The following complete selection passed the focus case but was 47/49 because two
existing route tests restarted already-completed saved rounds. Their helper always
called performScrollTo, including on the fixed completion button with no scroll
ancestor. [Original runner](evidence/local-configured-completed-controls.txt),
[derived summary](evidence/local-configured-completed-controls.json),
[original helper identities](evidence/completed-controls-before-identities.json).
Verbs/Build 5/10 now scroll only targets with a scrollable ancestor, then still assert
visibility and perform the actual click. No interaction/assertion is skipped.
The affected two route cases pass from their existing completed journals (2/2),
[result](evidence/local-completed.json); the complete final 49-case selection also
passes. [Final build](evidence/build7-completed-controls.log). Production APK bytes remain identical to the full-JVM-tested runtime.

The first two new navigation-fixture attempts also remain: initial focus setup ran
in touch mode (0/2), then a directory-backed journal was read as one file (0/2).
Those fixture errors were corrected using the established keyboard-mode setup and
complete relative-path/byte snapshots, retaining assertions. Raw logs and exact
initial fixture sources/hashes are in evidence; no production defect is attributed
to them.

[Hosted run 215](https://github.com/paulyglocke/Basti-Learning-Adventure-Public/actions/runs/46645638042)
passed for baseline `69cbe3e`: build, Android instrumentation and browser jobs; signed
distribution skipped. [Metadata](evidence/hosted-215-source.json),
[job results](evidence/hosted-215-jobs.json). This confirms the preceding screenshot
checkpoint, not the current Maths change. Its hosted result needs later publication.
Historical Compose disposal and physical/audio/child/assistive acceptance remain separate.

## Environment and acceptance limits

Only the owned Basti_Pattern_20261111/API35 arm64 AVD is targeted, explicit
emulator-5554, headless SwiftShader, 1080×1920/density420/animations disabled. Original
88 app files were copied intact/hash-verified before testing. No wipe/uninstall/app
clear or stable/physical-device data access. All 88 original file paths/bytes were
restored/hash-verified, all recorded settings match (including null animator scale), and the original Medium Phone config hash is
unchanged. Generated data remains intact in cache/home-maths-20261201-generated.
The owned emulator was closed gracefully and process/serial absence verified.
[Restoration](evidence/device-restoration.json), [shutdown](evidence/device-cleanup.json).
Final built/installed APK hashes match; [identities](evidence/local-installed-identities.json)
and [tested sources](evidence/tested-source.json) tie results to this candidate.

Component captures are isolated fixtures with explicit density/font/window bounds;
production captures use MainActivity's real shell/density. Production entry filenames
identify their displayed language; build-section files explicitly name both the
starting and destination language after the intentional switch. Saved PNGs must be genuine,
device-hash verified and tied to tested sources/APKs; do not infer acceptance from
filenames alone. Clarity for Basti, actual TalkBack/switch use, audible offline voices
and S24/Fire acceptance require the owner-managed review, not these automated checks.

## Visual review and refinement limits

[Gallery](index.html), [capture hashes](evidence/captures-final.json) and
[visual observations](evidence/visual-review.json) distinguish production from
component evidence. The final build supplies 21 genuine PNGs: four MainActivity
captures, sixteen component captures and one focus-regression fixture. Nine were
visually reviewed. Intermediate successful captures were retained separately in
a temporary archive; the review's final files are tied to the final APK identities.

The fixture host omits MainActivity's production inset handling, so status-bar/chrome
overlap in those bounded fixture images is not a production inset result. Existing
card text still has narrow-word wrapping at 2× (for example Zahlenfolge); card
artwork/text stacking is a further refinement, not a fully polished or physically
accepted large-text claim. New section headings/descriptions pass their explicit
wrap/overflow assertions. The four headings also add scroll height: child-use review
must establish whether they help discovery. This slice organises the same 20 choices;
it does not claim reduced total scrolling or a validated child learning journey.

The final diagnostics pull accumulates historical reports and the deliberately
missing-artwork self-test fixture; these are not new production failures in the
49/49 run. Original raw failures, sources, logs, PNGs, JVM XML ZIP and lint XML remain
verbatim. No new browser/full all-Home matrix or physical/audio/child acceptance is
claimed. Hosted confirmation of the current candidate remains pending publication.
