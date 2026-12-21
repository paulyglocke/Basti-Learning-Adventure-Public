# Senior engineering and product review — 2026-12-18

Reviewed commit: `3f6f151be4369fee0de23c630d1dcbf757d168cf` on `main`.
Requested by the owner after publishing the everyday vocabulary expansion.
An independent senior engineer agent reviewed the implementation; the primary
agent independently checked findings, packaging, images, legacy boundaries,
curriculum and documentation. Salesforce and other work repositories were excluded.

The app has useful foundations worth keeping: semantic content IDs, explicit
EN/DE content, pure learning reducers, frozen plans, old-content readers, atomic
journals, deduplicated progress, silent restoration and owned speech. The most
valuable next work is recovery, artwork failure handling, asset budgets and
clearer learning journeys. Small feature-boundary extractions will reduce the
cost of later curriculum expansion.

This is a **review**, with recommendations below. No application source, artwork,
saved learning data, device or Git publication was changed for the review. The
new report, gallery, inventory scripts and evidence are local and uncommitted.

## Findings in priority order

### 1. High: a full shared progress store eventually blocks assessed practice

The shared store caps history at **10,000 events / 16 MiB** in
[ProgressCodec.kt](../../app/src/main/java/com/bellfamily/bastischool/learning/progress/ProgressCodec.kt#L13).
[FileProgressRepository.append](../../app/src/main/java/com/bellfamily/bastischool/learning/progress/FileProgressRepository.kt#L15)
reads/decodes the whole history and atomically rewrites it on every event. It
rejects new events at capacity. The durable host retains the pending event and
sets failure, then blocks further actions
([DurableSessionHost.kt](../../app/src/main/java/com/bellfamily/bastischool/learning/session/DurableSessionHost.kt#L46)).

The finite limit is intentional and tested; the missing capability is recovery.
Ten correct answers plus one completion use eleven events: approximately 909
ten-question rounds can exhaust the count bound, with retries consuming more.
This is illustrative arithmetic, not a forecast of Basti's usage or the byte limit.
It is a deterministic eventual boundary, not a newly observed device incident.

Owners usually flatten storage problems into `saveFailed`. For example,
[NounNumberViewModel.kt](../../app/src/main/java/com/bellfamily/bastischool/ui/grammar/NounNumberViewModel.kt#L124)
and [its retry UI](../../app/src/main/java/com/bellfamily/bastischool/ui/grammar/NounNumberScreen.kt#L49)
offer the same Retry for a transient write failure, a full history and an
incompatible/corrupt journal. Repeating Retry cannot resolve every one of these.

**Action:** introduce typed recovery states and an adult-controlled local
export/archive/repair path. Preserve original bytes, pending events, historical
origins and deduplication identities. A retention design must retain enough identity
information to prevent old pending effects being counted again after archiving.
Benchmark realistic histories before selecting a storage change; a higher bound
or a database alone does not provide the recovery experience.

**Acceptance:** capacity, corrupt/incompatible data and uncertain writes each have
an honest, actionable outcome; recovery survives interruption and retains the
existing idempotency guarantees. No silent history deletion.

### 2. Medium: Vocabulary can assess an answer with missing required artwork

[VocabularyScreen.kt](../../app/src/main/java/com/bellfamily/bastischool/ui/vocabulary/VocabularyScreen.kt#L86)
checks readiness and language but does not require the current question's images.
FIND picture buttons and NAME text choices remain enabled when `AnimalPicture`
shows “Picture unavailable right now.”
[VocabularyViewModel.action](../../app/src/main/java/com/bellfamily/bastischool/ui/vocabulary/VocabularyViewModel.kt#L126)
also lacks an artwork guard, so such a tap reaches real attempt/progress recording.
Failed decodes are cached for the owner's lifetime by
[VocabularyArtworkLoader](../../app/src/main/java/com/bellfamily/bastischool/ui/vocabulary/VocabularyArtworkLoader.kt#L15).

The existing [artwork screen test](../../app/src/androidTest/java/com/bellfamily/bastischool/ui/vocabulary/VocabularyArtworkScreenTest.kt#L122)
empties the image map and checks unchanged checkpoint bytes, but does not tap an
answer during that condition or assert that answers are disabled. The new
noun-number activity already has a stronger artwork-readiness boundary.

**Action:** gate required current-question images in both owner and UI, expose
explicit artwork retry, and leave Replay/Home usable. For FIND, every displayed
candidate must be present; for NAME, the target picture is essential. Add tests
showing missing/corrupt images cannot create attempts through touch or keyboard.

This is a source-confirmed error-path bug, not evidence that current bundled
pictures are broken: all 297 main-asset images passed fresh verification/decoding.
It was not reproduced in a newly launched device session during this review.

### 3. Medium: artwork dominates installation size; packaging has no measured budget

The current local **debug APK is 408.81 MiB**. Its compressed asset entries total
**378.28 MiB, 92.5%** of APK bytes. Main assets alone occupy **375.11 MiB** on disk.
These are debug/source measurements, not signed-release or installed-size claims.

| Main asset family | Files, including metadata | Source size |
| --- | ---: | ---: |
| SceneDescriptions | 332 | 193.17 MiB |
| Prepositions | 53 | 99.51 MiB |
| Animals | 44 | 27.37 MiB |
| VerbMotion | 79 | 23.22 MiB |
| Vocabulary | 13 | 10.30 MiB |
| Seasons | 4 | 8.90 MiB |
| Wilma | 11 | 7.68 MiB |

SceneDescriptions and Prepositions account for **78%** of main-asset bytes.
207 PNGs account for **350.03 MiB**. Most large scene PNGs are around 1448×1086;
Tell Me and Prepositions already decode sampled images rather than displaying all
source pixels at once. There is a credible delivery-size opportunity, but this
review does not claim an unmeasured compression saving or memory/performance fix.

**Action:** establish per-family/source/decode/package budgets, then pilot delivery
optimization on a small set of the largest scenes. Compare lossless compression
and reviewed delivery resolutions/formats at phone/tablet sizes. Preserve alpha,
countable objects, teaching details, authored relationships and stable IDs. Handle
asset-path/content-revision compatibility explicitly. Do not blanket-convert the
atlas library or regenerate artwork that already teaches clearly.

### 4. Medium: MainActivity centralises too many feature responsibilities

Main production code has **303 Kotlin files / 33,320 lines**.
[MainActivity.kt](../../app/src/main/java/com/bellfamily/bastischool/MainActivity.kt#L272)
is **1,537 lines** and initialises **43 native learning ViewModels** in `onCreate`
(lines 276–318), plus a separate celebration-art owner elsewhere. This exact
count corrects the independent agent's initial approximate count of 41.

Settings, routing, visibility, pause/resume and speech cancellation require repeated
cross-feature wiring. `configurePositions()` now coordinates many unrelated
features despite its name. The recent Compose method-size boundary is also a
practical reason to keep route rendering in smaller feature functions.

**Action:** extract a typed settings snapshot, small feature route renderers and
a testable visibility/lifecycle coordinator, one slice at a time. Evaluate lazy
owner creation while retaining ViewModel state and route-recreation behavior.
Keep distinct learning mechanics explicit; number construction, sequencing and
recognition do not need to be forced into one universal controller.

**Acceptance:** existing Home destination/framework recreation, Options origin,
language, background audio cancellation, old journals and completion deduplication
remain covered. File length and owner count alone do not prove slow startup.

### 5. Medium, measurement needed: a long tour can retain engines and artwork

Native speech allocation is correctly lazy. Once an owner has spoken, leaving
usually cancels its request without closing its engine
([AdditionAudio.kt](../../app/src/main/java/com/bellfamily/bastischool/learning/addition/AdditionAudio.kt#L12)).
[DefaultAudioController.close](../../app/src/main/java/com/bellfamily/bastischool/audio/DefaultAudioController.kt#L89)
releases the engine; representative owners invoke it from `onCleared`. Because
those owners are Activity-scoped, a sound-enabled tour can retain multiple
initialized engines and loaded artwork maps until Activity destruction.

The shared 8 MiB bitmap cache is not a global memory ceiling while owner maps
continue referencing images. Some loaders correctly retain just one scene; avoid
describing all image loading as unbounded.

**Action:** profile a realistic all-area tour on Fire and Samsung: retained heap,
bitmap totals, speech-service connections, cold entry and return latency. Then
bound idle resources where measurements justify it, preserving cancellation/token
ownership. This review found the lifetime pattern, not an observed OOM or leak.

### 6. Medium: CI is a focused gate, with major families outside the selection

The workflow explicitly selects **40 instrumentation class names**. There are
**164 Android test files containing `@Test`**; 124 file/class names are outside
that list. This file comparison is not a count of individual parameterised cases.
The current configured gate comprises 121 cases, not the whole application.
[Exact selection comparison](evidence/android-coverage.json).

Omissions include `HomeRouteTest`, `TellMeRouteTest`, `FollowRouteTest`,
`FollowTwoScreenTest`, `PrepositionsRouteTest` and many Months/Colours flows.
The lane uses API 35 x86_64; no scheduled rotating/full Android lane appears in
[the workflow](../../.github/workflows/build-apk.yml#L55).

**Action:** retain the fast PR/push gate, add a controlled family rotation or
scheduled wider lane, and publish its scope. Add lower-API coverage against
the declared minSdk where useful. Keep physical Fire/Samsung, actual TalkBack,
switch access and audible installed offline voices as distinct acceptance work.

### 7. Medium: local progress has no reinstall/device-replacement recovery

[AndroidProgressRepository](../../app/src/main/java/com/bellfamily/bastischool/learning/progress/android/AndroidProgressRepository.kt#L15)
and native journals use `noBackupFilesDir`. Manifest `allowBackup=true` does not
back up that data. This is deliberate; normal compatible upgrades and reinstall
or device loss are different cases.

**Action:** include local parent export/import in the recovery package, with schema
checks, conflict policy and interrupted-import tests. Make the actual data lifetime
clear. Do not infer cloud/device-backup coverage from the manifest flag.

### 8. Medium: documentation contains contradictory current-state statements

[README.md:357](../../README.md#L357) says current CI does not compile Android tests
or execute instrumentation. The current workflow does both. The next paragraph
still presents an October no-emulator checkpoint in the current quality section.
These contradict the present workflow and later handoffs.

The handoff is 4,954 lines; build notes 2,197; roadmap 2,333. Historical evidence is
valuable, but copying each task's history into several current specifications
makes the actual next task and validation scope harder to trust.

**Action:** keep one short current status/acceptance entry point, normative contracts
in specs, and dated evidence in reviews. Archive historical handoff blocks without
discarding the records; replace copied history with links. Correct the specific
README contradiction first. The review does not modify those files automatically.

## What can be trimmed

| Candidate | Decision and prerequisite |
| --- | --- |
| Three `Animals/reference/wave*_style_reference.png` files | **Good first packaging trim:** 3,395,574 source bytes, about 3.24 MiB. All three are actually inside the debug APK; no runtime Kotlin/JS/HTML/JSON reference was found. Preserve them in an authoring directory outside packaged main assets, then check build/assets/routes before publishing. |
| Shipped prompts, authoring READMEs and validation notes | Separate authoring sources from the deliverable. Prompts are about 56.7 KB; markdown/text about 126.6 KB. Small savings, useful boundary. Generated scene content references metadata path identities, so do not strip all JSON indiscriminately. |
| `.DS_Store` | Four local files total 32,784 bytes; already ignored by Git and absent from the inspected APK. Housekeeping only; do not claim APK savings. |
| Exact duplicate images | **None found.** Only three repeated README groups, reclaimable 2,751 bytes. Deduplicating imagery by filename or animal identity would remove useful poses/contexts. |
| Debug motion comparison art | The inspected debug APK includes a separate `assets/verb_motion` group (~3.83 MiB). Keep its debug/test role explicit; do not count it as demonstrated release bloat. Main `VerbMotion` assets serve real native and retained web consumers. |
| Historical evidence | Tracked `docs/` is ~401.80 MiB across 3,006 files. Plan future evidence retention/storage separately from runtime assets. Avoid casually deleting past failure records. Removing current files does not shrink already-published Git history. |
| Generated native/web verb adapters | Keep them generated from `content/verbs.json`; `tools/generate_verbs.py --check` protects freshness. They are two consumers of one authored source, not two manually maintained curricula to merge by hand. |
| Old content readers/journal support | Keep v1 noun-number and other supported revision readers until an explicit compatibility policy says otherwise. They preserve actual saved work. |

Names alone are not evidence of unused art: `WilmaContent.REFERENCE` explicitly
declares the full reference asset. A safe asset audit must trace loaders, generated
records, manifests and dynamic legacy paths as well as direct string literals.

## Legacy retirement

The remaining live web entries are **Numbers (`count`), Easy Maths (`math`) and
Mixed Adventure (`mixed`)**. Historical web verb sessions also retain compatibility.
The native Mixed Addition activity does not replace the cross-subject Mixed
Adventure. Native numbers/operations cover substantial ground, but identical
curriculum, settings, saved work and physical acceptance are not established by
similar activity names.

The legacy text/JS payload is small compared with the artwork. Retiring it mainly
reduces maintenance and duplicate learning/runtime paths; it is not the main APK
size intervention. Respect the existing
[per-route retirement gate](../../NATIVE_ARCHITECTURE_SPEC.md#legacy-removal-gate).

Suggested order: inventory exact remaining behavior and saved schemas; migrate one
bounded route with bilingual/audio/recovery parity; validate it; then remove only
its now-unreferenced implementation. Retire the shared WebView/bridge only when
every remaining route and dependency has passed. Keep the existing browser tests
until the behavior has equivalent native coverage and retirement is accepted.

## What should expand

The strongest product opportunity is to connect existing content with more
independent communication and daily use. There are already 37 live Home entries,
20 Maths entries, 53 verb lessons and 81 conversation scenes. The shared Vocabulary
set has 26 records, with ten count nouns consumed by One and Many/Say it first.

1. **Everyday vocabulary in useful families.** Continue the
   [small-pack vocabulary plan](../vocabulary-expansion-2026-12-18/VOCABULARY_PLAN.md):
   sock/coat/hat/glove, then body/home/food. Reuse shared records and art in hearing,
   finding, recall and a meaningful sentence. Move from “shoe” to “blue shoe” to
   “I put on my shoes,” then optional real-object use. Word count alone is not depth.
2. **Apply existing communication skills in more contexts.** Helpful phrases already
   exist in `SchoolSkillsContent`: help, repeat, understanding, a break and where
   to put something. Reuse them outside the classroom and add optional open-ended
   role play/model expansion. Recognising a fitting phrase does not establish
   spontaneous self-advocacy. Avoid building a second copy of this existing area.
3. **A small curated daily journey.** Use a few existing modules—communication,
   practical/manipulative Maths, then review—to reduce choosing among 37 entries.
   Start with explicit parent/child choices; retain easy stop/return. Broader
   progress-informed selection should follow trustworthy history/recovery rules.
4. **Parent visibility after history recovery.** A concise “what we practised” view
   can use existing events and support levels. Keep recognition, supported success
   and unscored speech separate; automatic expressive-language mastery is not
   established by tap logs.
5. **Observe before widening phonics or difficulty.** Written animal initials are
   not a completed phonics curriculum. Any phonics expansion needs independently
   authored EN/DE sound material. Use actual child/physical review to choose later
   sequencing and challenge levels rather than adding more similar cards.

## Recommended delivery sequence

| Slice | Concrete result | Proof before the next slice |
| --- | --- | --- |
| 1. Vocabulary artwork/retry guard | Required pictures gate assessment; explicit recovery; Replay/Home remain usable | Missing/corrupt/loading image tests show zero invalid attempts; both directions/languages and saved rounds pass |
| 2. Progress lifetime and recovery | Typed failures, parent local export/archive/import design, honest capacity handling | Boundaries, old origins, dedupe, interrupted recovery and uncertain writes covered |
| 3. Package and asset budget | Move proven authoring-only assets; pilot largest scene delivery optimisations | Measured APK deltas, image/semantic comparison and frozen-content compatibility |
| 4. Shell and validation maintenance | One bounded settings/lifecycle extraction; broader CI family rotation; correct current docs | Existing routes/recreation/audio behavior unchanged, clear gate inventory |
| 5. Connected vocabulary | Next small daily-life pack plus action/sentence reuse and optional real-world application | Useful words/images and EN/DE reviewed; child usability distinct from automated passes |

Physical/child acceptance can run alongside these slices using the existing
batched device plan. No estimate here assumes access to devices or treats a
successful emulator run as that acceptance.

## Evidence, visual review and limits

- [Complete machine inventory](evidence/inventory.json), [all main assets](evidence/assets.csv)
  and [paged original-image gallery](index.html).
- **297/297** main-asset raster images opened, verified and decoded with the pinned
  Pillow dependency; no image files were edited. APK ZIP CRC verification passed.
- The existing reviewed asset-hygiene scan covers **180/180** images in its declared
  families, all clean. It is a separator/sliver check, not a semantic art validator
  or a scan of all newer families. [Log](evidence/asset-hygiene.log).
- Fresh authoring/tooling tests: **57/57** passed. [Raw output](evidence/tooling-tests.txt).
- Fresh visual samples: woodland counting scene, crocodile UNDER scene, canonical
  crocodile, spring scene, School Skills break request, school book, Wilma Monday
  segment and Wash Hands soap. Their intended subjects/relationships are clear
  in the inspected originals. The four newly added vocabulary originals and eight
  app/fixture captures were also reviewed in the preceding unchanged-content
  checkpoint. These are representative inspections, not human sign-off of every
  prompt/object/count in all 297 images. Full all-image browsing is available in
  the gallery. No new contact sheets or synthetic screenshots were generated.
- The published vocabulary checkpoint supplies the unchanged runtime's prior
  773 JVM passes and 33 distinct scoped Android passes; those suites were not
  rerun merely for this review. Their exact scope remains in its dated evidence.
- Latest CI run 225: build and browser jobs passed; Android was still running at
  the recorded check. [Recorded jobs](evidence/github-ci-225.json). This report
  does not call an in-progress run green.
- Deeper code review covered storage, delivery, audio, shell lifecycle, artwork
  loading, Vocabulary/NounNumber and CI. The review is not a line-by-line proof
  of all 303 Kotlin files or a newly executed full-device interaction sweep.
  No new physical, audible voice, actual assistive-access, signed-upgrade,
  long-tour memory/performance or whole-curriculum semantic acceptance is claimed.

To reproduce the inventory: create an isolated environment with
`pip install -r scripts/requirements.txt`, run `python docs/senior-review-2026-12-18/inventory.py`,
then `python docs/senior-review-2026-12-18/gallery.py`. The inventory reads all main
assets, tracked-file sizes and the existing local debug APK; it writes only its
JSON/CSV/log outputs. The APK hash is recorded so a future build cannot silently
stand in for this measurement.
