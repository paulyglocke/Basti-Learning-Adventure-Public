# Content and Data Specification

## Memory Pairs starter content (2026-11-09)

Animal picture matching consumes the six shared Vocabulary animal IDs, bilingual
labels and canonical artwork mapping. Number matching consumes semantic numbers
1–5, with one numeral and one dot-group face per relationship. Exactly 2/3/4
unique relationships produce 4/6/8 unique card IDs; animal pictures intentionally
appear twice as the matching pair. Seeded generation shuffles positions; Play again
changes the selected relationship set and deck relative to its previous board.
No duplicated translated-word catalogue or label-equality correctness check.

Each mode/size has its own bounded checksummed journal preserving deck, phase,
first/second reveal, found mask, per-card exposures, per-pair attempts/support and
completion acknowledgement. A modelled pair creates exposure/Hint support, never
a fabricated correct selection. Board sizes are explicit and independent of the
global 5/10-question setting. Future relationship types must add reviewed content;
this starter does not implement word, phonics, habitat or bilingual pair variants.


## Role

This document owns canonical content identity, schema contracts and validation. [MASTER_PRODUCT_LEARNING_ROADMAP.md](MASTER_PRODUCT_LEARNING_ROADMAP.md) defines what to teach; [NATIVE_ARCHITECTURE_SPEC.md](NATIVE_ARCHITECTURE_SPEC.md) defines storage/runtime ownership. Progress meaning belongs to [PROGRESS_TRACKER_SPEC.md](PROGRESS_TRACKER_SPEC.md), speech policy to [VOICE_AUDIO_SPEC.md](VOICE_AUDIO_SPEC.md), and artwork rules to [ART_DIRECTION.md](ART_DIRECTION.md).

Presentation must derive from structured data. Do not independently hardcode a fact, picture arrangement, question, correct answer and feedback. The broader contracts below remain targets for incremental extraction from existing JavaScript arrays; the first native subset is described next. Start with the fields needed by the first migrated activity, not a general-purpose authoring platform.

## Shared native verb catalogue and concrete number bonds (2026-11-07)

`content/verbs.json` is the authored source for the 53 bilingual verb lessons,
42 animal labels, reviewed distractors, four teaching captions and 39 motion
atlas references. `tools/generate_verbs.py --check` prevents drift between typed
native records and the retained web adapter. Native logic uses semantic verb,
animal, task and skill IDs; frame placement is presentation metadata. Canonical
legacy order and distractors are retained for saved WEB questions. The explicit
`croc` alias resolves to `animal.crocodile`. Examples, meanings and translation
come from the same record in Explore and Animal Actions. Native 5/10 rounds use
unique lesson and target-animal IDs; no runtime label matching or generic fallback.

Build 5 and Build 10 define concrete part-whole construction separately from
choice-based Make 5. Starting amounts are 1–4 or 1–9; the remaining spaces accept
reversible additions. Seeded 5/10 rounds visit a complete starting-amount cycle
before necessary repeats and avoid adjacent repetition. Bilingual prompts, fixed
starting masks, checked totals, support and exact placement masks are validated
by the bounded level-specific journal. No existing activity revision or shared
checkpoint schema changes.

## Implemented native foundation (2026-09-22)

The pure Kotlin `learning/models` and `learning/content` packages now provide semantic `ContentId`/`AssetId`, `ContentLanguage`, required `LocalizedText`, separate display/speech `ContentText`, positive schema/revision `ContentVersion`, and immutable colour, weekday and season definitions. `CoreContent.repository()` creates a validated offline snapshot with seven colours, seven weekdays, four seasons and four local image references. No activity consumes it yet; legacy content/routes are unchanged.

`ContentRepository.find()` returns null for an unknown content ID; before/after queries reject unknown/non-weekday IDs. General enumeration is sorted by semantic ID, while `weekdays()` explicitly returns Monday–Sunday and `seasons()` Spring–Winter. Weekday previous/next derives cyclically from the validated sequence. Weekday colour references are supplementary metadata, never identity. Weekdays do not refer to Wilma artwork.

Season names (display and short name speech) are separate from `spokenDescription`, whose EN/DE values exactly reproduce the master roadmap narration. `illustration: AssetId` resolves to an asset-relative path under `Seasons/`; the committed language-neutral PNGs remain unchanged. Asset IDs remain stable when filenames change. Domain code does not load files or render images. A future screen may choose to play the description; this layer does not imply automatic long narration for quiz questions or infer a real-calendar date.

Construction rejects blank bilingual fields and malformed identifiers/versions/paths. Repository validation rejects duplicate content/asset IDs, incomplete or noncanonical weekday/season sets, invalid weekday ordering, missing/wrong-type colour references and unresolved image references. Returned lists and source-input snapshots are immutable. File presence/PNG signatures and exact season narration are checked in unit tests against the committed assets and fixed authored narration fixture; the pure validator checks references, not filesystem existence. Future platform loaders must handle asset-read failures.

This is schema 1 / content revision 1. Persist the version alongside future saved references; changes to authored meaning/order/assets require an explicit revision, and incompatible schema changes require a schema increment and a restoration/migration decision. IDs must not be recycled. Skill registries, vocabulary/grammar, scenes, tasks, phonics, verb lessons, generators and progress persistence remain separate follow-up work; this subset does not claim those validation gates are complete.

## Implemented Scene Description catalogue (2026-09-25)

`learning/scenedescription` is a small pure Kotlin boundary for the committed
SceneDescriptions pack, separate from the quiz-oriented `ContentRepository` (unchanged).
`SceneId` preserves authored IDs such as `scene.ocean.reef_actions.01`; the existing
ContentId grammar is not broadened to accommodate numeric final segments.
`SceneCategoryId` preserves root category IDs. Semantic image AssetIds derive from
scene IDs, independently of filenames, and reuse `LocalImageAsset` for local paths.

`BundledSceneDescriptions.repository()` supplies an immutable schema 1/revision 11
snapshot: `categories()` in root-manifest order, `scenes(category)` in category-manifest
order, `all()`, `find(sceneId)` and `image(sceneId)`. Unknown scene/image IDs return
null; unknown categories return an empty list. Records include approved status, wave,
source metadata path, authored title/purpose or learning focus, typed target-language
groups, examples and adult-support groups/expansion pairs where present. A source
review caution preserves the farm chicken-count limitation; it is not a child prompt.

`SceneText` and `SceneLines` retain explicit unavailable-language handling (null,
never fallback), but the approved production pack now requires complete EN/DE for
all present runtime text. The 54 Wave 2/3 records have authored German for titles,
purpose, target language and adult support; Wave 1's 27 bilingual records remain,
with its existing Farm review caution now bilingual too. Existing scalar/list fields
use the already-supported EN/DE forms, not a third metadata schema. Locale lists
remain separately authored lists, not forced positional translations. Learning-focus
keys are technical tags and are not translated. No absent examples or objectives are
invented. Teaching/reference data are **not** speech-ready ContentText or accepted-answer lists.

Content revision 2 records German completion and two verified Park .05 English
counting corrections (three → four visible yellow buckets). Revision 3 removes
ambiguous climbing/uphill claims from Park .07 and Mountains .07 in seven paired
EN/DE values; schema remains 1. All other existing English runtime text, IDs, asset
paths and manifest ordering are preserved by the original regression fingerprint
with explicitly asserted, documented wording exceptions. See SceneDescriptions/GERMAN_REVIEW.md for
exact counts, natural-language choices, source ambiguities and limited visual checks.
Content revision 4 records the physical-acceptance review: 23 scene records receive
paired EN/DE corrections grounded in the actual PNGs. The complete 81-scene decisions
and every normalized field change are in `docs/tellme-visual-qa/`. This includes explicit
purpose corrections where older animal-home metadata described an absent scene.
Park .09 remains unresolved (malformed seesaw and ambiguous waiting children); its
source/art are retained for owner replacement review, not newly accepted.
IDs, asset paths, order and schema remain unchanged; no quiz/session revision is involved. The owner subsequently replaced Park 9 artwork; its desktop review passes pending S24 acceptance (see the current visual audit).
Bilingual completeness does not establish visual-semantic correctness or independent
native-speaker acceptance. Visible-target graphs and visual audit/prompt/reference
material remain authoring-only; source review cautions are adult reference data.

Content revision 5 adds `tellMePrompts` bundles to all 81 approved scenes.
Each bundle explicitly pairs EN/DE prompt, starter, up to three helpful words and
a matching model, a short child-example utterance and parent guidance. Each current
scene has two distinct prompts. Their selected child/model pair and parent guidance
replace unrelated legacy grown-up support while that slot is shown. The typed boundary
also permits three slots or an uncurated reference fixture; legacy support lists
remain independently authored, preserved reference material. The generator and typed boundary
reject incomplete, duplicate or oversized bundles. The original English fingerprint
and physical-review ledger are preserved, with the new bundles separately asserted
in `docs/tellme-variety/CONTENT_CHANGES.json`. New German copy needs native-speaker
review; metadata validation is not linguistic or device acceptance.

Content revision 6 corrects two picture contradictions: Woodland .06 B describes the
fox inside its den rather than an unseen tail; Classroom .06 A asks about pictured
painting tools rather than moving a football already on a chair. Their complete
bilingual bundles, Woodland reference model/purpose and source visual notes are
updated. `docs/tellme-variety/EDITORIAL_CORRECTIONS.json` records the exact reference
changes so the original regression fingerprint remains protected. IDs, pictures,
order, two-slot rotation and open-ended participation contracts are unchanged.
Targeted desktop review does not establish native-speaker or device acceptance.

Content revision 11 adds third-question bundles to Ocean .03, Classroom .02 and
Zoo .08 as a bounded pilot. The other 78 scenes retain two bundles (165 bilingual
slots total). A/B bundles and all reference metadata are preserved. C invites an
imaginary event, sequencing after help-seeking or a prediction, with fully paired
EN/DE support. See `docs/tellme-variety/THIRD_QUESTION_PILOT.json` for exact bundles
and desktop picture evidence. Existing modulo rotation uses each scene's bundle
count: pilot A/B/C/A, others A/B/A. Activity lifetime/reset contracts remain intact;
no runtime/progress schema changes. At `466315c`, focused JVM/content and API 35
emulator route/layout/artwork suites pass. Independent German and physical S24/Fire
acceptance remain open; emulator evidence does not close those gates.

## Months v1 quizzes (2026-10-12)

Months uses the existing canonical `month.*` IDs and content repository 1.1. Find
Month and Before/Next are separate revision-1 activities with deterministic 5/10
rounds and the shared durable session/progress pipeline. Missing Month is
`activity.months.missing`, `skill.months.missing`, and
`context.months.year_order`: its 36 task definitions cover every canonical start
month and each of three gap positions in a cyclic three-month sequence. Question
plans freeze unique target months, choice order, language and support state; no
device date or activity-specific progress store is used. The mode owns a distinct
durable journal, and replay speaks the visible sequence without revealing the gap.
Activity revision 1/content 1.1 are unchanged from the earlier Months quizzes.
Between is separately identified as `activity.months.between`,
`skill.months.between`, `context.months.year_order` and its own
`months-between-session` journal. Each stable target is a middle-month identity;
the visible endpoints are its canonical previous/next months, so December and
January wrap correctly. Deterministic 5/10 rounds sample unique targets from the
twelve-month catalogue and use four unique nearby month choices with bilingual
endpoint-specific instruction and hint text. The frozen plan and shared durable
host retain question order, language, support, attempts and deduplicated progress.
It does not reuse or revise Missing Month task IDs, wording, journal or skill.
The introductory Build the Year activity is separately identified as
`activity.months.build_year.three`, revision 1/content 1.1, using the same canonical
month repository without duplicating month names. It builds one shuffled three-month
cyclic window, records ordered placement attempts as `skill.months.sequence` in
`context.months.year_order`, and persists to its own revisioned write-ahead journal.
Existing Months quiz activity IDs, progress identities and journals remain unchanged.
Four-month sequencing is implemented as a separately identified Level 2; six-/twelve-month sequencing, advanced Months↔Seasons generalisation, adaptive
progression and broader calendar generalisation remain deferred. Physical S24/Fire,
TalkBack and installed offline-voice checks for the new activities are **NOT RUN —
deferred by owner**.

### Build the Year — four-month Level 2 (2026-10-14)

Level 2 uses `activity.months.build_year.four`, revision 1, and the canonical month
repository. Each task is a four-month cyclic window identified by its starting month;
all twelve starts are valid, including October → January wraparound. Five- and ten-task
rounds use unique starts and deterministic shuffled placements that are not initially
solved. Its skill (`skill.months.sequence.four`) and `months-build-year-four-session`
journal are independent of the three-month Level 1 contract. Existing Level 1 IDs,
saved sessions, journals and progress retain their original interpretation. Six- and
twelve-month levels remain deferred.

## Interactive Seasons & Months Wheel (implemented, 2026-10-14)

The wheel uses the existing twelve `month.*` identities, bilingual month names and
`MonthDefinition.season` mapping. Its stationary supplied centre has Winter top-left,
Spring top-right, Summer bottom-right and Autumn bottom-left, following the same
meteorological Germany convention. The ring is native drawing, not authored raster
content. The separate `months-seasons-wheel-v1` checkpoint contains browsing/check
state only; it creates no new curriculum definition or shared progress event. No
historical Months or Seasons identity or content version changes.

### Seasonal weather exploration (Phase 2)

`MonthsWeatherContent` is the single source of plausible Germany/Central Europe
weather choices. These are educational examples, not forecasts or claims that a
month always has one weather type. The first choice is the default:

| Month | Default | Alternatives |
|---|---|---|
| January | Snow | Frost, clouds, rain |
| February | Frost | Snow, sunshine, rain |
| March | Wind | Light rain, clouds, sunshine |
| April | Rain | Sunshine, clouds, wind, light rain |
| May | Sunshine | Light rain, clouds, wind |
| June | Sunshine | Clouds, rain |
| July | Sunshine | Clouds, rain |
| August | Sunshine | Rain, clouds |
| September | Sunshine and clouds | Light rain, wind, clouds |
| October | Wind (with leaves) | Rain, clouds, sunshine |
| November | Rain | Clouds, frost, wind |
| December | Snow | Frost, rain, clouds |

English/German phrases, variability guidance and narration are typed `ContentText`.
Month and season names come from existing canonical definitions. Explore cycles
the curated choices; explicit weather Listen includes month, season, condition and
the reminder that weather can change. No new artwork, external weather service,
device-date logic or scored skill is introduced. Match exposes none of this aid.

## Months ↔ Seasons introductory matching (2026-10-12)

Use meteorological seasons for Germany and the Northern Hemisphere, independent of
device date or weather: Spring / Frühling = March, April, May; Summer / Sommer =
June, July, August; Autumn / Herbst = September, October, November; Winter / Winter
= December, January, February. December remains grouped with January and February.
This is a fixed instructional convention, not an astronomical-season or local-weather
calculation. Existing `MonthDefinition.season` references and canonical month/season
IDs remain the source of truth.

The introductory activity is `activity.months.seasons`, revision 1, with
`skill.months.season`, `context.months.season_mapping` and a dedicated
`months-seasons-session` durable journal. It samples unique month targets for
deterministic five- or ten-task sessions with balanced seasonal counts; sessions do
not repeat a target, and the full set remains reachable across seeds. Each prompt
retains the month identity while the four existing season IDs are the destinations.
It reuses the Core season catalogue for those choices and the canonical Months data
for mapping, without revising existing Months/Seasons activities or their IDs,
content version, journals or progress. The UI builds visible season groups and offers
the complete bilingual month map as optional teaching support. Shared session/audio/
progress delivery records retries and least support; restoration is silent. See
NATIVE_ARCHITECTURE_SPEC.md and PROGRESS_TRACKER_SPEC.md for state/progress ownership.

Content revision 10 aligns 121 short child examples across 73 scenes with their
unchanged questions and existing models. Examples now offer brief actions,
locations, features, feelings, reasons or pretend speech where appropriate.
Names and gestures remain accepted participation; examples are not answer keys.
Only `childExample` changes inside bundles. Questions, starters, words, models,
guidance, reference metadata, pictures and two-slot rotation are preserved.
`docs/tellme-variety/CHILD_EXAMPLE_CORRECTIONS.json` records all 81 prior bundles
and each exact example replacement, with identity/reference/artwork hashes.
No new visual or native-speaker acceptance is claimed by this model-based pass.

Content revision 9 improves 12 clue/story/language bundles across 11 scenes.
Clue models describe visible features or positions, with optional partner guessing.
Concrete imaginary openings and dialogue support short narratives; ideas are not
treated as pictured facts. Help-seeking stays conditional, and farm/jungle wording
is simpler in both languages. Ocean .08 B is now labelled properties rather than
naming; Woodland .09 B invites a story event rather than only a personal choice.
These are editorial labels, not runtime progress evidence. Exact before/after
bundles and preservation hashes are in
`docs/tellme-variety/CLUE_STORY_CORRECTIONS.json`. Other slots, reference metadata,
artwork, scene IDs and two-slot rotation are preserved.

Content revision 8 simplifies 17 spatial questions across 14 scenes, removing
abstract comparison wording and locations supplied in the child-facing question.
Optional adult guidance retains specific pictured references and accepts other
accurate locations. Park .06 support uses German “Kegel” for the pictured cones.
Other slots, reference metadata, artwork and rotation remain intact; see
`docs/tellme-variety/SPATIAL_PROMPT_CORRECTIONS.json` for exact changes.

Content revision 7 revises the second bundle in seven action/action pairs: Ocean .01,
Jungle .01, Woodland .02, Sky .01, Mountains .02, Classroom .01 and Zoo .02.
First-visit bundles remain unchanged. Alternatives invite prediction, pretend
dialogue, a possible reason, visible comparison, sequencing or creative expression,
with matching EN/DE support and optional child/adult expansions.
`docs/tellme-variety/QUESTION_VARIETY_CORRECTIONS.json` records exact before/after
bundles, preserved reference metadata, picture hashes and learning objectives.
These objectives are authoring judgments, not runtime skill results. Pictures,
identities, ordering and two-slot rotation remain unchanged; linguistic and device
acceptance are separate from the targeted desktop review.

The standard-library generator `scripts/generate_scene_descriptions.py` follows only
root/category manifests and approved metadata, validates IDs, schema/wave, canonical
PNG/metadata references and known teaching fields, then emits bundled Kotlin. It
rejects malformed/duplicate/missing references before writing output. `--check` verifies
the checked-in output; JVM source-fingerprint checks detect stale manifests/metadata.
The generator is not a runtime parser or a general CMS. Pure repository construction
also rejects duplicate IDs/assets, unresolved categories and invalid record fields.
No Android/Compose/filesystem dependency enters the domain model. Revisions must be
bumped when authored meaning/order changes before any future persisted consumer ships.

Tell Me UI, asset decoding, independent language/visual acceptance, sessions, audio mapping, progress,
speech input and automatic answer evaluation are not implemented by this catalogue.

## Identity and versioning

Use stable, language-independent semantic IDs, for example `animal.crocodile`, `animal.mosasaurus`, `verb.slither`, `colour.red` and `skill.spatial.under`. IDs must not depend on display spelling, translation, list position or asset filename. Content IDs and skill IDs are different: `colour.red` is content, while recognising red may reference `skill.colours.red`.

The shorter skill names in GAME_DESIGN_SPEC.md and PROGRESS_TRACKER_SPEC.md are conceptual examples. The native registry uses the `skill.` prefix and explicitly maps aliases such as `spatial.under` to `skill.spatial.under`. Likewise, decide one canonical ID for synonymous names such as beside/next_to. Never create duplicate progress records by silently treating aliases as new skills.

Keep definition IDs distinct from scene-instance IDs and generated task-instance IDs. Include content-pack/schema versions in persisted references where changes affect replay or interpretation. Renames require an explicit alias/migration; never recycle an old ID for another meaning.

## Core records

These are conceptual data types, not fixed Kotlin constructors. Prefer small immutable records and typed enums/IDs over unrelated string maps.

| Type | Minimum responsibility / fields |
| --- | --- |
| `LocalizedText` | Authored English and German display text for one semantic item. Required locales must be nonempty; missing German must not silently fall back to English. |
| Speech text | Paired localized speech text, separate from decorated display text, following VOICE_AUDIO_SPEC.md. Plain strings may explicitly supply both roles. Optional language-specific pronunciation override reference. Accessibility labels are authored separately where their purpose differs. |
| `VocabularyItem` | ID, bilingual names, speech, illustration asset ID, short explanation/example, category/tags, difficulty, skill references and grammar metadata when needed. |
| `Animal` | ID linked to vocabulary, classification/habitat references, action IDs, fact/measurement references and custom asset IDs. Fictional creatures must be marked as such; do not give dragon fantasy facts scientific status. |
| `Verb` / `Action` | Stable ID, bilingual forms, explanation/example/try-it prompt, eligible subject IDs, skill references and semantic animation/asset reference. A quiz action must resolve to a lesson; avoid string matching on English labels. |
| `SkillDefinition` | ID, bilingual parent label, domain, prerequisites and context expectations. Mastery/support/recency rules remain in PROGRESS_TRACKER_SPEC.md. |
| `SceneObject` | Reusable object definition: ID, object type, content reference, asset ID and semantic label reference. |
| `SceneItem` | Unique instance ID, object-definition ID, attributes such as colour/size/count and semantic placement/relations. Rendering coordinates do not replace relation meaning. |
| `Question` / `Task` | Definition and instance IDs, task kind, skill IDs, language/content version, scene, instruction/feedback template references, ordered choices or valid actions, accepted answer rule, hints, context IDs and difficulty. |
| `Fact` | ID, subject, typed predicate/value or reviewed assertion, qualifiers/context, optional provenance note and localized explanation template. |
| `Measurement` | Numeric value or bounded range, unit, metric, subject/context, approximation/uncertainty when applicable. |
| `ComparisonData` | Subject IDs, metric, measurement references, comparison context and tie/uncertainty policy; no independent answer string. |
| Difficulty metadata | Skill-specific constraints such as number range, instruction steps, option count or distractor similarity, plus prerequisites/tags. Do not equate speed with ability. |
| Content pack | ID/version, purpose, member IDs, prerequisites, age/learning scope and asset dependencies. Packs reference shared records instead of cloning them. |

A task kind can be choice, sequence, placement, matching or open-ended communication. Do not force game state machines or speaking prompts into a single correct-answer quiz schema. Open-ended tasks use participation/parent observation where appropriate, not automatic pronunciation scoring.

## Weekday/calendar content

Use stable language-independent weekday IDs:

| ID | English | German | Wilma cue |
| --- | --- | --- | --- |
| `day.monday` | Monday | Montag | green |
| `day.tuesday` | Tuesday | Dienstag | red |
| `day.wednesday` | Wednesday | Mittwoch | yellow |
| `day.thursday` | Thursday | Donnerstag | blue |
| `day.friday` | Friday | Freitag | purple |
| `day.saturday` | Saturday | Samstag | orange |
| `day.sunday` | Sunday | Sonntag | pink |

The order above is canonical and cyclic. Before/after and yesterday/tomorrow tasks should derive from that ordered data rather than hardcoding language strings into question logic.

Wilma is a presentation model over this data, not the identity of a weekday. Her head and tail are decorative; exactly seven body segments correspond to the seven weekday IDs in canonical order. Current source artwork lives under `app/src/main/assets/Wilma/`. Do not encode English/German text into those images.

The Kita-aligned colour is a familiar retrieval cue, but colour must not be the only carrier of meaning. Presentation and accessibility should also expose segment position, localized visible text and spoken day name. A future content model may store the cue as a typed colour reference, but code must not infer that every green object means Monday.

For real-calendar prompts such as “today”, “yesterday” and “tomorrow”, derive the date/day from the relevant local calendar context. For simulated practice tasks, explicitly establish the pretend/current day in the task state so the answer is deterministic.

## Bilingual and speech authoring

English and German share semantic IDs and task meaning, but phrasing is authored separately where grammar matters. Store German noun gender, singular/plural forms, articles and required case forms when templates need them; verbs may need reviewed inflections. Metadata is not permission to mechanically generate complex German feedback. Use reviewed whole sentences or constrained templates with validated forms.

Keep letter names, phonemes and initial-letter tasks distinct. Match uppercase/lowercase display unless case matching is the learning objective. Authors must review misleading initial sounds/clusters; TTS letter names are not automatically phonics instruction.

Generated narration uses deliberate semantic wording for numbers, operators and relations. Decorative emoji, stars or UI glyphs do not become speech content. The final speech boundary still sanitizes defensively as specified in VOICE_AUDIO_SPEC.md. Asset IDs resolve to local custom artwork; temporary migration placeholders must be explicit. Asset formats/style remain solely in ART_DIRECTION.md.

Phonics content is language-specific even when the underlying vocabulary item is shared. English S → snake does not imply German S → Schlange is an equivalent simple /s/ lesson. Keep letter names, graphemes, phonemes and initial-sound tasks distinct, use separate reviewed phonics packs where needed, and reject misleading clusters/examples. Reviewed recorded phoneme clips may be preferable to ordinary TTS for isolated sounds.

## Facts and comparisons

Fact values live once in data. Renderers and bilingual sentence templates derive their values and answers from those records; do not copy numeric facts into question strings. A reviewed verbal assertion can be stored as a fact, but numeric/comparison logic requires typed values.

Measurements require explicit units and compatible dimensions. Normalize compatible units before comparing; never compare mass to length. Include relevant context such as adult/juvenile, typical/maximum, environment or estimated extinct-animal range. Overlapping ranges or equal values must not produce an unjustified unique answer.

Superlatives such as fastest/heaviest require a defined metric, comparison group and context. Avoid vague “most dangerous” claims. A provenance note may include source title/reference, review date and uncertainty; it is authoring metadata, not a runtime network dependency. Review surprising or changing facts before shipping, and simplify language without inventing certainty.

## One task, one scene meaning

The question, visual, spoken instruction, ordered answer choices and feedback must all derive from the same task/scene model. Localized templates consume that model; they do not create competing facts.

For example, an `under` task binds a crocodile instance, a table instance and their relation. The renderer places the crocodile under that table; the answer rule accepts under; EN/DE speech and feedback name that same animal and table. A between task requires two reference instances. Spoken choices, when enumerated, must match the actual displayed options and order.

Persist or retain the generated task while answering. A recomposition, Replay or hint must not resample the scene/choices. Derive feedback from the selected action and expected relation, not a generic hardcoded rock sentence. Context IDs describe meaningful learning variation (objects/setting), not random coordinates; progress can then measure generalisation.

Content generation should deliberately vary contexts—for example interest-led dinosaur egg under tree followed by pencil under book, shoe under chair and crocodile under bridge—so mastery cannot arise from memorising one recurring picture pairing.

## Validation contract

Automate structural validation and generator invariants under [TESTING_QA_SPEC.md](TESTING_QA_SPEC.md):

- Unique canonical IDs; all content, skill, prerequisite, scene, template and asset references resolve. Detect prerequisite cycles where they would make content unreachable.
- Required bilingual display/speech fields and relevant German grammar forms exist; templates bind valid arguments. Preserve umlauts/ß and meaningful punctuation.
- Scene instance IDs are unique; relations have valid participants/cardinality; referenced objects can be rendered and interacted with.
- Every generated closed task is solvable, with its accepted answer/action available. Choice IDs are unique; duplicate or contradictory options are rejected. If several answers are plausible, accept them explicitly or disambiguate the task.
- Numeric facts are finite and plausible for their defined constraints; units and comparison contexts are compatible; ties/unknown values cannot masquerade as unique correct answers.
- Difficulty constraints and pack prerequisites are satisfied. Generation has bounded failure behavior with useful authoring diagnostics.
- Every quiz verb has its intended lesson; custom assets and speech references exist locally.

Human review remains required for age appropriateness, factual credibility, natural German/English, clear phonics and whether artwork actually teaches the intended concept. A valid schema alone does not make learning content correct.

## Native Prepositions artwork/content expansion (2026-09-26)

`PrepositionsContent` supplies an activity-local `ContentRepository` using the shared
PrepositionDefinition/ContentId/ContentText contracts. Following the 2026-10-07 wording
review, new rounds use **activity revision 3, content schema 1 / revision 3 (1.3)**.
Thirteen `position.*` choices are on, under, behind,
next_to, in, between, above, below, inside, outside, in_front_of, near and far_from;
`skill.spatial.*` uses the same suffixes. Legacy nextTo remains the same next_to concept.

`PrepositionsArtwork` is an explicit typed catalogue of exactly **52 scenes**, matching
art manifest revision 3 under `Prepositions/metadata/`. It is not an unrestricted Cartesian
product: snake/dinosaur/dragon/crocodile serve the six original relations plus in_front_of,
near/far_from; bird/bee/butterfly/dragon serve above/below; fish/turtle/octopus/seahorse
serve inside/outside. Stable scene/task IDs retain `scene.prepositions.<animal>.<relation>`
and `task.prepositions.<animal>.<relation>`. Each scene maps to one local PNG through a
semantic AssetId and an explicit path, never localized text. All 52 references, manifest
membership/order, actual manifest dimensions and committed hashes are tested. Reviewed
scene PNGs must decode as RGB/RGBA, be at least 1280×960, and remain within ±5% of
4:3 (inclusive). The 2026-09-28 extraction-edge cleanup replaces exact 1448×1086
validation with this narrow contract; retained pixels are not resampled or padded.
Image dimensions/hashes are presentation validation only, never task/checkpoint identity.

The relation owns its bilingual label/phrase and reference: rock, table, box, two rocks,
cloud or cave. German subjects/articles and phrases are authored separately. BELOW now
uses dative “unter” and INSIDE uses “in”; distinct semantic IDs need not have unique
German vocabulary globally. IN teaches box/container containment and INSIDE cave/place
interior. OUTSIDE retains “außerhalb der Höhle” rather than collapse into foreground
direction. The internal [visual contract and 52-scene audit](PREPOSITIONS_CONTENT_AUDIT.md)
records the six cave fixes and ten subsequent borderline replacements resolved on
2026-10-08, with all 52 scenes source-reviewed as CLEAR and original observations retained;
mapping validity is not visual acceptance.
The live renderer fits the complete reviewed image inside a 4:3 frame; the original
six-relation PositionGeometry utility is historical regression evidence only, no longer the runtime renderer.

In revision 3, seeded five/ten-question rounds selected distinct scenes, included the
correct answer in four distinct choices and narrated that exact ordered list. One concrete contrast was preferred
(e.g. behind/in front of, near/far from). Competing pairs in/inside, under/below, on/above
and next_to/near are excluded throughout a new question's choices. On cave references,
outside/in_front_of are additionally incompatible. Useful opposites remain available.
Both languages' labels were unique within a question. Guided Listen retained question,
answer stem and four full scene-specific answer phrases in displayed order.

Revision-1/content-1.1 checkpoints restore their exact original tasks, choices, wording,
versions and state against the original six-relation/24-scene contract. They are neither
regenerated nor expanded mid-round; old pending progress is delivered with its original
identity/version. Revision-2/content-1.2 and revision-3/content-1.3 active and completed checkpoints likewise retain
exact saved content and state against their frozen wording (including old BELOW), with
revision-aware display/audio phrases. Later compatibility rules do
not retrospectively reject old rounds. Unsupported or malformed journals remain intact.
Shared checkpoint/journal schemas stay 1; Prepositions supplies an explicit compatible
restore function to DurableSessionHost, whose other consumers retain strict current-version
restoration. New pictures do not fabricate prior learning history or demonstrate mastery.

### Two-choice Prepositions rounds (2026-11-02)

New rounds use activity revision 4/content 1.4. Every question presents exactly two
choices: the scene's correct relation and one explicitly authored clear spatial contrast
(for example, on/under, above/below, behind/in front of, inside/outside, near/far from).
Between contrasts with far from the two rocks. Choice order remains seeded. The prompt
and guided Replay name the two full scene-specific alternatives; individual Listen,
answer evaluation, retries and progress semantics are unchanged. This is a simpler
recognition choice informed by owner feedback from Basti; it does not add another level
or claim evidence of broader child testing. Revision-1, -2 and -3 rounds retain their
original four choices, exact copy and checkpoint identity. Play Again from an older
completed round starts revision 4. The durable journal path/schema, task/answer IDs,
skill IDs and progress identities remain unchanged.

## Native Wilma weekday presentation (2026-09-22)

`WilmaContent` consumes the unchanged CoreContent weekday IDs, names, colour references and cyclic previous/next operations. It maps each canonical weekday to its committed `Wilma/day_segment_<day>_<colour>.png`; head, tail and full-reference paths have no weekday ContentId and cannot become answers. PNG paths/presence and exact bilingual mapping are tested. Labels remain rendered text; no PNG is changed.

Find Day and Before/After tasks have separate authored EN/DE templates and `task.wilma.<find|before|after>.<anchor>` IDs. Answers derive from the weekday cycle. Question choice order remains canonical to preserve Wilma’s physical sequence; seeded generation varies questions, not body order. Recognition uses `skill.weekdays.recognise.<day>`, relations use `skill.weekdays.before/after`, and context is honestly `context.weekdays.wilma`, not seven invented generalisation contexts. Activity revision 1 validates restored task wording/answers against current authoring.

Ordering uses seven positions, `task.wilma.order.<day>`, `skill.weekdays.sequence` and `context.weekdays.wilma_order`. Its actual scrambled candidate sequence is persisted, with canonical correct placements. This is an activity-specific sequence task rather than a five/ten quiz round. Explore produces no attempt records. Today/Yesterday/Tomorrow remains follow-up requiring an explicit anchor; this implementation never reads a device date to choose a weekday.


## Native Vocabulary starter slice (2026-09-22)

`VocabularyDefinition` adds canonical ID, bilingual `ContentText`, a required semantic category reference, separately authored find prompt and short example, and an explicit `TemporaryAnimalVisual`. `VocabularyCategory` supplies bilingual category text. `VocabularyPack` validates duplicate/missing category references, unique items, required bilingual fields and a minimum four-item candidate pool. A visual has a checked semantic mapping, not a filename used as identity. The original migration field remains in the pure model; the native screen no longer renders its glyph. `ui/vocabulary/VocabularyArtwork` maps the six semantic IDs explicitly to the existing canonical animal PNGs outside the quiz repository.

The first six records reuse the legacy Letters/animal vocabulary: `animal.dinosaur` (Dinosaur / Dinosaurier), `animal.snake` (Snake / Schlange), `animal.whale` (Whale / Wal), `animal.horse` (Horse / Pferd), `animal.crocodile` (Crocodile / Krokodil) and `animal.fish` (Fish / Fisch). All reference `category.animals`. Legacy `croc` maps conceptually to `animal.crocodile`; legacy arrays and routes are not rewritten. All six now use committed language-neutral illustrations in Explore, FIND and NAME. No image is renamed or regenerated; physical recognition/clarity acceptance remains separate.

The pack is schema 1 / revision 1, independent of CoreContent's calendar version. `activity.vocabulary.find` and `activity.vocabulary.name` each use activity revision 1. Question/skill IDs distinguish `word_to_picture` and `picture_to_word`, with the animal identity as the final component. The historical context ID `context.vocabulary.temporary_animal_visual` is retained for exact checkpoint/progress compatibility despite the presentation replacement. Authored tasks, wording, order, semantic meanings and serialized fields are unchanged; the UI-only asset binding does not revise the quiz pack or invalidate accepted rounds. This does not claim new generalisation evidence from an artwork upgrade. Category metadata does not imply a category quiz or a general animal ontology.

A finite seeded six-item cycle supplies five/ten tasks and four unique animal choices including the answer exactly once. Saved tasks contain their actual order; restore validates authored text/semantic mapping rather than regenerating from a seed. English/German prompts (including German articles) are authored separately. Examples model short animal/action sentences; Explore invites an unscored sentence of the child's own. No runtime translation, phoneme claim, automatic speech scoring or broad curriculum expansion is introduced.


### Seasons cycle task content (2026-09-23)

`SeasonIds.next/previous` derive cyclic neighbors from the existing explicit Spring–Summer–Autumn–Winter order, rejecting unknown IDs. `SeasonsCycle` authors NEXT/BEFORE prompts and feedback independently in EN/DE, preserving canonical names, narration and PNG references. Four candidates per direction guarantee every boundary is visited before repetition in a five/ten-question round. Choice order is seeded and frozen. The three distractors are the anchor itself (recognition instead of relation), the reverse neighbor (direction confusion), and the opposite season (skipping a step); no unrelated content substitutes for a season.

Build the Year uses `activity.seasons.order`, `task.seasons.order.<season>`, `skill.seasons.sequence` and `context.seasons.year_order`. Its introduction explicitly chooses Spring as the start of this display of a cycle, and its completion reiterates Winter → Spring. Relation skills are `skill.seasons.next/before` with `context.seasons.year_cycle`. No new weather/holiday stereotypes, missing-season or clue-matching content is added. The consolidated roadmap delegates exact authored narration to canonical content; all eight original spoken descriptions remain locked by an exact regression fixture.

## Follow one-step selection correction (2026-09-29)

Follow's six-object authored catalogue and all wording/IDs/assets are unchanged. New
rounds use activity revision 3/content 1.3 because seeded generation now excludes the
immediately previous target during selection from the balanced 60-candidate catalogue.
Each task still presents four distinct objects in seeded order. Older revision-1/2
plans restore unchanged; the no-repeat rule applies to newly generated rounds, not
retrospective mutation of saved tasks. See NATIVE_ARCHITECTURE_SPEC.md.

### Introductory Follow levels (2026-10-14)

New Level 1 rounds are activity revision 4/content 1.4. The same six canonical
animal IDs and PNGs remain; German one-step prompts now use each animal's authored
accusative object phrase (for example `den Dinosaurier`, `den Fisch`, `den Wal`).
Revision 1–3 saved plans restore their original prompt and task meaning exactly.
No colour/adjective prompt is claimed by this starter level.

Level 2 uses a separate revision-1 activity and the same six assets. Each task is
an ordered pair of **distinct** animal IDs with four distinct pictured choices and
the stable definition `task.follow.order.<first>.<second>`. The complete EN/DE
instruction uses the validated animal names and German accusative phrases; both
targets are spoken together, never issued as separate questions. Two curated
touch/choose templates vary by first animal without unconstrained grammar. Seeded 5/10
rounds balance first targets, avoid duplicate ordered pairs and consecutive first
targets, and exclude the pictured dinosaur→horse demonstration pair. Choices and
task order are frozen in the checkpoint. No network or device-date content is used.

## Colour Sort starter content (2026-09-29)

`activity.colours.sort`, revision 1/content 1.1, uses `rule.sort.colour`, canonical
`colour.red` / `colour.blue` from CoreContent, and four explicit items:
`object.colours.red_ball`, `blue_ball`, `red_block`, `blue_block` (same prefix).
Each colour has a ball and block, so shape does not identify the correct group. Both
colours are intentionally highly distinguishable; no existing artwork is recoloured.
Native primitive tokens are authored representations for this bounded mechanic.

EN: red ball, blue ball, red block, blue block. DE: roter Ball, blauer Ball, roter
Baustein, blauer Baustein. Instruction: “Sort by colour. Tap an object, then its colour
group.” / “Sortiere nach Farben. Tippe auf ein Ding und dann auf die passende Farbgruppe.”
Wrong placement: “Look at its colour. Try another group.” / “Schau dir die Farbe an.
Probiere eine andere Gruppe.” Optional Help names the selected item's colour group;
completion: “You sorted all the objects!” / “Du hast alle Dinge sortiert!”

Four items form one complete set (independent of the quiz round-length setting). Only
tray order is seeded; category order/membership are stable and the saved order is restored
without generation. Item ordinals in the authored list provide stable attempt IDs even
when tray order differs. Evidence uses `skill.colours.sort` and
`context.colours.balls_blocks`, with actual attempted category, attempts/retries and
SupportUse. Replay before selection records support for remaining items; after selection
it records support only for that item. Help records a hint only for the selected item.
Neither control submits an attempt or emits progress itself. No mastery claim is made.

## Animal Groups starter content

`activity.discover.animal_groups`, revision 1/content 1.1: rule `rule.sort.animal_habitat`,
category IDs `habitat.water` and `habitat.land`. Exactly `animal.whale` / `animal.dolphin`
belong to Water; `animal.horse` / `animal.rabbit` belong to Land. The canonical assets
are explicitly bound to `Animals/canonical/{whale,dolphin,horse,rabbit}.png`; no display
string determines a path. Whale/Horse names reuse Vocabulary's authored text. Dolphin /
Delfin and Rabbit / Kaninchen are explicit bilingual additions in this consumer.

Instruction: “Put each animal in the right group.” / “Ordne jedes Tier der richtigen
Gruppe zu.” Labels: Water/Wasser, Land/Land. Optional Help: “The whale/dolphin lives in
water.” / “Der Wal/Delfin lebt im Wasser.”; “The horse/rabbit lives on land.” /
“Das Pferd/Kaninchen lebt an Land.” These four unambiguous examples do not establish a
universal water/land taxonomy; mixed-habitat animals are intentionally excluded.

Evidence uses `skill.discover.animal_habitat`, `context.discover.water_land` and
`task.discover.animal_groups.<animal>`. The shared sorting support/attempt contract is
unchanged: no progress for opening/Replay/Help; placements create evidence; completion
requires all four. No Vocabulary mastery or real-world generalisation is inferred.

## Wash Hands four-step sequence (2026-09-30)

`activity.practical.wash_hands`, revision 1/content 1.1, uses exactly these authored IDs
under `step.wash_hands` in target order:

| Suffix | EN | DE |
| --- | --- | --- |
| water_on | Turn on the water | Wasser anmachen |
| wet | Wet your hands | Hände nass machen |
| soap | Wash with soap | Mit Seife waschen |
| rinse | Rinse your hands | Hände abspülen |

This is a bounded ordering exercise, not a complete hygiene routine/instruction programme.
No additional steps/artwork are authored. Listen uses the exact selected step's bilingual
ContentText; no correct-order numbering appears on available cards. The seed only controls
the stored presentation. Help says “Check step N.” / “Schau dir Schritt N an.” for the first
mismatching/missing position. It neither supplies the answer nor rearranges the sequence.

Only explicit Check creates evidence: one AttemptEvent for each of the four evaluated
positions, with actual submitted item, correctness, shared Check attempt count and current
sequence-level SupportUse. Definition IDs `task.wash_hands.position_1` through `_4`, skill
`skill.practical.sequence`, context `context.practical.wash_hands`. All-correct Check also
creates the existing four-task CompletionEvent; earlier supported/incorrect checks remain
distinguishable. Editing, removal and per-step Listen emit nothing. Instruction Replay
records replay support; Hint records hint support. Step Listen is normal audio-first content
access and does not lower independence. No score or mastery claim is displayed.

## Pattern Builder content (2026-11-10)

AB, AAB and ABC are explicit semantic rules, not translated-string or colour
comparisons. Animals consume the six shared Vocabulary IDs/labels/artwork. Typed
shape.circle, shape.square and shape.triangle symbols own bilingual labels and
native shape presentation. Each task freezes a two-cycle example, a shuffled
reusable palette and one-cycle extension target. Repetition within the pattern
is intentional; the given example is immutable and is never a removable piece.

Seeded 5/10 rounds alternate animal/shape contexts, have unique task identities
and unique unordered animal combinations within a round. Play again changes the
plan and avoids repeating the preceding final task immediately. Exact frozen
plans, placements, checked answers, per-task support and pending progress are
bounded/checksummed in three journals. Round-setting changes affect the next new
round, while existing saved rounds keep their length. Content revision and activity
revision remain local to this new curriculum; old session formats are untouched.

## Relative quantity content (2026-11-11)

`ChangeConfig` combines MORE/LESS with explicit limits 5/10; task meaning is the
starting count, operation and canonical animal ID, independent of labels/positions.
MORE starts at 0 until the limit; LESS starts at 1 through the limit. Expected
quantity derives as start ± 1. Zero is `number.zero` and an explicitly empty group;
semantic number IDs reuse NumberBonds and animal labels/art reuse Vocabulary.

Seeded 5/10 plans complete starting-amount cycles before necessary repeats, balance
amount frequency, prohibit adjacent equal starts/animals and never repeat an exact
start/animal task in the round. New rounds change their plan and avoid repeating
the preceding final start/animal immediately. Four checksummed journals freeze tasks,
current mask, bounded undo history, last checked quantities/support and pending
progress. No older activity revisions or shared checkpoint schemas change.


## Number Stories (2026-11-16)

StoryTask freezes starting quantity, change amount and semantic scene. Scene
records reference existing `animal.dinosaur` / `food.apple` IDs, canonical bilingual
singulars and reviewed plurals. Narration, reference, checked target, equation and
progress evidence derive from those facts. Starts are positive; changes are 1–5;
results stay within the selected 5/10 limit, including zero for taking away.
Seeded rounds contain unique arithmetic facts, alternate settings, avoid adjacent
repeated answers, contain multi-object changes and cover the top addition boundary
or a zero remainder. Play again avoids the previous boundary fact/result/setting.
Four v1 journals preserve exact work, Undo, checked counts, support and pending
evidence. No old catalogue/session revision changes.

Implementation and validation: [Number Stories review](docs/number-stories-2026-11-16/README.md).

## Same Amount (2026-11-20)

ConservationTask freezes Before count, SAME/FEWER/MORE relation, canonical object ID and the initial Now mask. Now count derives from those facts, with changes restricted to 0/−1/+1 and counts bounded by 5/10 including zero. Deterministic 5/10 rounds contain 3/6 unchanged trials and 1/2 of each actual change, alternate dinosaur/apple contexts and use unique count/relation/object facts. Seeded placements differ from the compact reference. Independent CNS1 v1 journals retain the complete task plan; restoration never regenerates it.

Implementation and current verification: [Same Amount review](docs/same-amount-2026-11-20/README.md).


## Longer / Shorter (2026-11-23)

Direct-comparison tasks freeze A/B lengths of 2..6 internal drawing units (unequal lengths differ by at least two), distinct initial offsets 1..3 and one of four palette rotations. Both rows always share the same scale; no real-world centimetres or animal measurements are implied. Seeded 5/10 rounds balance all three relations within one task, without repeated ordered length pairs; new rounds avoid the prior first/final pair at the opening. LNC1 schema1/content1.1 stores the complete task plan. Stable relation IDs are length.shorter/length.same/length.longer.

Implementation and verification: [Length comparison review](docs/length-comparison-2026-11-23/README.md).


## Order by Length (2026-11-25)

LengthOrderTask freezes three distinct A/B/C lengths from 2..8 drawing units, each adjacent sorted gap at least two, an initially unsorted presentation and a palette rotation. Five-task rounds use five distinct unordered triples; ten-task rounds use all ten possible triples. ID assignment, tray order and colour vary independently. A new opening avoids the previous first/final assigned length triple. LNO1 stores the entire frozen plan; restore does not regenerate it. No physical units, ruler marks or animal-size facts are implied.

Implementation and local validation: [Order by Length review](docs/length-order-2026-11-25/README.md).


## Everyday noun-number starter — 2026-12-17

NounNumberWord references existing canonical `food.banana`, `food.apple`,
`food.orange`, `school.book`, `school.pencil`, and `school.bag` records and artwork.
One/two/three phrases are explicitly authored in EN/DE, including ein/eine and
Äpfel/Bücher/Rucksäcke; no English suffix rule is applied to German. NounNumberGroup
records use stable `noun_number.<vocabulary-id>.one/two/three` IDs, a source
vocabulary reference, count and ContentText. The separate content repository is
schema 1/revision 1; no existing vocabulary/session identity changes. Practice
choices contrast one with two/three of the same item. Five/ten-task frozen rounds
balance singular/plural targets and correct-side placement, without duplicate
target facts. Saved questions are validated against authored content.
[Review](docs/noun-number-2026-12-17/README.md).


Say it first reuses these exact noun-number records and illustrations. Its neutral
EN/DE invitation and unscored phase/reveal state add no assessed question, lexical
form or content-repository revision. [Recall-mode review](docs/noun-say-2026-12-17/README.md).

### Everyday vocabulary expansion — 2026-12-18

`category.everyday` adds four canonical records: `home.box` (Box/Schachtel;
cardboard box), `home.brush` (Brush/Bürste; hairbrush), `clothing.shoe` and
`body.tooth`. Each owns authored bilingual labels, find prompts, meaningful
sentence examples and a single-object offline illustration. Vocabulary Explore,
Find and Name reuse the pack. New assessed identities are
`activity.vocabulary.everyday.find/name`, revision 1/content 1.1, with distinct
word-to-picture/picture-to-word skills and `context.vocabulary.everyday_visual`.
Four-item cycles cover all words before repeating; task variants distinguish
repeated targets in 5/10 rounds. Existing animal/classroom/food packs are unchanged.

One and Many new rounds use activity revision 2/content 1.2 with ten shared nouns,
thirty explicit count phrases, balanced singular/plural targets and answer sides.
Five questions use two new/three starter nouns; ten meet each noun once. Existing
v1/content-1.1 frozen rounds restore against the original eighteen-group repository,
with exact tasks, wording, support, answers and progress origins. They continue as
v1; only Play again starts v2. Journal/checkpoint wire schemas remain unchanged.
The v1 reader rejects new-word IDs or altered old authored questions. Learn and
Say it first browse all ten words; sentence listening remains unscored.
[Content, vocabulary plan and verification](docs/vocabulary-expansion-2026-12-18/README.md).


### School-bag journey — 2026-12-20

`SchoolStartContent` references the existing `school.bag/book/pencil/paper` canonical
records and original art. It authors separate bilingual sentence models and adult-led
real-object invitations. Paper uses “a sheet of paper” / “ein Blatt Papier”; no new
count-noun form or assessed bank is introduced. Pack key `school-bag`, browsing
version 1 and stable listen/say/together stage keys are task-restoration data only.
Vocabulary/noun-number content revisions, historical questions and progress origins
are unchanged. [Review](docs/school-start-2026-12-18/README.md).

## Spatial Copying — 2026-12-22

Sixteen authored row-major 2×2 models reference `shape.circle`, `shape.square` and
`shape.triangle`, with two or three distinct shapes and intentional empty cells.
Both 5/10 plans alternate counts, use unique layouts and freeze exact targets.
An answer identifies all four cells, including empties; this is spatial copying,
not a pattern-rule or colour-label alias. Canonical shape identities and bilingual
names are shared with Pattern Builder. [Implementation record](docs/spatial-copy-2026-12-22/README.md).

## Adult-led companions — P6 — 2026-12-22

Five stable companion keys (`move`, `dress`, `pack`, `tidy`, `turns`) reference
existing parrot/sock/bag/book/action illustrations and canonical language models.
All five `school_phrase.*` records are reused directly. Authored EN/DE invitations
accept different spoken/gestured responses and optional participation. They have
no correct-answer map or inferred physical success. Versioned saved-task fields
validate idea/phrase membership. [Review](docs/together-companions-2026-12-22/README.md).
