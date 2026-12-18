# Say it first / Erst selbst sagen — 2026-12-17–18

Owner authorized this next step inside One and Many. Published base
`2d5a12ff46568f3ff427e46747dda4011b9a6a1d` passed
[GitHub run 223](https://github.com/paulyglocke/Basti-Learning-Adventure-Public/actions/runs/50122137412).
This checkpoint is implemented and locally verified. Owner requested commit and
push; hosted confirmation of the expanded selection remains pending.

## Learning behavior

Learn now offers **Say it first / Erst selbst sagen** using its selected everyday
word and two-/three-object group size. The first picture shows one object. Next
shows several of that same object; the following Next starts another familiar
word at one. All six existing nouns and authored EN/DE phrases are reused.

The invitation asks the child to say what is pictured. Before reveal, there is no
written target phrase or target-model speech. **Show the words** reveals the phrase
without automatically speaking it. **Hear the example** is a separate manual
action. **Try without the words** hides it again. The question can be repeated
without revealing the answer. Changing word/group restarts with a hidden single
object. Before reveal, accessible picture descriptions provide the quantity and
canonical bare noun, rather than the full inflected phrase; after reveal they
provide the requested model. No answer is hidden in the picture artwork.

Next is always optional: no spoken acknowledgement, model reveal, correctness
judgement, timer, score, completion award or microphone. This is self-paced
browsing, outside the picture-matching 5/10-round setting. It creates opportunities
for recall; the app cannot establish that the child spoke or used a correct form.
It creates no assessed/participation progress and makes no mastery claim.

## State and reuse

A small pure NounSayState/reducer owns word/group/one-many phase/reveal. The shell's
existing word/group fields and two additive phase/reveal Bundle keys preserve
the exact view through Options, language changes and framework recreation. Language
changes preserve an already-revealed model visually but never auto-narrate it.
Back returns to Learn. Explicit entry from Learn starts a fresh hidden one-object
example; a new cold app launch still follows the existing Home/browsing contract.
This adds no disk journal, content-repository revision, progress format or preference.

Actions are checked against the rendered state so stale/repeated clicks cannot
advance or reveal a different picture. Existing owned audio/cancellation, OFF
laziness, image decoding/cache and native group renderer are reused. Entry and
new-picture actions may narrate only the neutral EN/DE question. Revealing/hiding,
navigation/background/language boundaries cancel obsolete speech. Restoration is
silent; no heard-once tutorial state is introduced. Missing pictures retain the
explicit retry and block picture-dependent actions. Existing recognition records
and their frozen plans stay separate, including the established return-to-Learn
hint accounting and language policy.

Home remains 37 live entries (34 native/three retained web), Words & Talking six.
No artwork, lexicon expansion, new activity identity or native/legacy removal.

## Verification

Full JVM **768/768**, no failures/errors/skips; both APKs/lint pass with **0 errors,
7 warnings, 2 informational findings**. Five new pure cases cover all nouns/counts,
optional hidden/revealed progression, reset/invalid-target boundaries, accessible
facts without the target phrase, exact Options phase/reveal restore and stale
actions. The initial JVM run had one failure: an unknown word leaked the lookup's
NoSuchElementException rather than the state boundary's IllegalArgumentException.
The state now validates membership explicitly; the original failure XML/log remains.

Focused Android **22/22** passes, 141.623s, zero failures/errors/skips. Eight new
EN/DE × phone/short/tablet portrait/tablet landscape fixtures at 2× text (German
larger hints also enabled) exercise every noun, both plural sizes and both phases.
They assert no target/model-listen node before reveal, exact accessible descriptions,
readable uncapped model text, reveal/listen/hide/advance, minimum targets and image
failure gating/retry. Two new real routes verify actual saved Bundle phase/reveal,
Options origin, language changes, hidden/revealed recreation, silent Sound Off
interaction, no quiz journal/progress for fresh recall and exact existing recognition
checkpoint bytes across recall actions. The added owner case covers both languages
and ALL/QUESTIONS/OFF, no hidden-model requests, exact question/model speech, lazy
OFF, cancellation and rejection of a late speech result, and no assessment writes.
Existing eight picture-matching layouts, both real round lengths and the existing
owner restore/policy test also pass. No timeout extension or assertion removal.

The full configured selection plus both-language Home routing passes **120/120**,
550.988s, no failures/errors/skips. That comprises all 118 configured cases plus
the two actual Home route/recreation cases covering every one of the 37 entries.
CI adds eleven cases without dropping a prior class. Current hosted confirmation
remains pending publication; the preceding base passed run 223.

Six genuine final display PNGs have matching device/local SHA-256 hashes. Four
were visually inspected: English production hidden three books, German production
revealed drei Bücher, German tablet-fixture hidden two bananas, and German short
fixture revealed zwei Bananen. Counts, whole objects and phrase visibility match
the intended phases. [Screenshot gallery](index.html).

Component fixtures use explicit density 1 and 2× text in 360×800, 640×320,
800×1100 and 1100×800 dp hosts. They occupy part of the emulator display and omit
production inset handling. Status-bar overlap in those fixtures is not a production
inset result. Short/enlarged layouts require scrolling; screenshots may show only
part of the controls, whose full reachability/readability is separately asserted.
Production captures use the real app shell and insets.

After the server interruption, tested source/APK/PNG hashes were reverified; no
source changes or test rerun were needed. Restoration completed on 2026-12-18 and
verifies **89 original file paths/bytes** and all recorded display/font/rotation/
animation settings. Generated test data remains separately in
`cache/noun-say-20261217-generated`. Only the owned Basti_Pattern_20261111/API35
emulator was used; no wipe, uninstall, app clear or stable/physical-device changes.

Evidence: [build/JVM/assemblies/lint](evidence/build-corrected.log),
[full Android](evidence/android-full.txt), [focused Android](evidence/android-focused.txt),
[counts and class scope](evidence/android-summary.json), [JVM count](evidence/jvm-summary.json),
[JVM XML archive](evidence/jvm-results.zip), [lint XML](evidence/lint-results.xml),
[initial JVM failure XML](evidence/jvm-initial.zip), [initial build](evidence/build.log),
[tested source/APK identities](evidence/tested-source.json),
[installed APK verification](evidence/installed-apks.json),
[capture provenance](evidence/captures.json), [restoration](evidence/restoration.json).

Physical S24/Fire, actual audible offline voices, child usability, TalkBack/switch,
upgrade and true process-death acceptance are not implied by these emulator checks.
