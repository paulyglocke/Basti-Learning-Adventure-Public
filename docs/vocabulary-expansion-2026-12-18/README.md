# Everyday vocabulary expansion — 2026-12-18

Owner asked to expand vocabulary thoughtfully after the One and Many/Say it first
checkpoint. Published base `f33a7696` passed GitHub run 224. This work adds four
useful meanings and a [small-pack vocabulary plan](VOCABULARY_PLAN.md) that connects
objects with actions, description and communicating daily needs.

## App changes

- **Box / Schachtel, brush / Bürste, shoe / Schuh, tooth / Zahn** have canonical
  records, clear single-object illustrations, EN/DE find prompts and short sentence
  examples. The illustrated brush is a hairbrush; the box is a cardboard box.
- **Everyday words / Alltagswörter** is the fourth Vocabulary Booster set, reusing
  Explore, Find and What is it?. There are 26 shared vocabulary records overall.
  New 5/10 sessions cycle through all four words before repeating; existing animal,
  classroom and food activities retain their own content and saved sessions.
- **One and Many** now uses ten nouns and thirty explicit EN/DE 1–3 phrases,
  including boxes, brushes and teeth. Five-question rounds mix two new/three
  starter nouns; ten cover every noun once. Singular/plural targets and answer
  positions remain balanced. Learn also offers each shared sentence and manual
  Listen. Say it first reuses all ten nouns without scoring speech.
- **Published rounds remain intact.** New noun-number rounds use activity
  revision 2/content 1.2. The explicit v1 reader retains the original eighteen
  groups and exact frozen tasks/support/answers/wording/progress origins. Wrong,
  solved and acknowledged-completed old rounds restore silently; Play again alone
  starts expanded v2. No journal/checkpoint schema change or reset.

The new Vocabulary quizzes use separate `activity.vocabulary.everyday.find/name`
identities and existing durable hosts/progress. Shared recognition evidence still
means recognition; free listening, Reveal and speaking opportunities emit no
automatic correctness, participation or mastery claims. No new audio engine,
microphone, speech grading, remote runtime dependency or Home entry.

## Artwork and review

[Original artwork and full prompt set](artwork/README.md) were produced with the
built-in imagegen tool and copied unchanged into
`app/src/main/assets/vocabulary/everyday/`. All four originals were visually
inspected for intended sense, whole-object count and coherent style. PNGs stay
language-neutral and decode through the existing bounded bitmap caches.

The [device gallery](index.html) contains twelve genuine captures. Genuine
device PNGs are copied unchanged and compared to device SHA-256 values; component
captures use explicit emulator fixture sizes, not physical tablets.

## Verification

- Full JVM: **773/773**, zero failures/errors/skips. Coverage includes explicit
  bilingual forms, deterministic balanced new rounds, both vocabulary directions,
  four-word cycles, separate progress, browsing restoration, hidden models and
  actual published v1 journals at both round lengths and three saved phases.
- Debug app/test APKs and lint pass: **0 errors, 7 warnings, 2 informational**.
  Only Android test source changed after the full build; assembly/lint reruns
  passed for the dynamic layout count and explicitly framed picture captures.
- Android: **33 distinct cases pass** across the final **16/16** layout run
  (194.814s) and **17** unchanged route/owner/startup/Home cases from the initial
  selection. The initial 33-case selection had 25 passes and eight stale-count
  failures (268.693s); its successful eight One and Many layouts repeat in the
  final run. This is not a single 33/33 or a full-app run. Runtime APK SHA-256
  stayed identical across both selections; initial/final test APK hashes are
  recorded separately.
- Both languages, every new word, 5/10 vocabulary rounds, hidden/revealed recall,
  Sound Off/manual speech policy, no free-speech evidence, wrong/retry/Help,
  Options/recreation, old food-round preservation and every Home destination
  remain covered. All ten nouns/counts/phases pass at 2× text in phone, short,
  tablet portrait and landscape component fixtures.
- Twelve unchanged PNGs match their device hashes; **eight** app/fixture captures
  were visually reviewed, alongside all four original illustrations. Production
  captures include real system insets; component fixtures occupy only their
  explicit logical viewport and can overlap system chrome. Lower conversation
  and navigation copy may require scrolling; the screenshots do not show every
  control at once.
- All **89** original app file paths/bytes and settings were restored and verified.
  Generated app data is retained under
  `cache/vocabulary-expansion-20261218-generated`; the owned AVD was gracefully closed (no adb devices remain).

The first JVM run had one fixture setup failure in the deliberately forged-v1
test: its temporary repository version did not match the fake plan. A matching
counterfeit repository now allows the intended rejection boundary to be tested.
The initial 773-test log/XML remain in evidence. The first Android selection used
an old six-word expected listening total (24); all ten words now cause 40 listens.
The assertion now derives its exact total from the noun/count/phase coverage.
That initial selection completed all 33 cases: 25 passed, and only the eight
Say it first layout instances failed at that stale total. The new vocabulary
EN/DE routes, food compatibility, audio owner, recognition routes and all 74
Home destination recreations passed. A final sixteen-layout selection covers
the corrected cases and the new plural captures on the identical app APK.
No assertion, language, image, phase, viewport or timeout coverage was removed.

Evidence: [build log](evidence/build-final.log), [test-APK rebuild](evidence/build-layout-fix.log), [final capture build](evidence/build-capture-fix.log),
[JVM summary](evidence/jvm-summary.json), [final JVM XML](evidence/jvm-final-xml.zip),
[Android summary](evidence/android-summary.json), [initial Android run](evidence/android-initial.txt),
[final layout run](evidence/android-layout.txt), [capture hashes/producers](evidence/captures.json),
[installed APK hashes](evidence/installed-apks.json), [data restoration](evidence/restoration.json),
[initial JVM log](evidence/jvm-initial.log), [initial JVM XML](evidence/jvm-initial-xml.zip),
[v1 fixture capture](evidence/legacy-fixture-capture.log),
[fixture hashes](evidence/legacy-fixture-hashes.json),
[lint XML](evidence/lint-results-debug.xml), [source/APK identity](evidence/tested-source.json).

Reproduce on the owned API 35 AVD after preserving its existing data: build with
`./gradlew testDebugUnitTest assembleDebug assembleDebugAndroidTest lintDebug`,
install both debug APKs with `adb install -r`, then use AndroidJUnitRunner's
`-e class` selection from the evidence class-list files. The initial focused list
contains 33 cases; the corrected layout list has 16 cases. The new two-language
Vocabulary route class and extra sentence-owner case join the existing CI
selection (121 configured cases); local Home route checks add two further cases.

Physical S24/Fire, child recognition/use, actual TalkBack/switch operation, audible
installed offline voices, signed upgrade and true OS process death for these new
words remain separate acceptance checks. Activity recreation/fake-engine checks
do not establish them. Owner requested commit and push of this validated checkpoint. Hosted confirmation
of the expanded selection is pending; no hosted candidate result is claimed.
