# One and Many / Einzahl und Mehrzahl — 2026-12-17

Owner requested everyday singular/plural practice instead of the proposed Number
Stories guidance refinement. Base `081c8a9d62daeaceb78d66ec27c303c74f443e19` passed
[hosted run 222](https://github.com/paulyglocke/Basti-Learning-Adventure-Public/actions/runs/50023107228).
This checkpoint is implemented and locally verified. Owner requested commit and
push; hosted confirmation of the expanded selection remains pending.

## Learning and interaction

The new Words & Talking / All Activities entry has Learn and Practice views.
Learn starts with one banana / two bananas, with an optional three-object group.
Six everyday nouns reuse canonical vocabulary records and single-object artwork:
banana, apple, orange, book, pencil and backpack. EN/DE count phrases are authored
explicitly, including eine Banane / zwei Bananen, ein Apfel / zwei Äpfel, ein Buch /
zwei Bücher, and ein Rucksack / zwei Rucksäcke. No translation or suffix guessing.

Picture taps speak the full phrase; Listen to both contrasts the singular/plural
pair. Choosing a word or quantity also speaks its matching phrase. The concept
explanation is optional. Invite saying the words without a microphone or automatic
speech score. Explore creates no quiz journal or assessment. Pictures appear before
the word chooser and retain equal object sizes in separate countable cells.

Practice asks for an authored noun-number phrase and offers one versus two/three
of the same object. Five/ten-task frozen rounds balance singular/plural targets and
correct sides in shuffled orders, with no repeated target fact. Choices initially
show pictures; Help reveals the matching phrases. Only an explicit answer tap
records recognition evidence. A wrong answer offers retry; success waits for Next.
Returning to Learn from an unsolved item records hint support without an attempt.
Replay, existing audio settings and shared completion/balloons remain available.

## Architecture and compatibility

New typed NounNumberGroup records reference existing vocabulary IDs/artwork. The
separate grammar catalogue is schema 1/revision 1. The owner reuses the established
DurableSessionHost, atomic journal, progress repository and owned AdditionAudio
adapter. No shared wire-format, existing activity/content identity, legacy route,
audio engine, preference store or artwork changes. `noun-number-session` is a new
independent journal; existing rounds remain readable. Event language keeps English
and German evidence distinct; singular/plural skills do not claim production,
reading, broad plural-rule mastery or generalisation beyond this starter.

The shell Bundle stores validated Learn/Practice destination, vocabulary ID and
plural count. Options/recreation preserve these and the exact practice plan, even
when settings change future round length. Practice Back returns to Learn; Learn
Back returns Home. New owners restore silently. OFF remains lazy; current owned
speech cancels on navigation/background/language/selection boundaries. Six images
decode off Main through the existing bounded cache and publish on Main. Missing
pictures block answers and offer a retry. The shell's new rendering call is a
separate composable to stay under the JVM method-size limit.

Home has 37 live entries: 34 native and three retained web entries. Words & Talking
has six entries; other category membership and historical All Activities order
remain intact, with the new entry appended. No source artwork is added; all six
original pictures were visually inspected for single-object clarity.

## Validation and acceptance

Full JVM **763/763** passes, with no failures/errors/skips. Six new cases verify
explicit bilingual forms, structural source assets, balanced deterministic plans,
choice semantics, exact restored wrong/answered/completed work, language/support,
deduplicated progress and rejection of semantically altered snapshots.

Both debug APKs build; lint has **0 errors, 7 warnings and 2 informational findings**.
The full JVM run is preserved in `build-authored.log` (that combined command later
failed compiling a test scroll-helper typo). `build-test-helper.log` completes both
APK assemblies/lint, and `build-capture-names.log` builds the final test APK. The
1h24m raw build elapsed includes a host/session pause and is not a performance result.

Focused Android **11/11** passes in 52.383s: eight EN/DE × phone/short/tablet portrait/
tablet landscape cases at 2× text, with larger support text also on in German;
two real five-/ten-task routes; and one owner test covering both languages and
ALL/QUESTIONS/OFF. Fixtures exercise all six nouns and three-object plurals, readable
uncapped copy, correct accessible group labels, minimum targets, unscored listening,
Help, answer gating/retry with simulated unavailable images, correct answer and
reachable Next. Routes check Options origin, exact Learn selection, wrong/answered/
completed recreation, language and future-round setting changes, Help/Replay/retry,
Learn return and shared completion/progress. The owner proves OFF is lazy, exact
EN/DE request text, silent fresh-owner restoration and unchanged saved round length.

Initial Android **7/11** passes, four failures: tablet screenshot names contained
capital letters and failed the capture helper's strict filename guard. Only the
filenames were lowercased; all layout/capture assertions and time bounds remain.
Original output is retained as `android-initial.txt`.

The full configured Android selection plus HomeRouteTest passes **109/109**, with
no failures/errors/skips, 487.789s. This includes all 107 configured cases plus
English/German entry/actual framework recreation across all 37 Home destinations.
CI adds the eleven new cases without removing any prior class. Current hosted
confirmation remains pending; local emulator success is a separate evidence layer.

Six final genuine display PNGs have matching device/local hashes. Four were
visually inspected: German production one/three books, English correct one/two
books, German tablet-fixture one/two bananas, and German short-fixture backpack
Help. Counts, whole objects and singular/plural forms are clear in those views.
The short capture shows Help and part of the choice cards; remaining content is
reachable by scrolling. Automated readability assertions separately inspect full
text, with no overflow/ellipsis. [Screenshot gallery](index.html).

Component fixtures use explicit density 1 and 2× text in 360×800, 640×320,
800×1100 and 1100×800 dp hosts. They occupy part of the physical emulator display;
status-bar overlap is a fixture/inset limit, not a production inset result. The
two production captures use the real app shell and its insets. Enlarged/short
windows require scrolling; green tests do not establish physical child usability.

Only the dedicated Basti_Pattern_20261111/API35 emulator was used. No wipe,
uninstall, app clear or stable/physical-device changes. Restoration verifies all
**89 original paths/bytes** and recorded display/font/rotation/animation settings
match. Generated data remains separately in `cache/noun-number-20261217-generated`.
The installed app and test APKs match the exact local SHA-256 identities.

Evidence: [final Android run](evidence/android-full.txt),
[focused Android run](evidence/android-focused.txt), [counts/scope](evidence/android-summary.json),
[passing JVM results](evidence/jvm-results.zip), [JVM count](evidence/jvm-summary.json),
[final source/APK/asset identities](evidence/tested-source.json),
[installed APK verification](evidence/installed-apks.json),
[final assemblies/lint](evidence/build-test-helper.log),
[final test APK](evidence/build-capture-names.log), [lint XML](evidence/lint-results.xml),
[capture provenance](evidence/captures.json), [restoration](evidence/restoration.json),
[initial Android failure](evidence/android-initial.txt),
[initial JVM failures](evidence/jvm-initial-failures.zip).
Initial compiler attempts caught missing shell wiring and the sealed model's
package boundary. The enlarged shell rendering method hit the JVM size limit and
was extracted. The JVM asset test initially used unavailable desktop ImageIO; its
file/signature checks and actual Android image-decode checks remain. Two old Home
prototype fixtures still expected 36 entries / five Words entries; their explicit
expectations now include the new 37th/sixth entry. Original logs and failed JVM XML
are retained separately; assertions were preserved, with no timeout extensions.

Recognition with these pictures does not establish spoken grammar ability.
Physical S24/Fire, audible offline voices, child usability, actual TalkBack/switch,
in-place upgrade and true process-death acceptance remain separate.
