# Native Architecture Specification

## Native Memory Pairs starter (2026-11-09)

`learning/memory` owns a pure semantic matching state machine used by animal
picture pairs and numeral ↔ quantity pairs. `MemoryCard` stores relationship ID,
face kind and copy identity; positions and translated labels never define a match.
`MemoryPairsHost` uses the existing atomic storage/progress interfaces for six
configuration-specific write-ahead journals. The Activity-scoped owner confines
storage to one worker, reconciles late language/configuration changes and rejects
stale speech after navigation/backgrounding. A fresh owner restores silently.

MEMORY_CHOOSER and MEMORY_GAME use validated mode/2–4-pair arguments in shell
saved state; Options retains both. Unknown arguments safely return Home. This is
a native activity with no WebView dependency, new audio engine or settings store.
The existing progress codec also accepts two-task completions; previous record
sizes and the wire format/version remain compatible. Review/acceptance evidence
is in [the Memory Pairs review](docs/memory-pairs-2026-11-09/README.md).


## Role and scope

This document owns native boundaries, state ownership, persistence and migration gates. [MASTER_PRODUCT_LEARNING_ROADMAP.md](MASTER_PRODUCT_LEARNING_ROADMAP.md) owns product direction; [CONTENT_DATA_SPEC.md](CONTENT_DATA_SPEC.md) owns shared schemas; [UX_NAVIGATION_SPEC.md](UX_NAVIGATION_SPEC.md) owns navigation behavior; [TESTING_QA_SPEC.md](TESTING_QA_SPEC.md) owns verification. Domain behavior remains in [PROGRESS_TRACKER_SPEC.md](PROGRESS_TRACKER_SPEC.md), [GAME_DESIGN_SPEC.md](GAME_DESIGN_SPEC.md) and [VOICE_AUDIO_SPEC.md](VOICE_AUDIO_SPEC.md).

The target is fully native Android with Jetpack Compose runtime UI and native learning logic, audio, progress and rewards. The final architecture has no runtime WebView, HTML or JavaScript dependency. It is a single-user, fully offline app for Samsung S24 and Amazon Fire Max, with English/German and no Google Play Services requirement.

These are implementation requirements, not claims that the target already exists. Keep one app module initially; packages are conceptual boundaries, not a requirement for a framework, dependency-injection library or separate Gradle modules.

## Current baseline and migration

The native Verb Explorer/Animal Actions implementation (started 2026-11-07) uses
one authored `content/verbs.json` catalogue, generated typed Kotlin records and a
retained web adapter. Native routes execute no JavaScript. `VerbContent` supplies
all 53 lessons and deterministic animal-choice rounds; the existing durable choice
host owns quiz restoration, support and shared progress. The native Canvas player
owns only bounded presentation, one decoded atlas, finite playback and four static
steps. `VERB_LESSON` stores a validated semantic lesson ID plus its quiz/library
origin in existing shell saved state. Options returns to that exact destination;
background and recreation stay paused/silent. New introduction flags use the
existing shell preferences, per language and reset epoch, and are consumed only
after successful current playback. No new audio engine or settings store.

Build 5 and Build 10 share the bounded NumberBonds state machine, audio adapter,
Compose board and write-ahead journal. Each level has its own activity/skill and
journal; fixed starting objects and editable additions are distinct. Only Check
emits attempts, and explicit Next completes a round through shared progress and
completion presentation. Existing Make 5 and Counting Tray identities/data stay
independent.

Legacy WEB bundles, tutorials and Mixed Adventure remain readable through the
retained implementation. Do not delete that compatibility route or fabricate
native progress from old web scores. Physical acceptance remains separate; the
current evidence and remaining gates are in
[the combined review](docs/native-verbs-bonds-2026-11-07/README.md).


The earlier 2026-11-06 verb repair kept the existing 53-lesson WebView curriculum and
session adapter. `verb-motion-content.js` maps unchanged English lesson keys to
presentation metadata; `verb-motion.js` owns only one disposable Canvas player,
authored sprite timing, scene props and static teaching pictures. Speech remains
with `audioGuidance`/`LegacySpeech`, and no assessment/progress state moves into
the player. Main assets under `VerbMotion/` are also consumed by the debug-only
Compose Jump/Fly/Snap preview. This is an incremental correctness/artwork repair,
not native parity for the full curriculum. See the [repair review](docs/verb-animation-fixes-2026-11-06/README.md).

At Documentation Pass 2, [MainActivity.kt](app/src/main/java/com/bellfamily/bastischool/MainActivity.kt) owned Compose home/Options/top bar, enum navigation, remembered screen state, SharedPreferences, WebView hosting and Android TTS, while [app.js](app/src/main/assets/app.js) and [index.html](app/src/main/assets/index.html) owned all learning activities. That paragraph is a historical migration baseline, not current implementation reality.

Current source still uses the same hybrid shell, but shared native content/audio/session/progress foundations are implemented and native Compose learning areas include Prepositions, Seasons, Wilma’s Week, Vocabulary Booster and Months. Months spans the Year Wheel, recognition/relations/missing-month quizzes and selectable three- and four-month ordered Build the Year levels. Phase 6 illustrated Months ↔ Seasons is implemented and automated validation is complete. Shared completion/action/support presentation and deterministic restoration/progress delivery are also implemented. The typed 81-scene Scene Description catalogue drives native Tell Me / Erzähl mal, an open-ended text/artwork conversation outside the quiz framework. Legacy HTML/JavaScript remains only for unmigrated routes and must stay usable until tested native parity exists. Physical-device acceptance remains tracked separately in TESTING_QA_SPEC.md.

Migrate incrementally from this current baseline. Add or extend shared foundations only for demonstrated consumers, preserve working legacy routes until parity is tested, and avoid broad rewrites. Follow the Instructions remains the first planned new reusable instruction/action **game**; Tell Me / Erzähl mal is a separate P2 expressive-language activity. BACKLOG.md owns execution order.

Keep legacy routes usable during migration. An adapter may translate old IDs/settings into native contracts, but new native activities must not call JavaScript for learning logic. Do not delete legacy DOM, data or initialization merely because a native shell hides it; other routes/tests may depend on it.

## Responsibilities and dependency direction

2026-11-05 recovery/presentation addendum: animal Vocabulary journals use
`VocabularyJournalRecovery` to read old `vocabulary-find/name` records only when
the category-specific current store has no record. DurableSessionHost validates
the legacy bytes before its normal acknowledgement write promotes the state.
Current records take precedence (including corrupt records, which must remain
recoverable); legacy records are never written or deleted by the adapter.
Home activity thumbnails and Wash Hands cards share `BundledArtwork`, with
worker-thread decoding and an 8 MiB cache. Image state publication uses the shared
`loadArtworkForUi` boundary: decoding stays on IO, publication explicitly returns to
Main.immediate even when an effect inherits an unconfined dispatcher. The Same Amount
board loader uses the same boundary. Cancellation rejects obsolete results; asset
keys, cache limits and loading/retry behavior remain caller-owned. See the
[artwork publication review](docs/artwork-ci-diagnostics-2026-11-27/ROOT_CAUSE.md). No navigation/progress framework or
checkpoint schema is introduced. See the [implementation review](docs/app-sweep-implementation-2026-11-05/REVIEW.md).

UX Refresh Phase 1 adds an opt-in Material 3 foundation in `ui/design`, documented
in [UX_DESIGN_FOUNDATION.md](docs/UX_DESIGN_FOUNDATION.md). Phase 3 opts production
Home browsing into it; Options and existing learning UI retain their current
theme and components. Presentation swatches are not content/progress IDs.
No new state, audio, persistence or navigation framework is introduced.

The Phase 2 presentation/artwork/catalogue are promoted into `ui/home` and reused
by the retained debug prototype. MainActivity supplies real dispatch and native
Options callbacks. ShellNavigation keeps its existing HOME destination with one
validated `homePage` value (home, all, or an existing category). This additive
Android saved-Bundle key defaults to root for older/malformed values and is only
restored for HOME or Options originating there. Compose saveable state retains
page scroll positions. There is no journal/schema/activity-ID migration, new
learning owner, speech behavior or category-parent learning back stack.
See [UX_HOME_INTEGRATION.md](docs/UX_HOME_INTEGRATION.md).

| Conceptual area | Responsibility |
| --- | --- |
| `app/navigation` | Destination/back stack and route IDs; wire screen owners and dependencies. Activity owns platform/window integration, not quiz rules. |
| `learning/models` | Immutable domain types, stable content/skill/task IDs and result contracts; independent of Compose, Activity, WebView and storage engines. |
| `learning/content` | Validated bundled content and deterministic task generators; resolve canonical content through a repository. |
| `learning/session` | Learning activity state transitions: current task, attempts/support, retries, score, session phase and completion request. |
| `learning/progress` | Shared local progress repository, attempt history and summaries; classification/adaptation follows PROGRESS_TRACKER_SPEC.md. |
| `audio` | Shared controller, policy, owned requests and SpeechEngine implementations; engine selection and quality follow VOICE_AUDIO_SPEC.md. |
| `games` | Separate small state machines for each mechanic; share content/audio/progress/rewards, without forcing every game into a quiz reducer. |
| `rewards` | Persistent unlock eligibility and deduplicated awards; completion presentation does not own award writes. |
| `ui/common` | Reusable instruction/replay, answer/audio, hints, feedback, completion and adaptive layout components. |
| `ui/activities` | Compose rendering and screen ViewModels/state holders; translate user actions into session/game events. |
| `legacy` | Temporary WebView host/bridge, settings/content adapters and explicit disposal. No dependency from pure native domain logic into this area. |

A shared SettingsRepository owns validated preferences; it may sit beside app wiring rather than requiring another module. Repositories hide storage/content loading. UI calls state holders; state holders coordinate pure session/game logic and repository/audio interfaces. Platform adapters implement those interfaces. Domain code must not depend on rendering or database details. Use ordinary constructor injection and test doubles where useful.

## State and generators

- Expose immutable UI state through StateFlow or an equivalent observable state holder, collected with lifecycle awareness. UI renders state and sends explicit events.
- Use a screen/session-scoped ViewModel for state that must survive configuration changes. Local visual state can remain in Compose. Do not retain an Activity, View or WebView in a ViewModel.
- Keep the current task, ordered choices, answer state and support flags stable across recomposition. Never generate a new question or write progress as a rendering side effect.
- Make generators deterministic for a given content version, parameters and injected random seed/source. Inject a clock where recency or timestamps affect decisions. Bounded candidate selection must report invalid content, not loop indefinitely or silently substitute unrelated items.
- Use stable semantic IDs from CONTENT_DATA_SPEC.md. Create a session ID once at session start, task-instance IDs within it and attempt-event IDs for submissions. A template ID alone does not identify a repeated question attempt.
- Handle rapid/repeated events in the reducer/state machine. A solved task cannot score twice; Replay is not an answer attempt; hints and parent help remain observable support.

## Owner-local lazy native TTS (2026-09-26)

The four speech-owning native ViewModels pass an engine factory to DefaultAudioController.
The factory is invoked once, only for a current policy-eligible request with nonempty
sanitized speech. Construction, readiness reads, context changes, settings changes,
OFF/suppressed requests and unused disposal do not initialize native Android TTS.
Before creation, readiness remains INITIALISING; the first request is retained through
real engine initialization and plays without a second tap. Existing replacement,
owner/language/policy cancellation and stale-result checks govern that same request.

The engine stays local to its existing Activity-scoped ViewModel and is reused after
first use; close shuts it down only if created. Initialization/construction failure is
explicit and does not repeatedly allocate engines. The Application-only ViewModel
constructor remains available to AndroidViewModelFactory; the optional factory seam
supports owner-level tests without vendor TTS. No Compose, service, singleton, global
arbiter or cross-owner sharing is introduced. Legacy MainActivity/WebView speech is
unchanged: Home still creates its one legacy client, but no native clients. Up to four
native clients can accumulate normally after eligible use and remain until owner clear.
Cold first speech may wait for platform initialization; wording/policy/flow are unchanged.

## Observed TTS ownership audit (2026-09-26, `d94d581`)

This records the **pre-lazy baseline** at `d94d581`, not the current allocation behavior
or a new ownership design. The section above supersedes eager-construction findings.
Speech policy stays in VOICE_AUDIO_SPEC.md. No production code changed during the audit.

### Construction and lifetime

- `MainActivity.onCreate` eagerly obtains all four AndroidViewModels through
  `ViewModelProvider(this)`: Prepositions, Seasons, Wilma and Vocabulary. Each field
  initializer builds its activity-specific audio adapter → `DefaultAudioController`
  → `AndroidSystemSpeechEngine` → `SystemSpeechEngine` → private `AndroidSystemTtsPort`.
  The port's `initialise()` constructs `TextToSpeech(applicationContext)` immediately.
- `MainActivity.onCreate` separately constructs `TextToSpeech(this)` for `LegacySpeech`
  and the WebView bridge. These are the only two Android construction sites in source.
- **Five TTS client objects are normally alive per shell/ViewModelStore**, already on
  Home and even with OFF selected. This is not five separate vendor engine processes.
  There is no app-wide singleton or process-wide maximum: separate Activity stores
  can allocate their own set, and platform connection teardown is asynchronous.
- Native owners are Activity-scoped ViewModels, not destination-scoped Compose owners.
  Recomposition and ordinary route changes create no new client. Configuration
  recreation retains the four ViewModels; the old Activity releases its legacy client
  and the new Activity creates a replacement. Route exit/background cancels speech
  but deliberately does not close the retained native engines.
- `MainActivity.changeRoute`, `onPause`, `onResume` drive `setVisible`; Options hides
  every native activity. ViewModels increment an epoch and audio adapters revoke their
  owner/context. Return is silent. New tasks/phases/language/settings invalidate old
  worker/audio results; main-thread delivery checks visibility, epoch and language.
- Each ViewModel's `onCleared()` calls `audio.close()` → controller/engine/port close →
  stop + shutdown, clears cached platform voices and removes pending handler callbacks.
  Only application context is retained by native TTS. `MainActivity.onDestroy` stops
  legacy speech via WebView disposal, then shuts down/nulls its legacy TTS. Actual
  Android process termination relies on OS cleanup, not guaranteed onDestroy calls.
- No Listen composable owns a TTS object through remember/DisposableEffect. The shell's
  WebView DisposableEffect disposes that WebView and stops legacy speech; it does not
  own native ViewModel engines. Shared completion decoration owns no TTS either.

### Current user-triggered speech inventory

All native controls below call shell-wired ViewModel methods, then the four small
activity audio adapters and the same shared controller/system-engine implementation.
The shared implementation is reused; the engine *instance* is not shared.

| Surface | Controls and execution path |
| --- | --- |
| Prepositions | `replay` → action(Replay); `speaker-<id>` → option(id); How to play → introduction(); shared completion Replay → action(Replay). Tutorial success alone marks it heard, with reset/language/revision guards. |
| Seasons | Explore selection → select → canonical description; `seasons-replay` in Explore, quiz and ordering → replay(); quiz `speaker-<id>` and ordering `order-speaker-<id>` → option(id); shared completion Replay → replay(). |
| Wilma | Explore day selection → select → day name; `wilma-replay` for Explore/practice/order → replay(); quiz strip `wilma-speaker-<id>` and ordering `order-speaker-<id>` → option(id); shared completion Replay → replay(). |
| Vocabulary | Explore word selection → select → word; `vocabulary-replay` in Explore/practice → replay(); `vocabulary-example` → example(); FIND/NAME `speaker-<id>` → option(id); shared completion Replay → replay(). |
| Shared UI | NativeActionButton/NativeCompletionScreen render Replay and invoke callbacks only. NativeTextChoice invokes answer callbacks only; adjacent option speakers are independent. NativeSupportMessage is passive text. Answers may cause authored automatic feedback through reducers, not an option-Listen callback. |
| Home / Days & Seasons hub / Options | No Listen/audition control. Tutorial reset changes future tutorial eligibility, not immediate speech. Options audio-status text reflects the legacy engine; individual native screens expose their own failure state. |
| Legacy WebView | `app.js` qHeader Replay and completion Replay → audioGuidance.replay; answer/object speakers → speakOption; Verb Explorer lesson Listen → audioGuidance.say. All go through speak → Android.speak → MainActivity.AppBridge → LegacySpeech. Browser speechSynthesis is only the no-Android-bridge development fallback. |

### Language, queue and stale-result protections

Native and legacy caches prefer installed offline en-GB/de-DE, otherwise another
installed voice of the requested language; no intentional cross-language/network
fallback. Native requests select authored speech using typed ContentLanguage and set
and verify the cached voice before every utterance. Missing/failed selection yields
explicit failure and no speech. Native platform callbacks are posted to main and
checked against request/context identity; activity adapters add revision guards.
Installed voice changes require recreating the engine (an app restart, not merely a
Compose recomposition or retained-ViewModel configuration recreation).

Each controller/legacy helper retains at most one current/pending request. New Listen
or Replay replaces it; both Android paths use QUEUE_FLUSH, never QUEUE_ADD. Native
workers are serialized; busy controls reject extra work, and epoch guards drop stale
narration after route/task/language changes. Legacy JS cancels its owned 220ms timer,
checks shell/restore state and request serial, and the bridge checks current WebView,
WEB route, foreground and OFF. ALL/QUESTIONS semantics live in the shared native
controller and, separately, legacy JS; the bridge independently enforces OFF.
There is **no global cross-controller arbiter**; route visibility/cancellation makes
one destination eligible. Do not treat QUEUE_FLUSH as a global mutex across clients.

### Assessment and limits

- **Safe by inspected control flow and fake-engine tests:** recomposition does not
  allocate TTS; explicit route/background cancellation, silent restore, repeated
  activation replacement, native language checks, stale/duplicate callback rejection,
  terminal/idempotent controller close and native shutdown forwarding.
- **Confirmed resource characteristic, potential issue:** all five clients initialize
  eagerly, including unused activities and Sound Off. This is unnecessary allocation,
  not evidence of an unbounded leak or proven audible overlap. A bounded lazy native
  engine-creation follow-up could reduce it without a singleton/service redesign.
- **Potential legacy robustness gaps:** the bridge trusts setVoice's success code
  without reading back the selected voice, ignores stop's result, and does not check
  listener/rate setup results. Native code checks voice selection and treats failed
  stopping as terminal. No vendor failure reproducing wrong-language/overlap was
  observed; do not claim identical robustness or silently rewrite legacy behavior.
- **No confirmed playback/lifecycle defect found** in this audit. Retaining a stopped
  engine until ViewModel clearance is distinct from leaking a destroyed Activity.
  Native failures do not mutate score/progress; Prepositions tutorial completion is
  the intentional guarded speech-success side effect.
- Pure tests simulate ports, not Android service binding, vendor callbacks or real
  shutdown/resource counts. Existing Compose tests establish UI callback separation,
  route/recreation behavior and layouts, often with audio OFF; they do not establish
  audible cancellation. No new test was needed to duplicate these existing contracts.
  Physical EN↔DE, missing/offline voices, rapid Replay/navigation, background/recreate,
  actual stop latency and retained-resource behavior remain separate S24/Fire checks.

## Implemented native choice-session foundation (2026-09-22)

`learning/session` now provides a pure choice-question foundation, separate from the live legacy adapter. It does not migrate a screen or force sequence/placement/open-ended games into a quiz. One app module and ordinary constructor injection remain sufficient.

- `SessionModels`: typed session, activity, task-definition, task-instance, attempt, skill/context and completion-delivery IDs. Task instances are session + ordinal, distinct from reusable semantic definitions. A frozen `SessionPlan` owns the activity revision, content version, 5/10-task policy, complete ordered tasks and authored bilingual instruction/feedback/hint/completion text. Choices/correct answers use canonical `ContentId`, never display strings. Required content references resolve through `ContentRepository`; skill/context IDs have validated syntax but no full skill registry is introduced yet.
- `SessionReducer`: explicit answer, retry, hint, parent-help, Replay, Next, language and completion-result actions. State snapshots and their lists are immutable. Correct answers lock and score once. RETRY wrong answers wait for an explicit Retry without changing the task; LOCK wrong answers finish the task without deducting score. Attempt IDs reject repeated submissions; Retry identifies the wrong attempt; Next identifies the task being left. New settings affect future plans only. Language changes preserve semantic task identity, choice order, answer state and score and cancel old speech silently. This subset assumes equivalent authored task meaning in EN/DE; language-specific phonics needs a separate deliberate policy later.
- Replay and hints are requested support, not answer attempts. Support persists across retries; Replay after a locked answer cannot retroactively change independence evidence. Attempt effects carry event/task/session identity, primary skill, learning context, difficulty, language, chosen content, correctness and support. Audio success does not prove an answer or mastery. A future ViewModel can publish dispatched snapshots with lifecycle-aware observation; no Compose/ViewModel or platform lifecycle wiring is added here.
- Completing the configured round emits one logical `Complete` request on the final valid Next. Its durable deduplication key is the session ID, while a delivery number distinguishes acknowledgements/retries. Pending, acknowledged and failed delivery state remain separate from the completed learning phase. Explicit retry uses the previous delivery ID, so a duplicated retry action or old acknowledgement is ignored. Restoration emits no completion request. A host may explicitly retry an uncertain pending/failed delivery; the future repository must deduplicate by session ID. There is no claim of exactly-once durable writes without that persistence boundary, and no reward writes occur here.
- `CandidateTaskGenerator` accepts an injected seed and 1–256 finite reviewed candidates. It sorts by semantic task-definition ID, shuffles with a seeded JDK Random/Fisher–Yates sequence, visits a complete shuffled candidate cycle before repeating, and shuffles each task's choices once. Five/ten tasks require bounded work, with explicit rejection for empty, duplicate, missing-reference or invalid content. There is no unrelated fallback or rejection-sampling loop. Activities may instead supply a validated deterministic plan through the small generator contract. Generation is never called by rendering or restoration.
- `SessionCheckpoint` schema 1 is a platform-free binary value capped at **100,000 bytes**, not Java object serialization. It stores the complete task snapshot, content/activity versions, session/task IDs, ordered choices/correct identity, bilingual text, policy, language, current index, per-task answer/attempt/retry/support state, score consistency value and completion/delivery phase. Decode validates magic/schema, expected activity/revision/content version, references, count/string bounds, enum/boolean values, progress/score/phase consistency and trailing/truncated data. Malformed, incompatible and oversized inputs return typed rejection without partial state. No seed is rerun and no platform object/audio token is serialized. Bump the checkpoint schema for incompatible representation changes, activity revision for task interpretation/policy changes, and content revision for authored content changes. The host must offer a calm restart after rejection; no navigation is performed by the codec.
- `LearningSession` is a tested pure coordinator abstraction for reducer + audio ownership, but it is not the current production host used by the four live native activities. Production choice activities currently use `DurableSessionHost` for serialized checkpoint/progress delivery plus activity-specific audio adapters/ViewModels for narration and lifecycle ownership. Keep `LearningSession` as reusable foundation only where a concrete consumer benefits from it; do not assume a new activity must adopt it merely because it exists. In either pattern, audio cannot mutate answer/score/completion, obsolete owned speech is cancelled at task/language/navigation/background boundaries, and restore/resume is silent until explicit Replay or a new instruction. Native audio policy remains in VOICE_AUDIO_SPEC.md.

Checkpoint limits also constrain authoring: 2–8 unique choices per question, at most 1,000 UTF-16 code units per authored text field and 16,000 across a whole plan, and bounded semantic identifiers. Invalid plans are rejected before use; no truncation changes question meaning. Completed and answered checkpoints retain their locks and do not award again. Checkpoints are recovery snapshots, not a durable attempt journal: returned attempt effects must be delivered through shared persistent event storage, with host crash/retry handling, before activity migration acceptance.

Legacy WebView/session recovery below remains unchanged and separate. No Room, settings migration, UI, saved-state host integration or physical process-recreation proof is included in this foundation. Automated evidence and remaining Samsung/Fire checks are recorded in BUILD_NOTES.md.

## Persistence, progress and rewards

The first native persistence boundary is implemented in `learning/progress`: pure typed events/repository results and `SessionProgressRecorder`, a bounded deterministic file codec/repository, injected atomic file operations, and an Android factory using private no-backup storage. See PROGRESS_TRACKER_SPEC.md for schema, limits, deduplication, failure and delivery contracts. No dependency or live route is added. Reducers remain pure; native hosts must execute persistence effects off the main thread and retain failed deliveries. Legacy recovery stays separate. Whole-file storage is the initial bounded implementation; structured history growth can justify Room later.

Use DataStore for small settings such as language, audio mode, reduced motion, parent difficulty/session preferences and versioned tutorial status. Migrate relevant SharedPreferences/localStorage values deliberately: validate them, define precedence and record successful import so it is not repeated. Preserve existing preferences until import is verified.

Bounded transitional exception: the first support-text size preference reuses the existing shell-owned `basti_shell` SharedPreferences Boolean `largerSupportText` (absent = false), alongside current Options preferences. The shell supplies a presentation-only `LocalLargerSupportText` value to NativeSupportMessage; activities/reducers do not read storage. It is not mirrored to the WebView or serialized into learning checkpoints/progress. This avoids a second settings store or a broad migration for one Boolean; include this key in the eventual deliberate DataStore migration above. Existing SharedPreferences write semantics apply; this is not a durable learning-event queue.

Use Room when structured attempts, context history, progress queries and durable rewards require it; do not put an ever-growing history blob in settings. Bundled content can initially be typed Kotlin records or validated local data files. No remote content service is required.

Every new/migrated activity reports through the shared progress API, with skill IDs, language, context, difficulty and support metadata. Completion score is not evidence of independent mastery. A small persistent progress foundation is sufficient initially; a full dashboard/adaptive scheduler need not block the first migration.

Progress writes must deduplicate by event ID; completion by session ID; rewards by session ID plus reward ID. Persist completion and awards atomically where they share storage, or use a durable retryable operation with uniqueness constraints. Retrying after interruption must neither lose recorded completion nor award twice. Navigation/recomposition must never be the sole trigger for persistence. Expose pending/failed writes for safe retry rather than silently claiming saved progress.

Keep learning history local, without accounts or analytics. Before storing it, review Android backup behavior (the current manifest permits backup) against the local-only requirement and exclude learning records from cloud backup.

## Lifecycle and session recovery

- Rotation/window resizing preserves task identity, choices, score, attempts and current lesson return target. Manifest configuration handling alone is not proof of recovery.
- Leaving a destination or backgrounding cancels its pending/active speech, delayed events and decorative animation work. Use request ownership/session identity to ignore stale callbacks. Pause visual motion with lifecycle; resume from logical state without replaying awards.
- On return, show the current instruction and Replay without draining an old speech queue. Tutorial completion should reflect successful playback, with activity/language/version identity; durable reset must work before a learning screen exists.
- Save small route/session recovery identifiers with saved state; store durable results in repositories. Do not try to serialize platform objects.
- For early migrations, full mid-task process-death recovery may be deferred. Declare and test the policy: restore a compatible checkpoint when available, otherwise return to Home with a calm restart option. Already committed progress/rewards must survive and remain deduplicated. Do not claim an interrupted task was completed.
- Later checkpoints should include content/schema version, task identity or sufficient deterministic inputs, phase and support state. Incompatible checkpoints must safely restart rather than reconstruct a different question under the same attempt ID.
- During transition, give each WebView an explicit destination lifetime and release it when no longer needed; cancel bridge work and pending narration before disposal.

Controlled emulator evidence is now available for committed partial Counting Tray
and Build 5/10 groups in EN/DE after background Activity state is saved, followed by
app-UID process termination and same-task restoration through Options. It verifies
exact journal/progress bytes and PID replacement without changing runtime behavior.
[Probe scope and remaining recovery gates](docs/process-recovery-2026-12-14/README.md).
This does not establish physical, arbitrary in-flight-write or low-memory timing behavior.

### Current legacy recovery implementation (P0)

The shell now owns a small `ShellNavigation` route with an Options origin. Options retains one hidden, paused WebView; Home disposes it. Both Back controls delegate to the lesson-aware legacy path. A pending Back is coalesced, and Options taps are ignored until that Back settles; owner checks and a revision gate reject obsolete callbacks.

The legacy bridge synchronously publishes a bounded JSON checkpoint into a per-WebView mailbox. `onSaveInstanceState` saves that checkpoint and the native route without waiting for asynchronous JavaScript evaluation. On recreation, a fresh WebView restores the compatible checkpoint silently. It includes the activity/round order, question index, score, answered/feedback state, lesson return target, screen and question-generation random draws/current number range. The selected verb record retains its load-time distractors. This is a transitional adapter, not the future native session engine or durable Progress Tracker.

`LEGACY_SESSION_VERSION` covers both the schema and generator/content compatibility: bump it when generation draw order, indexed lesson content or saved field meaning changes. Checkpoints are limited to 100,000 characters. Missing, oversized, malformed or incompatible recovery returns to native Home with bilingual restart guidance. Saved Android task state is the recovery boundary; force-stop/new-task recovery and persisted learning history are not provided. Optional balloon animation/pop timing is not durable session state. Changing language translates the same question and preserves score/answer lock; round/range changes affect subsequent generation. Return/restoration never automatically replays narration or consumes a tutorial. Real device recreation/process/Back acceptance remains required.

## Legacy removal gate

For each route, record a parity checklist and evidence under TESTING_QA_SPEC.md before removal:

- All relevant content and English/German behavior work, including lesson return and settings.
- Audio policy, speech-safe text, Replay, tutorial playback/reset and cancellation pass.
- Questions/scenes/feedback agree; answers, retries, support and scoring are correct.
- Completion, Continue/Home and shared progress/reward integration work without duplicate writes.
- Compact phone and tablet layouts, portrait/landscape, large text, short height and insets pass QA.
- Configuration change and the declared process-recreation policy pass; required physical S24/Fire checks are recorded.
- Relevant native tests pass; legacy Playwright coverage remains until equivalent behavior has native coverage and the legacy route is retired.

Parity preserves useful functionality, not known bugs. Record deliberate fixes and explain any behavior change. Remove the final WebView/bridge/assets only after all routes, data imports, content loading and audio dependencies are native and tested. No runtime migration is performed by this specification pass.

## First live native route: Prepositions (2026-09-22)

The Home Prepositions card opens `ShellScreen.PREPOSITIONS`. Its Activity-scoped `PrepositionsViewModel` retains the round through Options/configuration changes; Compose renders immutable shared session state and sends actions. The shared pure reducer owns attempts, retries, support, score locks and completion. An explicit Retry control follows the shared RETRY policy; no deduction occurs. Task-count progress and calm completion replace prominent star/score presentation under UX_NAVIGATION_SPEC.md, while internal scores remain intact. Completion now uses the shared optional native celebration described below.

`PrepositionsHost` serializes reducer transitions and durable progress delivery on one worker. Before accepting a transition, it atomically writes the exact shared session checkpoint plus at most one pending attempt/completion event to a version-1 checksummed journal under `noBackupFilesDir/prepositions-session`. This bounded activity-specific journal (150,000-byte decode limit) closes the unsubmitted-effect gap for accepted native Prepositions transitions; it is not a general job framework. Progress is then delivered through `SessionProgressRecorder`/`ProgressRepository`, and a new journal removes the event and records completion acknowledgement. Failure leaves the pending identity retryable. Uncertain commits require re-reading the journal, never overwriting it from stale memory. Each atomic write compares the current bytes with the last loaded journal; an older host cannot overwrite a newer host’s accepted transition. A pre-commit failure does not accept the answer; a post-commit failure restores the committed task/effect. Further answers pause on failure while Retry Save, Home and legacy fallback remain available.

Options, Home and backgrounding cancel native owned audio. Returning/restoring is silent. Home retains the native round; re-entering resumes it, including after a cold launch. Play again is available after completion, uses current future-round settings and creates a fresh session ID. Saved Android route state restores the native destination/Options origin; the file journal owns task recovery. Missing journals start a new round; malformed/incompatible journals are preserved and present calm Retry/Home/legacy controls, rather than silently deleting evidence. Do not claim an interrupted unaccepted tap was a committed attempt.

The legacy `positions` WebView route, mixed rounds, legacy checkpoints, JavaScript and browser tests are retained unchanged. The native screen offers “Use previous version”; this starts the separate legacy route and does not translate native state into JavaScript. Other activities remain legacy. No shared audio/session reducer rewrite, Room, DI framework, network or broad migration framework is added. Physical S24/Fire parity remains required before removal of the fallback.

### Prepositions artwork and compatible content upgrade (2026-09-26)

New Prepositions rounds use activity revision 2/content 1.2. PrepositionsContent.restore
accepts only that contract or the original activity revision 1/content 1.1, then checks
all saved questions against the corresponding authored contract. DurableSessionHost has
one optional checkpoint-restorer argument; its default preserves strict existing decoding
for every other consumer. Journal/checkpoint schemas, pending-event verification, atomic
writes and stale-writer checks are unchanged. Valid old rounds preserve their exact
snapshot/version through completion; Play Again uses v2. Incompatible data is not deleted.

The ViewModel's existing worker loads the explicit scene PNG through a one-scene bitmap
cache at half linear resolution (dimensions follow the reviewed source PNG). Compose receives
only the bitmap, shows the complete image in a 4:3 frame with Fit and retains
position-scene plus the localized description.
Language changes and recomposition do not decode again. Missing/corrupt data produces a
calm bilingual unavailable-picture message with the existing previous-version action;
it changes no answer, score, progress or audio policy. Failed loads are cached for that
scene's residence too; reopening the owner or changing scene permits a later attempt.
No generic image framework or runtime JSON parsing is introduced. Reviewed crop-only edge
cleanup may change bitmap dimensions within the CONTENT_DATA_SPEC image contract without
changing semantic paths, learning versions or saved-session identity.

## Second native route: Seasons (2026-09-22)

The Days & Seasons Home card opens a small native chooser: Seasons Learn/Practise or the existing legacy Days & Seasons route. Native Seasons Back returns to that chooser; chooser Back returns Home. Options retains its originating native surface. No Wilma placeholder activity is introduced, and legacy mixed/calendar behavior remains available.

`SeasonsViewModel` coordinates canonical season content, shared sessions/audio and worker-thread persistence. Explore selection and phase use a separate version-1 bounded (256-byte) atomic browsing checkpoint under `noBackupFilesDir/seasons-selection`; opening/selecting pictures creates no learning event. Practice uses 5/10 tasks, stable `season.*` choices, `skill.seasons.<season>.recognise` and one honest `context.seasons.lakeside_tree` context. Repeated scenes do not pretend to demonstrate generalisation across contexts. Entering Learn from an unanswered quiz records hint support without an attempt. Language does not change season/task identity or order. Production PNGs are decoded off main, cached at most two at a time and shown without cropping.

`DurableSessionHost` is the narrowly extracted Prepositions journal/delivery implementation. Injected activity identity/revision, repository, generator and authored-plan validator let Seasons reuse the same accepted-transition, pending-effect, stale-writer and retry guarantees. The Prepositions adapter preserves its existing path and schema; there is no journal migration or new job framework. Seasons uses its own `noBackupFilesDir/seasons-session` journal and the shared native progress repository. Pending quiz delivery is retried when that quiz is loaded or Retry is selected; browsing alone does not run a background delivery service. Corrupt/incompatible data is retained and reported, with Home/legacy access rather than silent replacement.

Explore selection explicitly requests canonical manual explanation speech; Replay requests the same authored narration. First opening/restoration is silent. Practice requests authored automatic instructions, policy-gated feedback and explicit Replay/help/option speech through the shared controller. OFF blocks all of these. Navigation/backgrounding/language changes revoke current ownership; callbacks cannot change learning state. No direct TTS or filesystem calls occur in Compose, and the pure reducer remains unchanged.

## Native Wilma’s Week (2026-09-22)

The existing Days & Seasons chooser now includes Wilma, Seasons and legacy calendar access. `ShellScreen.WILMA` has the same Options-origin and Back-to-chooser contract as Seasons. No legacy route is removed. `WilmaViewModel` is the single worker/main-thread owner; Compose sends actions and never accesses files/TTS. Original PNGs decode off main with in-memory sampling; files remain unchanged.

Explore stores selected semantic day and phase in a separate bounded version-1 browsing checkpoint (`noBackupFilesDir/wilma-selection`). Find Day and Before/After have independent `DurableSessionHost` journals (`wilma-find`, `wilma-relations`) and use unchanged 5/10 choice sessions. Leaving an unanswered practice task for Learn records help, without an incorrect attempt. Language changes preserve every identity and order. Resume/restore/retry is silent; explicit day/Replay or a new task can request shared policy-controlled speech. Owner revocation and runtime epochs reject stale audio callbacks.

Seven-day ordering has a small pure `WilmaOrderState`/reducer. Its saved actual scramble contains each weekday exactly once; the placed prefix derives from correct steps in canonical order. An action carries its original task/attempt identity, preventing stale/double placements. Wrong attempts retain all placed days, offer explicit Retry and record support separately. A completed week is seven placement steps, with no change to the shared quiz round lengths.

`WilmaOrderHost` applies the proven write-ahead pattern to this specific state. Its checksummed schema-1 journal (`wilma-order`, maximum 32,000 bytes) records content/activity versions, session/language, scramble, seven answer/attempt/retry/support states, completion acknowledgement and at most two pending progress events: the final placement and completion. The state/effects commit before publication; pending delivery blocks more learning actions, retries read disk first and compare last-loaded bytes to prevent stale-writer overwrite. Shared progress keys deduplicate uncertain delivery. Completion persists once; restore emits no narration or fresh completion. Corrupt/incompatible files remain preserved with Retry/Home/legacy access. No generic queue, ordering framework or quiz-reducer extension is introduced.

Today/Yesterday/Tomorrow is deliberately deferred; it needs an explicit anchor interaction and authored teaching support. There is no clock-derived learning answer. Physical segment/accessibility/voice/process acceptance remains outstanding. The owner has since proven the S24 same-key upgrade; Fire Max upgrade acceptance remains outstanding.


## Native Vocabulary Booster starter slice (2026-09-22)

The existing Learn card now opens `ShellScreen.VOCABULARY`; Back returns Home and Options retains that native origin. Other native and legacy routes remain unchanged. `VocabularyViewModel` owns one serial worker and shared-audio owner; Compose only renders and sends actions. No new framework or foundation rewrite is required.

Explore stores selected semantic item and phase in `noBackupFilesDir/vocabulary-selection`, a bounded version-1 browsing checkpoint, without progress events. Find the Word combines spoken/written word-to-picture recognition; What Is It? provides picture-to-word naming. Each uses the unchanged `DurableSessionHost` with a separate journal (`vocabulary-find`, `vocabulary-name`), frozen 5/10 plan, attempt/support state and exact task restoration. Switching modes preserves both rounds. Help reveals names on Find picture choices; entering Explore from an unanswered round records help separately from attempts.

Progress effects are saved with the next checkpoint before publication and delivered through the shared repository. Failed or uncertain writes pause learning actions; retry reloads the journal with the same deduplication identity. Loaded journals are retried together; an unopened practice journal is loaded/retried when that mode is entered. No background delivery service is added. Corrupt/incompatible files remain untouched with Retry/Home available; broader repair/retention policy remains a follow-up. Completed rounds retain their acknowledgement and cannot award twice after restore.

Shared audio receives authored words, examples, questions and feedback. Language/mode/navigation/background boundaries cancel owned speech. Restore/retry is silent until an explicit Listen/Replay or new task. The system engine's matching offline-language requirement remains unchanged. Vocabulary has no WebView, direct TTS or filesystem work in Compose/reducer; no remote services, new engine or neural speech work.


### Vocabulary canonical artwork (2026-09-27)

The native Vocabulary screen now uses an explicit six-item semantic-ID/path mapping in
`VocabularyArtwork`. On first visibility, its existing owner worker decodes the six
canonical PNGs once, sampled to at most 384 pixels per dimension. A bounded owner-local
cache includes failed loads; language, task changes and recomposition do not decode again.
Home does not start this load. No new worker, global cache or generic image framework is
introduced. Owner disposal prevents late UI publication and drains/shuts its existing worker.

Compose receives the image map and uses Fit in the existing 100dp choice/160dp prompt
frames. Images add no duplicate description or interactive target; the existing localized
animal label and parent answer button keep their semantics. Missing/corrupt images show
passive bilingual text, never substitute a different animal or submit/advance a task.
Other images still load when one fails. A fresh owner can retry failed asset reads.

Quiz content/activity versions, checkpoint schema, progress identities and speech are
unchanged. The legacy-named context remains a compatibility ID, not a claim that new
pictures demonstrate a new generalisation context. No PNG or authored wording changes.

## APK identity and upgrade boundary (2026-09-23)

`com.bellfamily.bastischool` is stable across debug and release. Debug uses the ordinary machine-local SDK key and is not the distribution identity. Physical distribution uses the existing release build type with externally supplied persistent signing credentials and an explicit increasing version code; missing credentials/version fail before release packaging. CI allocates bounded run/attempt codes and only exposes private signing to manually requested main-branch distribution after validation. Setup/version-allocation details live in README.md, and install-over-data acceptance lives in TESTING_QA_SPEC.md.

Same-key upgrades retain Android app-private storage, including no-backup native journals/progress, subject to compatible app schemas and device validation. Uninstall erases that storage; different certificates cannot be fixed by version changes. This work adds no key rotation, cross-signature data migration/export, storage schema change or cloud backup. Never wipe progress merely to make an incompatible APK install.


## Shared native completion presentation

`ui/common/NativeCompletionScreen` pins Play again/Home/Replay above an optional scrollable reward area. Prepositions, Seasons Practice, Wilma practice/ordering and Vocabulary practice share it; Explore does not enter this boundary. Activity hosts retain responsibility for durable completion and failed-effect retry.

`CelebrationState` owns exactly five stable in-memory slots with deterministic semantic animal assignments per completion ID. Only FLOATING → REVEALING → SETTLED is permitted. It emits no learning actions or progress events and is never included in a checkpoint. Composition disposal/process recreation may reset this optional presentation without changing the restored learning result. Wilma's finished ordering remains available below the reward.

`CelebrationArtViewModel` decodes five existing canonical animal PNGs on a worker, using power-of-two sampling to at most 200 pixels per dimension, once per Activity-scoped owner. Compose receives the resulting bounded image map through `LocalCelebrationArt`; it performs no asset I/O. Images are fitted, not cropped; semantic EN/DE names reuse Vocabulary content. A missing image falls back to its localized name, not a replacement glyph. The files in the canonical animal library remain unchanged.

One shared float clock and at most five bounded reveal animations/eight local confetti pieces per reveal remain inside clipped reward bounds. Backgrounding and Android animation-scale zero stop/simplify motion; leaving composition disposes animations. The host owns optional `CelebrationSound`/`PopSoundEngine` lifecycle separately from speech (VOICE_AUDIO_SPEC.md). No persistence schema, session reducer, engine dependency or distribution-signing contract changes.


## Seasons cycle progression and sequencing reuse (2026-09-23)

The original `activity.seasons` recognition plan, revision and `seasons-session` journal remain compatible. NEXT and BEFORE are separate `activity.seasons.next` / `activity.seasons.before` five/ten-question sessions using the existing `DurableSessionHost`; their journals are `seasons-next-session` / `seasons-before-session`. Each mode retains its own exact round when switching modes. The selection checkpoint still uses schema 1 and stores enum names; old EXPLORE/PRACTICE selections read unchanged. Restoration/retry/language synchronization is silent and never regenerates a task.

`SeasonsOrder` uses four activity-specific placement steps with authored bilingual prompts, attempt/support/retry state, deterministic scramble and explicit spring-as-display-start teaching. `SeasonsOrderHost` applies the existing Wilma write-ahead pattern in a separate bounded checksummed journal (`seasons-order-session`, magic SOR1, activity/content versions). State and up to two final-placement/completion effects commit before publication; stale writers fail, pending delivery blocks new attempts, retry rereads before idempotent delivery. No filesystem/audio work occurs in Compose or the reducer. Broken journals are preserved, with Retry/Home available; no destructive automatic recovery.

Only `OrderedPlacement` is extracted into `learning/sequencing`: canonical-set/step validation, deterministic non-identity scramble and one accepted placement transition. Wilma and Seasons both use it. Their authored prompts, task/skill IDs, action envelopes and journals remain activity-specific; Wilma's IDs, seed behavior and serialized seven-step format do not change. This is not a generic game engine, queue or new session framework.

The Seasons host supplies bounded cached canonical images off-thread. Relation questions show the anchor season, not the correct answer's illustration. Ordering uses accessible tap-to-place cards and retained placed cards. All completed modes use the existing shared celebration/actions; Explore does not. Reward state remains non-durable and independent of progress.

Wilma's placed-day strip follows growth with a cancellable 400ms horizontal scroll after layout. Initial/recreated presentation and viewport-size changes position at the growing end without a scroll animation; wrong attempts/recompositions do not initiate movement. This is presentation only, independent of ordering state/checkpoints. Explore/Find/Before-After strips retain their prior manual-scroll behavior. No general navigation/button redesign.

## Scene Description content boundary (implemented 2026-09-25)

Tell Me uses a pure `learning/scenedescription` catalogue;
see CONTENT_DATA_SPEC.md for identities, language availability and query behavior.
A standard-library authoring script validates manifest-selected source data and emits
checked-in Kotlin, matching the existing bundled-content approach without adding a
runtime JSON dependency. The general ContentRepository and current activities are unchanged.
Platform hosts resolve LocalImageAsset paths and decode off the main thread;
Compose must not parse metadata. The content foundation itself owns no platform loader,
ViewModel, route, session, progress, speech or grading behavior. Authoring prompts/references never enter
the generated production catalogue. Source paths/hash provide reproducible validation,
not a new persistence mechanism.


## Tell Me open-ended consumer (2026-09-26)

`learning/tellme/TellMeFlow` uses `BundledSceneDescriptions.repository()` directly.
`TellMeState` holds category, scene index, TALK/COMPLETE stage, two support
expansion flags and the selected authored question index. It has no answer, attempt, score, skill result or progress event.
One Next picture press advances to the next scene (or completion after picture nine).
The sentence model is optional Help, with no intermediate MODEL phase.
Next carries the expected scene and stage so obsolete activations cannot skip pictures. Selection preserves manifest order; language is a render input, not task identity.

The Activity-scoped `TellMeViewModel` retains conversation state across configuration
recreation, Options and background return. Home/back-to-Home resets it; category selection
and Again are explicit. There is deliberately no durable conversation checkpoint: a new
process starts at category selection, even if the shell restores the Tell Me destination.
No ChoiceTask, SessionReducer, DurableSessionHost or progress schema is involved.

All 81 scenes have two explicit bilingual prompt and support bundles, including
matching parent guidance and child/model expansions. `TellMeQuestionRotation`, owned by the Activity ViewModel,
selects a deterministic slot only when an accepted transition enters a curated
scene. Help/model reveal, disclosure, language, Options and configuration recreation
retain the slot. Again and Home/category re-entry rotate visited curated scenes;
unseen scenes are not consumed. Home resets conversation state but retains these
bounded Activity-lifetime cursors. A fresh process resets both conversation and
cursors. The bounded cursor map has at most 81 entries. Uncurated reference fixtures
retain their first-line selection. No persistent history,
difficulty inference or new audio behavior is introduced.

A Tell-Me-specific single-worker loader resolves typed local image paths, reads bounds,
and power-of-two samples to at most 1024 pixels per dimension. It caches one current scene
(including a failed decode), closes streams, and posts results only for the current request
epoch. Home/replacement/disposal invalidates stale results; owner disposal shuts the worker
down. Compose receives a bitmap, fits its full composition within the available viewport height
(at most 420dp), and does no asset or metadata I/O. Missing
art is passive localized text; it never advances the conversation. The catalogue contains
no authored visual-alt field, so the localized title is the minimal image semantic label.

Tell Me v1 has no speech contract and creates no speech engine, microphone path or TTS
request. Authored teaching/display data is not silently treated as speech-ready content.
COMPLETE now exposes a derived celebration owner ID and renders the existing shared
balloon component. MainActivity routes explicit pops through its existing CelebrationSound
owner/mode/foreground checks and cancels on Again/category selection/Home. Optional
reward state remains non-durable, independent of conversation and progress; no TTS
engine or new audio policy is introduced.
Legacy and other native audio/session/progress ownership remains unchanged.

## Follow the Instructions MVP (2026-09-27)

The bounded one-step instruction/action consumer uses `ChoiceQuestion` and
`DurableSessionHost` without changing their schemas: the four `choices` are semantic
object IDs and the Compose surface renders canonical image tap targets. It records
ordinary attempt/progress events with `skill.listening.one_step`, uses the existing
owner-local lazy audio controller for automatic instruction speech and Replay, and
uses the shared completion flow. Its Activity-scoped ViewModel owns a bounded six-entry
worker/cache artwork loader; Compose performs no asset I/O. No speech recognition,
grading, additional persistence or global instruction engine is introduced.

### Follow image targets and generation correction (2026-09-29)

Image containers are the labeled tap targets; an opaque Material button must not be
drawn over the artwork. The fixed 150dp slot bounds the existing four-object row,
uses Fit, and disables taps for unavailable artwork or locked/busy sessions. Follow
has no memory/reveal phase. No session or audio phase is added by this presentation fix.

New Follow rounds use activity revision 3/content 1.3. Its local generator shuffles the
60 target/distractor-set candidates with the session seed, then takes the first remaining
candidate whose target differs from the previous task. Skipped candidates remain eligible;
choices are also seeded. No candidate repeats within a 5/10 round, all six targets remain
reachable, and the shared CandidateTaskGenerator is unchanged. Revision 1/content 1.1
and revision 2/content 1.2 checkpoints still restore their exact saved plans (including
old repeated targets), attempts/support and progress. Restore never regenerates; Again
uses revision 3. Journal/checkpoint schemas remain unchanged.

### Follow introductory two-level extension (2026-10-14)

The existing one-step activity identity, progress skill and journal remain Level 1;
new sessions use revision 4/content 1.4 solely to correct German accusative prompts.
Revision 1–3 checkpoints restore with their original content. Home now opens a
chooser; the historical one-step route remains valid. Level 2 is a separate
`FollowTwoState` reducer and `FollowTwoHost`, not a new generic instruction engine.
It stores the exact seeded ordered-pair plan, per-step attempts/support, partial
first-step completion, question index, language, acknowledgment and at most one
pending progress event in `follow-instructions-two-session` with revision and SHA-256
integrity checks. Writes precede visible transitions; idempotent delivery is
acknowledged durably. A completed first step is not a completed question. Existing
shared progress-event and completion schemas are unchanged. The Activity-scoped
ViewModel retains independent level owners and the existing owner-local audio
lifecycle; silent restore never automatically speaks or records an attempt.

### School Skills phrase starter (2026-11-04)

Useful Words at School is a bounded third destination in the Follow chooser. Its
`SchoolSkillsContent` owns five authored EN/DE phrase definitions, scenario prompts,
skill/context identity and a deterministic balanced 5/10 generator with no adjacent
repeated target. It uses the shared `SessionState`, `DurableSessionHost`, checkpoint
codec, progress recorder, completion flow and existing Follow audio owner; its saved
round is independent at `school-skills-session`. The approved classroom routine scene
and five phrase-specific illustrations are decoded through the existing worker-confined
artwork loader, never from Compose. The active prompt selects its matching illustration;
the text choices remain visible and unchanged.
Progress means matching an authored phrase to its prompt only; it does not represent
real-world phrase use, speech production or social behaviour. Broader classroom action
instructions use a separate `SchoolActionsContent` activity identity and
`school-actions-session` journal. This route reuses the same shared session owner for
short spoken/written EN/DE instructions and four illustrated action choices; its five
targets are balanced in 5/10 rounds, with no adjacent repeated target or repeated
target/choice-set definition. Action pictures are decoded on the worker. Progress records
picture matching only, not physical task completion, compliance or generalised ability.
Broader multi-step classroom routines remain future content, not a new instruction engine.

The harder two-actions-in-order route uses `SchoolActionSequenceContent` and its own
`school-action-sequence-session` journal. It presents distinct ordered pairs from the
five authored classroom actions, uses four pair-picture choices including the reversed
pair, and draws both images from the existing action artwork cache. Five- and ten-task
rounds do not repeat an ordered pair. It reuses the shared choice-session state, durable
host, speech, support, retry and completion flow; its separate skill records matching
order to pictures, not carrying out the actions.

The three-actions-in-order challenge is a third independent activity identity,
`SchoolActionTripleContent`, and `school-action-triple-session` journal. Its five-action
vocabulary yields 60 authored ordered triples; 5/10 rounds sample distinct triples, and
each four-picture task includes the exact reverse order. Each choice composes the three
worker-loaded action pictures and has an accessible bilingual label. It shares the
choice-session lifecycle and records sequence matching only.

`ClassroomHelperContent` adds `activity.school.classroom_helper` with its own
`classroom-helper-session` journal and item-placement skill. Twelve authored bilingual
object/place prompts use four item tiles and seven destination tiles. The child taps the
named item, then a destination; item selection is local exploratory state, while the
destination is the shared-session answer. Wrong-item selections are not recorded, and a
wrong destination uses normal durable retry. Board images load on the worker. Progress
means a selected destination after the named item, not real-world task completion. On
correct placement, Compose animates the selected item into the destination scene; this
presentation is ephemeral and does not alter the durable answer/checkpoint contract.

## Native sorting: Colour Sort first consumer (2026-09-29)

`learning/sorting/Sorting.kt` is a pure semantic membership primitive: a rule has stable
category IDs and unique item IDs with one category each. Immutable state contains actual
seeded item order, selection, per-item attempts/last category/support and correct placements.
Select and Place are separate; Place carries session and attempt identity, rejects stale/
duplicate/unknown operations, and never places an incorrect item. No colour, shape, drag
coordinate, audio or storage code belongs in this primitive. Completion requires all items.

`learning/coloursort` supplies one concrete four-item/two-colour rule, bilingual content,
progress conversion and a worker-confined `ColourSortHost`. The small activity-specific
schema-1 journal follows Seasons ordering's write-ahead/checksum/stale-writer pattern.
It stores exact order, selection, placements, support, language, completion acknowledgement
and at most one attempt plus completion pending delivery. Shared ProgressRepository/codec
deduplicate delivery. Corrupt journals remain untouched with Retry/Home. No shared progress
or checkpoint schema changed. Activity revision 1/content 1.1 identifies this first pack.

ColourSortViewModel retains configuration state and serializes host work; publication of
an accepted state follows its durable write. Language/visibility changes revoke pending
speech but do not abandon accepted writes. Restore, Options return and background return
are silent. New sets speak once; explicit selection/replay/help request authored guidance
through the existing DefaultAudioController and lazy owner-local Android engine. Home
retains the set; Again requires completed acknowledged state and a fresh session identity.

The UI uses tap item → tap category (including keyboard/TalkBack activation); no drag API
is introduced. The same Place operation can accept a later reviewed drag adapter without
changing learning semantics. Native circle/rectangle tokens avoid misleading recoloured
artwork. Shared actions, support, completion and shell pop-sound guards are reused.

Compare & Discover, Maths classification, Practical Life/School Skills and Story Adventures
could supply different category/item membership and their own presentation/progress adapter.
Animal Groups now supplies the first bounded Compare & Discover consumer (below).
Other consumers remain deferred. Grading, sequencing, multi-attribute/rule switching and a generic
gesture/persistence framework are deliberately outside this primitive.

## Animal Groups: second sorting consumer

Animal Groups is the bounded Compare & Discover consumer: four canonical animals,
Water/Land membership, tap animal → tap group. `Sorting.kt` is unchanged. The proven
Colour Sort journal/delivery implementation is now `SortingHost`, configured by the
small `SortingContent` adapter (rule, versions, progress/text mapping and start-speech
choice). There is still one membership reducer; consumers only map its transitions to
authored narration and shared progress. `ColourSortHost` retains its API and exact CSR1
bytes, including revision 1/content 1.1. A frozen pre-extraction checkpoint regression
protects partial state compatibility. No shared progress/checkpoint schema changed.

Animal Groups has its own AGR1 journal under `noBackupFilesDir/animal-groups-session`,
activity revision 1/content 1.1, with the same atomic write-ahead, checksum, stale-writer,
pending-event dedupe and corrupt-data preservation contract. Restores retain actual
order, placements, selected item, attempts and support rather than generating again.
Home suspends; Again creates a fresh set after acknowledged completion.

Its Activity-scoped owner serializes journal and sampled four-image loading on a worker.
The cache is owner-local, failed loads are passive, streams close and late publication
is ignored after clear. Compose has no asset I/O; canonical images use Fit. The owner
releases busy on completed work independently of the speech epoch; epoch checks only
suppress obsolete narration. Language changes synchronize accepted state after work.
Opening (even Sound On), restore and return are silent. Explicit Replay, selection and
Help use lazy owner-local speech under existing All/Questions/Off policy; no legacy
speech changes. Completion and balloons reuse the existing native implementation.

This adds no drag, multi-attribute rules, grading, curriculum hub or future consumers.
The reusable primitive contains no colour, animal, habitat or visual-coordinate terms.

## Build-and-check sequencing: Wash Hands first consumer (2026-09-30)

Wilma and Seasons already share `learning/sequencing/OrderedPlacement`: only the correct
next item enters a permanent prefix, with per-position retry locks. Wash Hands requires
free construction, removal and whole-sequence Check, so migrating those consumers would
change their learning contract. Both existing consumers and OrderedPlacement are unchanged.

`SequenceAssembly` in the same sequencing package reuses `OrderedPlacement.scramble`
(seeded, guaranteed not already canonical). Its pure immutable state retains semantic
session/target/presentation/constructed IDs, revision, Check count, last checked order,
support, optional hint position and completion. Available items are derived. Append/Remove
never judge correctness. Check only evaluates a complete permutation; wrong orders remain
editable. Session/revision tokens reject stale/duplicate actions. Hint identifies the first
mismatching position without placing anything. No routine, speech, text or coordinates
belong in this reducer. The primitive is bounded to 2–10 items like existing ordering;
a full 12-month consumer would require an explicit bounds/progress-adapter review, not
an unsupported promise of drop-in twelve-position progress.

`WashHandsHost` follows the existing ordering/sorting atomic journal pattern, without
modifying Sorting. Its WHS1 snapshot (activity revision 1/content 1.1, maximum 32 KB) lives
under `noBackupFilesDir/wash-hands-session`. It retains exact state plus a pending batch
of four position-check events and optional completion. Append/remove/listening are not
progress evidence. Delivery retries use shared ProgressRepository/ProgressCodec identities;
partial delivery is deduplicated. Corrupt/stale writes are preserved/rejected. Restore is
silent, never reshuffles; Home suspends, Again starts a new identity after acknowledgement.
No existing journal/progress schema changed.

The owner follows the safe worker-publication pattern: accepted state and busy release
are independent of speech epoch; obsolete narration is suppressed. Owner-local lazy
DefaultAudioController respects All/Questions/Off and EN/DE cancellation. Opening,
restoration and return allocate no speech engine. Each available or placed step has a
separate manual Listen; instruction Replay and Help are explicit. Step Listen is content
access, not an attempted order or hint. Shared completion/balloons/pop ownership are reused.

Future routine/story/Months subsets can supply semantic target IDs to SequenceAssembly.
Wilma/Seasons convergence should share further proven data/invariants only where useful;
replacing their correct-prefix policy is not a mechanical migration. No full curriculum,
drag, demonstration, sequencing hub or universal persistence framework was introduced.


## Clock & Time Explore — first native consumer (2026-10-08)

Home route `CLOCK` / `activity.time.clock` provides an unscored Explore surface,
separate from the legacy Days & Seasons route. `ClockTime(hour, minute)` validates
1–12 and 0–59. Both the digital H:MM and analogue angles derive from that value:
minute × 6°; (hour % 12 + minute / 60) × 30°. No wall clock, date, AM/PM, second
angle state, session reducer or fabricated mastery/progress events are involved.

The native Canvas draws numerals, ticks, a short thick hour hand and a longer thin
minute hand. Circular dragging uses signed successive angular deltas, allowing both
directions and 12→1 / 1→12 hour wrap. The pointer accumulator is transient; each
movement updates semantic time to the nearest minute. Drag release snaps to the
nearest five minutes (halfway rounds forward). The central 12% radius is ignored to
avoid unstable angles; re-entry starts from the current time. Successive samples
must be less than half a turn apart to infer direction. Bold 12/6 and explicit text
emphasise whole/half hours. Five-minute stepping is an interaction aid, not a quiz.

`ClockWording` centrally supplies display and Listen phrases: all 12 whole hours
and 12 half hours, including “Ein Uhr”, “Halb vier” for 3:30, and “Halb eins” for
12:30. Between teaching points, neutral numeric time is used. Explicit Listen uses
the existing lazy `DefaultAudioController` / Android engine and manual instructional
policy: All/Questions allow it; Off suppresses it. Dragging, adjustments, language,
Options/navigation/background and disposal cancel speech. There is no automatic
opening, restoration or per-minute narration.

`ClockStore` uses the existing atomic storage boundary with its own version-1,
maximum-64-byte `noBackupFilesDir/clock-explore` checkpoint for exact hour, minute
and language. The ViewModel serializes disk work, coalesces movement writes over
120ms, and flushes the latest snapshot on settling/leaving/clearing. Failed writes
retain current state with explicit retry; invalid input is not silently reset or
overwritten. Global Options remains authoritative for language/audio settings,
as for the existing native activities; applying it never changes the saved time.
Abrupt process death during an unfinished write can retain the previous committed
snapshot; physical lifecycle acceptance is separate from atomic format tests.

A single focusable face describes time and both hands, offers named TalkBack
adjustment actions and left/right keyboard steps. Visible minimum-size Back/Forward
five-minute buttons provide the same alternative. Tick marks/numerals are drawn,
not separate focus targets. Digital time and authored phrase remain readable;
a width-bounded clock lives inside a scrolling page for narrow/short/large-text
layouts. Future quizzes may consume `ClockTime` but are not implemented here:
At this Explore checkpoint, practice modes were deferred. Make This Time is now
implemented as described below; other modes remain future work.


## Clock Make This Time — whole/half-hour practice (2026-10-08)

Clock progression is Explore → Make This Time. The existing Home card opens Explore;
its mode action opens `CLOCK_MAKE`; system Back and the Explore action return to
`CLOCK`. Options restores either route, and Home uses the existing shell. Both Clock
surfaces now apply the shell's inset padding (missing on the original Explore route).
One ClockViewModel/ClockAudio owner serves both modes; no second TTS controller.

`ClockPractice` is a bounded manipulation state machine, not a four-choice quiz.
The existing ChoiceQuestion session only supports 5/10 questions and choice answers,
so it is not forced onto this task. Activity `activity.time.clock.make`, revision 1,
content 1.1 uses 8 tasks regardless of the global 5/10 quiz setting. Its finite
catalogue is 24 semantic ClockTime values; a seeded shuffle picks four whole and
four half hours without duplicates, mixed as four seeded whole/half pairs. Each
start is target minus 90 minutes on the 12-hour cycle. Exact target order is stored,
not regenerated on restore. No date or process-global random source enters generation.

The existing ClockFace and ClockTime geometry are reused. Practice uses 30-minute
semantic steps during dragging and for keyboard/TalkBack/buttons; Explore retains
minute movement and five-minute release snapping. Check alone creates an attempt.
Wrong checks preserve target/position and allow continued manipulation; the second
wrong check reveals a long-hand-only hint (12 for whole, 6 for half). That newly
shown hint counts as support for the next attempt, not retroactively for the check
that triggered it. A correct Check locks the clock; explicit Next advances, and the
final Next completes. Each eventual success counts toward completion; first-attempt
accuracy derives from retained attempt counts, without a score display or penalty.

The live digital readout is hidden until correct. Target semantics use the same
central bilingual prompt as display and TTS; current-clock semantics describe hand
positions rather than a hidden spoken digital answer. For example 4:30 is “Make half
past four.” / “Stelle halb fünf ein.” Support and completion use shared components.
The normal shared completion screen offers Again/Home/Replay and its existing
celebration. Again creates a fresh ID/plan only after pending progress is acknowledged.

`ClockPracticeHost` follows the established write-ahead pattern: a separate bounded,
SHA-256-checked `clock-make` journal contains actual targets, index, position, per-task
checks/wrong counts/last checked time/support, language, completion acknowledgement
and at most one pending progress event. Strict decode validates targets, balance,
results, version and pending event equality. Compare-before-replace prevents stale
writers. State and pending event commit before progress delivery; retry re-reads the
journal and redelivers the same stable event ID. Failed writes block further checks;
restore/retry stay silent. Existing Explore and other journals are unchanged.

Progress reuses ProgressRepository/ProgressCodec, with semantic submitted time IDs
such as `time.clock.h4.half`, whole/half skills and `context.time.analogue_clock`.
Only Check records attempts; completion records eight truthful per-task outcomes,
attempt/retry/support totals. The shared completion-size allowlist adds 8; the
schema-1 byte layout and existing accepted sizes are unchanged. Older app builds
cannot read new eight-task completion records; downgrade over those records is not
supported. No mastery system or manipulation-as-attempt evidence is introduced.

Explicit Listen replays the target. New-question/Again prompts and instructional
hints follow All/Questions; generic retry, positive feedback and completion automatic
speech follow All only. Off blocks all speech. Opening/restoring is silent; dragging,
navigation, language/policy changes and disposal cancel audio, and worker callbacks
cannot revive stale speech. In-flight position writes are serial and ordered before
Check, without blocking responsive movement. Pending writes finish on the worker;
physical abrupt-process-death acceptance remains distinct from atomic restore tests.

Still deferred: What Time Is It? (the next bounded Clock task), quarter hours,
five-minute/arbitrary-minute practice, Digital → Analogue, Fix/Match Clocks,
face construction and routine/calendar missions. Physical S24/Fire drag comfort,
TalkBack/D-pad flow, installed EN/DE speech and lifecycle acceptance remain open.


## Months Explore and quizzes — Phases 1–3 (2026-10-09 to 2026-10-11)

`MONTHS` is a native destination inside the existing Days & Seasons hub. Back returns
to that hub, Home uses the existing shell route, and Options/lifecycle visibility use
the same ownership conventions as Wilma and Seasons. `MONTHS_FIND`,
`MONTHS_RELATIONS`, `MONTHS_MISSING` and `MONTHS_BETWEEN` are separate quiz routes.
Between uses `activity.months.between`, `skill.months.between`, the existing
year-order learning context and an independent `months-between-session` journal.
Its semantic task identity is the middle month; endpoints derive from canonical
adjacent month IDs and remain narrated/displayed throughout the question. The
deterministic 5/10 choice session uses the existing Months quiz host, audio owner,
retry/support, completion and shared progress delivery. Its Year Wheel is an
assisted-learning route that preserves exact quiz state and returns to that question;
it records hint support without an answer attempt.

`MonthContent` owns twelve immutable January–December `month.*` IDs, full EN/DE
display/speech names, compact wheel-only labels, and meteorological season references
to existing `SeasonIds`. Its independent content 1.1 repository does not revise
CoreContent or existing journals. January is at the top of the fixed clockwise wheel;
December is adjacent. All geometry and pointer hit-testing derive from canonical order,
and the highlighted wedge, full-name readout and companion buttons derive from one
`MonthsSelection.selected` ID. The wheel requires no image assets. Four season fills,
a labelled season/month legend and a dark selected outline avoid colour-only meaning.

The scrollable surface uses shared title/support/action/text-choice components. Full
month buttons form chronological responsive rows (one to three columns, based on
available width and font scale). They expose normal button/selected semantics and
keyboard activation; the wheel is one descriptive semantic node, not twelve tiny
required assistive targets. Its compact labels are never used for TTS. Large text and
short landscape retain scrolling rather than shrinking the wheel to fit the viewport.

`MonthsSelectionStore` writes a schema-1, maximum-128-byte browsing checkpoint through
AtomicProgressStorage/AndroidAtomicCommit under `noBackupFilesDir/months-selection`.
The selected semantic ID is saved on each change on a serial worker; no randomisation,
quiz/session engine or progress event is involved. Pending writes finish on disposal.
Selection is responsive before disk acknowledgement, matching browsing conventions;
failed persistence is surfaced and disables new selections until Retry succeeds.
Invalid snapshots are preserved and reported, never silently overwritten. There is no
claim of durability for an in-flight selection before its atomic write completes.
Language and audio mode remain shell-owned settings and never change month identity.

`MonthsAudio` is only an adapter over the existing lazy DefaultAudioController and
AndroidSystemSpeechEngine. Explore selection and explicit Listen submit full month
names as manual OPTION speech. Quiz Replay, answer-option speakers, hints, feedback
and completion use the existing activity owner and All/Questions/Off policy. Opening
and restoring remain silent; leaving, backgrounding, language and policy changes
revoke speech. No new speech engine or external dependency was added.

Parent-facing text explains the German meteorological season convention; no weather
or device-date inference is performed. Find and Before/Next use the shared
`DurableSessionHost` with separate mode journals. Missing Month uses
`activity.months.missing`, `skill.months.missing` and a distinct durable journal; its
three-month sequence and gap position are encoded in each task definition, with no
second sequence-state schema. All quiz modes retain exact deterministic 5/10 plans,
language, attempts/support, silent restore and deduplicated shared progress events.
The introductory three-placement Build the Year Level 1 separately uses
`activity.months.build_year.three`, `skill.months.sequence` and its existing revisioned
durable ordering journal. Four-placement Level 2 uses
`activity.months.build_year.four`, `skill.months.sequence.four` and a separate
revision-1 write-ahead journal; it reuses `OrderedPlacement` and does not introduce a
generic sequencing framework. The level selector never forces advancement, and old
three-month checkpoints remain three-month sessions. Between, both Build the Year
levels and Months ↔ Seasons are automated-test covered; physical-device acceptance is
**NOT RUN — deferred by owner**. Six-/twelve-month sequencing, advanced Months/Seasons
transfer, adaptive progression and broader generalisation remain deferred. See
SESSION_HANDOFF.md
for evidence and limitations.

## Months ↔ Seasons matching — Phase 6 (2026-10-12)

`MONTHS_SEASONS` is a separate Months route using the existing session reducer,
`DurableSessionHost`, `MonthsAudio` policy and shared progress repository. Its stable
activity/skill/context identities are `activity.months.seasons`,
`skill.months.season` and `context.months.season_mapping`; it owns
`months-seasons-session` and revision 1. The four destination IDs and illustrations
come from the canonical Seasons catalogue; month-to-season facts come from the
existing MonthContent references. The session plan validates against CoreContent
because its selectable destinations are canonical season IDs; this does not revise
the Months content repository or other activity journals.

Each unique month target is assigned into one of four illustrated groups. Prior
correct placements remain visible; wrong assignments are retried without removing
earlier work. Sessions deterministically balance seasonal coverage in five-task
(2/1/1/1) and ten-task (3/3/2/2) rounds. The optional full month-group guide records
hint support and uses the fixed German meteorological convention. Back/Options,
language, Activity recreation and shared session recovery retain task, answer,
attempt, support and completion state; restore is silent. The four existing local
season illustrations are reused. Physical S24/Fire, TalkBack quality and audible
offline-voice acceptance are **NOT RUN — deferred by owner**; emulator checks are not
physical acceptance. Six-/twelve-month sequencing, advanced transfer, adaptive
progression and full calendar activities remain deferred.

## Interactive Seasons & Months Wheel (implemented, 2026-10-14)

`MONTHS_SEASONS_WHEEL` is a separate Months route; it does not change the existing
Year Wheel or `MONTHS_SEASONS` quiz/session/progress contracts. A stationary circular
`seasons_center.png` is composed beneath a native Canvas ring. `MonthsSeasonWheelGeometry`
uses canonical `MonthIds` and `MonthDefinition.season`: January centre −135° in Canvas
coordinates, then +30° clockwise per month. The solved boundaries therefore put
March at the 12 o'clock spring boundary, June at 3 o'clock, September at 6 o'clock
and December at 9 o'clock. Dragging and previous/next controls snap in 30° steps.

`MonthsSeasonWheelStore` owns a separate `months-seasons-wheel-v1` browsing checkpoint
with exact snapped rotation, mode, feedback, retry/support and round state. This is
unscored wheel practice, not a five-/ten-task quiz; it does not write shared progress
events or reinterpret historical journals. `MonthsAudio` owns its manual month speech,
instruction, hint and feedback under the existing offline audio policy. First open
may narrate; restore is silent. The single pointer is fixed 15° clockwise from twelve
o'clock and points radially inward to a segment centre. Selection is computed using
the same segment-centre geometry as rendering; at solved rotation it identifies March.
The pointer and central illustration remain stationary while only the ring rotates.
Gesture handlers refresh at each snapped rotation. Interrupted snap animations end
at a geometry-derived exact multiple of 30°; releasing a short drag also requests a
snap when the selected month has not changed.

Explore adds an optional `MonthsWeatherOverlay`, separate from the unchanged PNG
and ring. It clips native Canvas effects to the circular centre and canonical season
quadrant; Match never composes weather or its month–season labels. One draw-only
12-second clock drives at most 24 deterministic particles. A cancellable 160/240 ms
fade replaces one scene rather than stacking effects. Leaving Explore, hiding weather,
or leaving the screen disposes the clock; non-resumed lifecycle or system animator
scale zero uses a static frame. System-scale changes are observed while visible.
Manual weather speech uses `MonthsAudio`; month/condition changes cancel old speech
and do not auto-narrate intermediate drag positions.

The existing checkpoint directory is retained. Writers now use `MSW2`, appending
weather visibility and an optional validated condition override; readers accept
`MSW1` unchanged with visible/default weather. Overrides reset when the selected
month changes. Language is still owned by shared settings. No quiz/progress schema
changes; installing an older app over an MSW2 checkpoint is not supported.

## Owner clock presentation feedback — 2026-10-10 (draft, validation pending)

The shared Explore/Make This Time clock face draws minute numbers 0–59 in an outer
ring, with larger bold five-minute landmarks and an inner green 1–12 hour ring.
The supplied dinosaur outline green (#284F26) and dragon outline red (#7A1D18) link
face numbers, corresponding hand lines, digital hour/minute spans and labelled
short-hour/long-minute legend. Colour is reinforced by words and hand length.
Minute labels have a white halo where decorative artwork crosses the ring. They
remain canvas decoration inside the single existing accessible clock target.
Practice still exposes digital time only after a correct Check. The semantic time,
drag geometry, snapping, task selection, speech, attempts and persistence are unchanged.
Narrow-screen label readability and overlap at representative times require rendered
EN/DE large-text portrait/landscape review before declaring visual acceptance.

## Pattern Builder starter (2026-11-10)

`learning/patterns` owns frozen semantic tasks, editable repeated-symbol
construction and three level-specific write-ahead journals. PatternBuilder cannot
reuse the distinct-item constraint of SequenceAssembly/OrderedPlacement: AAB
intentionally repeats one symbol. Those existing sequencing contracts stay strict.
AtomicProgressStorage, the shared ProgressRepository and lazy audio controller are
reused; no universal game/persistence framework or runtime web dependency is added.

The Activity-scoped owner serializes disk work, retains exact tasks/choices/edits,
reconciles language and rejects late results from another level. PATTERN_CHOOSER
and PATTERN_GAME store a validated ab/aab/abc argument in shell saved state;
Options retains it and invalid values return safe Home. New tasks can narrate;
restoration/return is silent. The shared completion screen/balloons own only
presentation, with existing route/foreground/audio sound guards. Evidence and
physical acceptance status are in the [review](docs/pattern-builder-2026-11-10/README.md).

## One More / One Less (2026-11-11)

`learning/quantitychange` owns typed mode/range/task semantics and a pure bitmask
construction reducer, using canonical Vocabulary animal IDs and existing number
IDs. Four bounded write-ahead journals reuse atomic storage/shared progress with
exact masks, up to 100 undo states, frozen plans, support and pending events.
The Activity-scoped owner confines hosts to one worker, guards late configuration
results and speech epochs, restores silently and retains a saved round's length.
Existing counting/bonds journals, progress codecs and preferences remain compatible.

The large shell composable reached the JVM method-size limit while adding routes.
Six Quantity Change/Pattern/Memory chooser/game branches now render in the private
`ConstructionActivities` composable with explicit screen/padding/language inputs.
Navigation/lifecycle/persistence still belong to the existing shell; this is a
bounded rendering extraction, not a new router. Actual existing-game routes and
bilingual Home are included in the selected regression run. Current evidence:
[review](docs/one-more-less-2026-11-11/README.md).


## Number Stories (2026-11-16)

`learning/numberstories` owns structured facts, reducer, checksummed per-config
write-ahead journals and shared-controller audio. `ui/numberstories` owns the
worker-confined Activity owner and native chooser/board. `QuantityWork` now has a
second genuine consumer and shares only mask validation, reversible toggles and
bounded Undo with One More / One Less; that activity's v1 wire format is unchanged.
NUMBER_STORIES_CHOOSER/GAME use validated saved mode/limit arguments. Construction
routes stay in the private shell renderer to preserve the JVM method-size limit.
Storage, speech policy, progress codec and balloon presentation remain shared.

Implementation and validation: [Number Stories review](docs/number-stories-2026-11-16/README.md).

## Same Amount (2026-11-20)

`learning/conservation` owns the pure comparison/move reducer and two bounded checksummed write-ahead journals. `ui/conservation` owns native chooser/board and worker-confined lifecycle/audio coordination. A move atomically clears one occupied place and fills one empty place; the count never changes. Selection, answer, masks, Undo, support and pending progress survive restoration. Existing QuantityWork contracts/journals stay unchanged. Shared QuantityObjects extracts reviewed dinosaur/apple count nouns for Number Stories and this genuine second consumer; old StoryScene names and strings remain compatible. The board decodes its active object once through BundledArtworkCache and shares the resulting bitmap across Before/Now. A loading/retry view blocks answer input until that bitmap is ready, preventing partially drawn groups after recreation.

Implementation and current verification: [Same Amount review](docs/same-amount-2026-11-20/README.md).


## Longer / Shorter (2026-11-23)

`learning/length` owns a pure typed direct-comparison reducer, seeded frozen 5/10 plans, LNC1 checksummed write-ahead host and shared-controller audio. `ui/length` owns the single native LENGTH_COMPARE route, fixed strip board and serialized owner. The independent `length-comparison-session` journal preserves lengths, colours, positions, selection, Undo, answers/support and pending shared events. Fresh restore is silent; async speech is invalidated on hiding/language changes. Existing quantities and journals remain compatible.

Implementation and verification: [Length comparison review](docs/length-comparison-2026-11-23/README.md).


## Order by Length (2026-11-25)

LENGTH_ORDER is a separate native route and owner in learning/length and ui/length. LengthOrderWork structurally adapts the existing SequenceAssembly free construction/removal/Check model; it does not change Wash Hands. Independent LNO1 write-ahead storage in length-order-session retains plans, ordered strip IDs, Undo, assessments, support and pending shared events. Schema1/content1.1/activity revision1. The comparison route and LNC1 journal remain compatible. Both activities now call the same unchanged Canvas strip drawing math.

Implementation and local validation: [Order by Length review](docs/length-order-2026-11-25/README.md).


## One and Many — 2026-12-17

`learning/grammar/NounNumberContent` supplies authored everyday noun-number phrases
and deterministic choice plans. `NounNumberViewModel` reuses DurableSessionHost,
atomic storage/shared progress and the existing owned AdditionAudio adapter; no new
audio or journal framework. Explore creates no quiz journal or assessment. Practice
opens `noun-number-session` with the unchanged durable-choice format. Six canonical
pictures load off Main through the shared bounded artwork cache, publish on Main,
and gate answers until available; missing pictures have an explicit retry.

NOUN_NUMBER_LEARN/PRACTICE save a validated vocabulary ID and plural count (2/3) in
the shell Bundle. Options retains origin and exact work. Practice Back returns to
Learn; Learn Back returns Home. New owners restore practice silently. Rendering is
a separate composable to avoid the shell dispatcher's JVM method-size limit.
[Implementation and validation](docs/noun-number-2026-12-17/README.md).


### Say it first — 2026-12-17

NOUN_NUMBER_SAY adds unscored recall opportunities inside One and Many. A pure
NounSayState/reducer holds canonical word, 2/3 group, one/many phase and reveal
flag. The existing shell Bundle saves these together (two additive phase/reveal
keys); no new journal or progress schema. Actions carry the rendered state so
stale/repeated events cannot change another picture. Options/recreation restore
phase and reveal silently. The existing NounNumber owner/audio/cache serves this
route; model audio requires an explicitly revealed state. Recognition's journal
and frozen content remain unchanged. [Review](docs/noun-say-2026-12-17/README.md).


### School Start and Vocabulary media boundaries — 2026-12-20

`SCHOOL_START_HUB/JOURNEY` add one bounded native feature delegate. The shell owns
versioned pack/word/stage/reveal browsing state in its Android Bundle; Options and
framework recreation preserve it silently. Invalid saved journey combinations
return safely Home. New School Start entries open the hub; a fresh app task retains
the normal Home launch. SchoolStartViewModel owns only
worker-loaded canonical art through the shared bounded cache and lazy owned audio;
it has no journal, Vocabulary owner access or progress repository. Rendered-state
comparison rejects stale actions. No global navigator or lesson engine is added.

Vocabulary shares the essential-art rule between UI and owner: FIND requires every
current candidate, NAME only its target. Explicit artwork retry reopens failed loads
and retains successful bitmaps without changing the saved round. Hidden Vocabulary
owners defer language writes until shown again, then reconcile silently.
[Implementation and evidence](docs/school-start-2026-12-18/README.md).

## Spatial Copying — 2026-12-22

School Start's bounded 2×2 copying activity uses a task-specific pure reducer,
`SpatialCopyHost` atomic journal/outbox and `SpatialCopyViewModel` worker/audio owner.
A full rendered state accompanies gestures, rejecting stale edits at both owner and
host boundaries. Explicit checked arrangements alone create attempts; completion
waits for child-controlled continuation and shared event acknowledgement. The
`SPC1` journal retains frozen models, board/selection/history, last checked work,
support and visible helper state. `LearningShape`/`ShapePicture` are now shared with
Pattern Builder through its compatible `PatternShape` alias. Existing journals
and progress schema stay unchanged. [Scope and validation](docs/spatial-copy-2026-12-22/README.md).

## Adult-led companions — P6 — 2026-12-22

`TogetherContent` references existing art, bag/dressing models and canonical School
Skills phrases. A bounded pure flow retains idea/phrase/model visibility/pause in
versioned shell Bundle state. `TogetherViewModel` owns manual lazy speech only;
there is no journal/progress/observation dependency. `CompanionCard` is shared with
the existing bag Do together stage without changing its tags/readiness/audio policy.
[Scope and verification](docs/together-companions-2026-12-22/README.md).
