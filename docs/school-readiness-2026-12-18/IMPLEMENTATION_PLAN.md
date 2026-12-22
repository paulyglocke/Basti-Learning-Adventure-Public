# School-readiness implementation plan — Brandenburg 2027

Prepared at the owner's request on 18 December 2026, following the
[16-state research](STATE_COMPARISON.md), [app coverage mapping](APP_MAPPING.md)
and [engineering review](../senior-review-2026-12-18/README.md).
Application baseline: `3f6f151`. Implementation began with owner approval; P0 + P1
are tracked in the [delivery review](../school-start-2026-12-18/README.md). Earlier uncommitted research/review artifacts must be preserved.
Published baseline [GitHub CI 225](https://github.com/paulyglocke/Basti-Learning-Adventure-Public/actions/runs/50287111416)
passed during this planning turn. This does not validate any planned new feature.

## Delivery decision

Build **one native Mein Schulstart / Getting Ready for School entry**, with short
learning journeys using existing shared content and related off-screen play.
German school-life communication is the priority, with the established English
family interface/content support retained. Keep clinical assessment, school
admission and medical information outside the learning/progress model.

**First useful milestone: P0 + P1.** Fix the demonstrated Vocabulary artwork
failure path, then deliver one accessible hub and one bilingual bag journey.
The first journey needs no new raster art, assessed quiz, progress schema, global
navigation framework or storage migration. It must leave existing rounds intact.

| Checkpoint | Deliverable | Main dependency |
| --- | --- | --- |
| P0 | Vocabulary essential-artwork gate and genuine retry | Current source/evidence; no new curriculum |
| P1 | School Start hub + one Listen → Say → Do-together bag journey | P0 for safe optional use of existing assessed Vocabulary |
| P2 | Small German sound-play starter: syllables first, rhyme next | Independently reviewed German word/audio content |
| P3 | Getting-dressed vocabulary/context pack | Canonical art/forms plus exact Vocabulary/noun-number compatibility |
| P4 | Hear-then-act mode and real-object instruction companions | Existing classroom instructions; explicit cue/support contract |
| P5 | Copy a spatial layout, with paper/block companion | Existing shapes/placement presentation; new bounded task model |
| P6 | Broader movement, practical independence and turn-taking companions | Reuse the now-proven journey/companion presentation |

These are checkpoints rather than calendar promises. The first release does not
wait for every later learning area or for a wholesale engineering rewrite.
Actual Kita/KJGD recommendations can change the order of later packs.

## P0 — safe Vocabulary artwork failure handling

**Problem:** the current owner and screen can accept answers when an essential
picture is missing; the loader also caches failed loads. Saved-progress failure
and artwork failure need separate presentation/retry behaviour.

Changes:

- Share one small required-image rule between owner and UI. FIND requires every
  displayed candidate image; NAME requires the target image. Do not block a
  question because unrelated vocabulary pictures are unavailable.
- Reject Answer in the owner as well as disabling touch/keyboard choices. A late
  callback from a formerly visible task must not be queued for later acceptance.
- Add artwork loading/failure/retry state. Retry must reattempt failed loads;
  simply returning the loader's cached partial map is insufficient. Preserve
  valid loaded art and the exact saved round.
- Keep Replay, meaningful Help and safe Home/Back available. Loading or retrying
  art must not create an attempt, advance a task or replay stale narration.

Expected files: `ui/vocabulary/VocabularyArtworkLoader.kt`,
`VocabularyViewModel.kt`, `VocabularyScreen.kt`, with a small readiness helper
only where it genuinely keeps the owner/UI rule identical.

**Done when:** loading, missing target, missing FIND distractor, corrupt decode
and successful retry are covered in both directions. Touch, keyboard and direct
owner Answer calls produce zero invalid attempt/completion records. Returning
images enables a fresh explicit answer; saved question/support/score are intact.
Add the meaningful owner/failure cases to the focused CI gate.

## P1 — one School Start journey using existing material

### Child experience

Add one `schoolStart` Home entry, grouped under **Everyday Skills** and appended
to the historical All Activities catalogue. The hub initially shows **only** the
implemented bag journey. Future areas appear when working, not as disabled promises.

The planned catalogue becomes 38 live entries: 35 native and the same three web
entries. Everyday Skills gains one entry; Maths and Words categories keep their
current membership. A thumbnail reuses the canonical backpack/book artwork.

Journey: **My school bag / Mein Rucksack**. Four existing meanings:

| Canonical ID | Existing name | Proposed sentence model, to review before shipping |
| --- | --- | --- |
| `school.bag` | Backpack / Rucksack | This is my backpack. / Das ist mein Rucksack. |
| `school.book` | Book / Buch | I take a book with me. / Ich nehme ein Buch mit. |
| `school.pencil` | Pencil / Bleistift | I take a pencil with me. / Ich nehme einen Bleistift mit. |
| `school.paper` | Paper / Papier | I take a sheet of paper with me. / Ich nehme ein Blatt Papier mit. |

`Papier` is a mass noun. The authored sheet phrase does not add “one paper” to the
singular/plural bank or redefine the canonical word.

Three modes, with the same four word choices available rather than twelve required
screens:

1. **Listen / Anhören:** selected picture, name, optional sentence and explicit
   listening controls. The child can explore one word or several.
2. **Try saying / Selbst sagen:** selected picture and neutral prompt; the full
   sentence model starts hidden. Show words and Hear the model are separate.
   Next/skip never requires a spoken answer or acknowledgement.
3. **Do together / Gemeinsam machen:** an adult-led real-object invitation, such
   as putting a book into a backpack and talking about it. Finishing the card
   means leaving the screen, not proof the child packed independently.

Next moves between these modes. Word changes and explicit mode changes reset model
reveal; Options/restore retain it. Back from the journey returns to the hub; Back
from the hub returns Home. No timed target, score, streak or readiness percentage.

### Implementation boundary

Proposed new files under `learning/schoolstart` and `ui/schoolstart`:

- `SchoolStartContent.kt`: one small immutable pack with stable pack key, canonical
  vocabulary references, separately authored EN/DE prompts/models and companion
  instructions. Do not introduce a general lesson-description language.
- `SchoolStartFlow.kt`: pure bounded state/actions for pack, mode, selected word
  and reveal state. Compare events with the displayed state to reject stale taps.
- `SchoolStartViewModel.kt`: owned lazy speech and worker-loaded art through the
  existing controller/cache boundaries. No new speech engine or eager decoding
  of the whole content library.
- `SchoolStartHubScreen.kt` and `SchoolStartJourneyScreen.kt`: shared native
  actions, readable labels, passive pictures and ordinary scrolling.

Shell integration touches `ShellNavigation.kt`, `MainActivity.kt`,
`ui/home/HomeCatalogue.kt` and `HomeActivityArtwork.kt`. Keep route rendering in
a small feature delegate so the main Compose dispatcher does not grow again.

The journey reads canonical records/art directly. **Do not drive
VocabularyViewModel into Explore, change its selected word/category/phase, or open
a new assessed round behind the scenes.** Existing attempts, support and browsing
selection remain untouched.

Leave a contextual “open Vocabulary” link out of this first slice. It would need
to say it opens/resumes existing practice, which can concern a different word.
If later useful, add one explicit Vocabulary return origin; do not build a generic
navigation stack or regenerate an unfinished round to fit a journey.

### Resume and audio contract

- Store a small versioned typed flow state through the existing shell/Android
  saved-state boundary. Validate pack/mode/word membership and reveal combinations.
  Invalid new state falls back safely; old saved routes retain their defaults.
- Options, language, Activity recreation and restoration of a saved Android task
  retain exact visible work, silently. A genuinely fresh task opens the hub; the
  first slice does not promise a new durable cross-launch journey history.
- New Listen content may narrate only under the existing policy. Hidden models
  never auto-speak; Reveal alone does not queue model speech. Model Listen is manual.
  Leaving, backgrounding, replacing a word or changing language cancels ownership.
- The flow needs no quiz host/journal or new progress event. Model reveal, skip,
  card navigation and parent-led work do not become assessed success.

**Done when:** EN/DE, all four words and three modes work; hidden models stay absent
from visible/accessibility/spoken content until requested; OFF stays silent;
Options/recreation/background restore safely; stale/repeated actions are rejected;
large text/short screens/keyboard are usable. Exact before/after Vocabulary
journal, selection and shared progress bytes prove the journey does not alter them.
Home catalogue/artwork/dispatch and all-entry restoration tests include the new hub.

## P2 — German sound play, then reviewed rhyme

**First slice:** unscored syllable exploration using six existing word meanings:
book, apple, banana, pencil, backpack and shoe. Author German whole-word and
syllable models explicitly; review them rather than deriving syllables from letters.
Use the existing illustrations and optional clap-along/model display.

Label this as **German word sound play**. If the family interface is English,
explanations/buttons may be English, but German target words remain clearly
identified and their word audio uses the German voice. Do not silently substitute
English speech or translate a phonological task into a different one. Keep this
language distinction explicit in content and owner tests.

The first slice does not depend on isolated phonemes, recorded clinical stimuli,
microphone recording or automatic speech grading. Ordinary whole-word TTS may be
used only after actual offline German playback is reviewed. Missing voice/Sound
Off must offer an honest parent-led/skip option, not an assessed hearing task.

**Next slice:** a small picture-supported rhyme pack after German word pairs,
pronunciation variants, meanings, artwork and audio have been reviewed. Any
English rhyme pack is independently authored. If scored recognition is introduced,
give it its own activity/skill and frozen plans; essential audio/art readiness
must gate that assessment. A clap or utterance is never automatically scored.

Expected package: `learning/soundplay` and `ui/soundplay`, consuming vocabulary
IDs rather than another unrelated word catalogue. Expose it inside School Start;
do not rename the written-initial activity or reinterpret its old skill evidence.

**Done when:** German word/audio content is reviewed; instruction language and
target-word language cannot cross accidentally; model/cancellation/restoration
and missing-audio paths pass. Physical voice/content review is a distinct check.

## P3 — getting dressed and a bounded vocabulary expansion

Add **sock, coat, hat, glove** with explicit meanings, EN/DE labels, examples,
find prompts and singular/two/three phrases. Use one canonical whole-object
illustration per word, reused across Vocabulary, noun-number and the new context.
The dressing journey can also reference the existing `clothing.shoe` record.

| New meaning | English singular/plural | Explicit German count phrases | Proposed useful sentence |
| --- | --- | --- | --- |
| `clothing.sock` | sock / socks | eine Socke / zwei Socken / drei Socken | Ich ziehe meine Socken an. / I put on my socks. |
| `clothing.coat` | coat / coats | ein Mantel / zwei Mäntel / drei Mäntel | Ich ziehe meinen Mantel an. / I put on my coat. |
| `clothing.hat` | hat / hats | ein Hut / zwei Hüte / drei Hüte | Ich setze meinen Hut auf. / I put on my hat. |
| `clothing.glove` | glove / gloves | ein Handschuh / zwei Handschuhe / drei Handschuhe | Ich ziehe meine Handschuhe an. / I put on my gloves. |

These are authoring targets to review, not shipped records. Picture one complete
item each: a recognisable long coat for Mantel and a brimmed hat for Hut, rather
than a jacket/Jacke or soft cap/Mütze. The prospective shared word count is 30;
noun-number uses 14 nouns/42 bilingual count-phrase records after this slice.

Two compatibility decisions are mandatory:

1. Prefer a **new four-word Clothing pack/category**, preserving the current
   four-word Everyday pack and its saved cycle/variant rules. Keep the existing
   shoe ID in Everyday; thematic journeys can reference it without recategorising
   it. Any alternative reorganisation needs an explicit Vocabulary revision reader.
2. Before changing noun-number content, capture actual v2 5/10 wrong/solved/
   completed journals. Freeze the exact v2 repository and validation rules alongside
   v1. New rounds use a deliberate v3/content revision; old rounds finish unchanged.
   Fourteen nouns cannot all occur in a ten-question round. Define balanced
   new/familiar subsets and verify coverage over seeds/rounds, rather than keep
   the current “all ten” promise against a larger pool.

Scope includes canonical content, artwork mappings, chooser copy/owner wiring,
count phrases, lesson references and compatibility fixtures. Do not generate
German articles/cases/plurals by suffix concatenation. Existing animal/classroom/
food/everyday activity identities and historical progress remain readable.

Art uses the imagegen skill for original illustration where needed. Keep authoring
masters outside packaged assets; start with a working delivery budget of **2 MiB
for the four static images**, measured before shipping. Adjust with evidence if
detail requires it; visual meaning/countability take priority over an arbitrary
byte target. Reuse existing bound-at-decode behaviour.

**Done when:** both vocabulary directions and 5/10 rounds work in EN/DE; explicit
forms/examples match the pictured senses; v1/v2 journals and current category
selection round-trip exactly; new v3 sampling is deterministic and balanced;
all images are present, legible and within an explicitly recorded budget.

## P4 — hear-then-act using existing instructions

Extend the already implemented one-/two-/three-action classroom material. Introduce
the listening/cue mode visibly, offer Replay and optional picture models, and
provide real-object companions. Start with a small set of known objects/actions.

The initial real-world mode is adult-led and unscored. If a separate on-screen
memory/order task is later added, define its activity, skill, support accounting,
frozen plan and task-specific reducer explicitly. Preserve current recognition
questions and their evidence; do not relabel old sequence-choice scores as auditory
memory or successful physical execution. Match any reused sequence helper to the
intended correction policy—free editing plus Check differs from prefix-only placement.

**Done when:** cue availability is understandable; replay/model support is honest;
all existing sequence journals remain compatible; a real-object task cannot create
an automatic physical-success event.

## P5 — spatial copying and a paper/block companion

Add a bounded 2×2 source/work board using existing circle/square/triangle identities.
Start with two- and three-object arrangements, constant shape styling and clear
source/work labels. Provide tap-to-select/place/remove, reversible movement and
explicit Check; dragging is optional. Define a small authored target bank large
enough for deterministic 5/10 rounds if both are offered.

Reuse the native shape renderer/placement controls when this second consumer
justifies extraction. The spatial arrangement model and actual checked answer
are new learning state, not another colour or pattern-label alias. If assessed,
use the established atomic storage/progress contracts with a separate stable
activity/skill and deduplicated checked-attempt/completion events.

Offer related block/paper copying as unscored adult-led practice. On-screen
construction success must not become a handwriting, pencil-grip or graphomotor score.

**Done when:** source positions/shape sizes stay stable across movement, layouts
and language; incomplete/wrong/correct/Undo/retry/restore are meaningful; progress
requires explicit checked work; the board remains usable by touch and keyboard.

Local P5 implementation and validation are now recorded in the
[22 December review](../spatial-copy-2026-12-22/README.md), including exact progress
meaning and remaining physical/assistive/audio acceptance.

## P6 — movement, independence and being together

Grow small companion packs for comfortable movement play, dressing, packing,
tidying, turn-taking and a calm chosen break/return. Reuse action art and the five
existing helpful phrases. Add parent role-play/model suggestions, accepting
different reasonable responses rather than grading free conversation.

By this point the bag journey and additional companions provide real consumers
for a small shared companion-card presenter. Extract it then; no content engine
or observation database is needed for the first bag card.

The app demonstrates/invites; an adult observes real movement and independence.
No camera, medical screening, readiness percentage or inferred motor/attention
diagnosis is in scope. Parent observations, if later saved, need a separate clearly
typed meaning and must not be imported into scored attempts.

The local [P6 starter review](../together-companions-2026-12-22/README.md) records
five optional ideas, canonical phrase role-play, chosen pause/resume and the shared
bag/P6 companion presenter, with validation and remaining real-world acceptance.

## Parallel maintenance needed for sustainable delivery

| Work | Planned change | Boundary / proof |
| --- | --- | --- |
| Progress failure recovery | Preserve typed transient/capacity/corrupt/incompatible outcomes; show useful adult recovery actions | No silent reset; uncertain writes/pending effects and old origins remain deduplicated |
| History lifetime/export | Design and benchmark capacity recovery plus consistent local export/import | Export alone does not fix a full store. Define retention/archive identity, pending-outbox consistency and interrupted restore before changing formats; do not simply raise limits |
| Asset delivery | Remove proven authoring-only files from packaging, then pilot the largest scene families | Preserve sources, alpha, visual meaning, IDs and old-content compatibility; record real APK deltas |
| Shell maintenance | Extract settings/lifecycle/route pieces only where each delivery needs them; evaluate lazy owners | Keep recreation, Options origins and speech cancellation; owner count alone is not a measured performance defect |
| Broader verification/current docs | Add the new regressions to focused CI, plan rotated family coverage, fix stale current CI statements | Publish actual scope; retain past failure evidence and distinct device acceptance |

Progress recovery and resource work should start early, while unscored first
journey delivery continues. Broad history-format migrations and legacy retirement
are separate reviewed changes, not hidden inside a vocabulary feature. Keep the
three web routes and supported historical readers until their retirement gates pass.

## Verification and release practice

Each implementation checkpoint gets a focused source/content/state review and
checks appropriate to its change. For app changes, run the relevant pure tests,
full JVM regression/build/lint and targeted Android route/owner/layout cases.
Broaden only for shared changes or unresolved failures; do not repeatedly rerun
unaffected suites just for documentation edits.

The common acceptance matrix includes:

- EN/DE interface/content where offered; explicit German-only sound targets;
  Sound Off/Questions/All, missing voices, manual replay and cancellation.
- Phone/short landscape/tablet fixtures, enlarged text, complete labels,
  >=48dp targets (shared actions normally 56dp), keyboard/focus and semantics.
- Options return, language change, actual Activity recreation, background/return,
  stale/double actions and declared saved-task restoration. True OS process death
  is a separately labelled check, not inferred from recreation.
- Exact old-plan/journal/progress preservation; no speech/physical success inferred
  from Reveal, Skip, navigation or parent-led cards.
- Genuine screenshots, tested source/APK identity and original-data/settings
  preservation when using the owned emulator. No work/physical devices touched
  without the relevant existing session scope.

Physical Samsung/Fire, audible offline voice, actual TalkBack/switch use, child
comprehension and normal signed upgrades remain distinct. Record what was actually
checked. For the first milestone, obtain a small practical review of choosing the
journey, understanding its modes, asking for a model and trying the real-object
invitation; automated success cannot establish those outcomes.

Implementation and publication remain separate checkpoints. This plan does not
commit, push, install a release or claim a completed new activity.
