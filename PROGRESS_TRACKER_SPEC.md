# Progress Tracker Specification

## Memory Pairs evidence (2026-11-09)

One completed two-card selection records a shared attempt; first flips, repeated
clicks, listening and modelling never fabricate an attempt. Picture pairs use
`skill.memory.picture_pairs`; numeral ↔ quantity uses
`skill.math.number_quantity_pairs`. Context identifies mode and 2/3/4-pair board.
Mismatches record the selected relationship without child-facing negative scoring.
Successful matching records cumulative Replay/Hint support for that relationship;
completion is deduplicated through the same repository, including two-pair boards.
Two-pair completion extends the existing codec allowlist without a wire-format
change. New code reads previous progress; downgrading to an older reader after
writing two-pair completion evidence is unsupported. Per-card exposure counts remain in the board journal; no shared exposure-event
schema or parent dashboard is introduced. Do not infer vocabulary production,
reading skill, generalised memory mastery or speed-based ability from this game.


## Goal
Answer:
1. What has Basti practised?
2. What can he do reliably?
3. What needs more practice?
4. What should the app offer next?

Local/offline only. No account, cloud analytics or comparison with other children.

## Track skills, not just activity scores
Example hierarchy:

Language:
- naming
- adjective+noun
- subject+verb
- full_sentence
- describe_picture
- answer_where
- answer_why
- retell_story

Listening:
- one_step_instruction
- two_step_instruction
- three_step_instruction
- spatial_instruction
- delayed_instruction
- inhibition_instruction

Letters:
- identify_animal_written_initial (written grapheme matching; retain the selected language and do not infer phoneme knowledge)
- recognise_D
- sound_D
- initial_D
- uppercase_lowercase_D

Numbers:
- recognise_1_to_10
- count_1_to_10
- subitise_1_to_3
- subitise_1_to_5
- more_less
- addition_to_5
- addition_to_20 (separate challenge skill; totals 6–20)
- subtraction_within_5 (take-away facts, including zero remainder)
- addition_mixed (separate skill for balanced within-5 and within-20 rounds)
- make_5 (complete a five-frame number bond)

Spatial:
- in
- on
- under
- behind
- beside
- between
- left
- right

## Parent-facing states
- New
- Learning
- Practising
- Going well
- Secure
- Ready for more

Avoid negative labels like weak/bad/behind.

## Suggested per-skill data
- attemptCount
- independentSuccesses
- successWithReplay
- successWithHint
- incorrectAttempts
- lastPractised
- recentResults
- difficultyLevel
- contextsSeen
- languagesSeen
- optional parentHelpUsed

Do not use response time as a simple quality score.

## Independence
Differentiate:
- correct immediately
- correct after replay
- correct after visual hint
- correct after parent help

Support is not failure.

Native Animal Actions records animal/action recognition through the shared choice
session host. Opening Learn this verb records hint support before returning to the
same task. Pronunciation controls, watching a lesson and imitating an animal do
not create correctness evidence or speech-production/mastery claims. Old web scores
are not converted into invented native attempts.

Concrete Build 5/Build 10 use separate `skill.math.number_bonds.build_5` and
`skill.math.number_bonds.build_10` identities. Adding/removing an egg creates no
attempt. Check records the constructed total, selected language, attempts and
Replay/Help support; a supported success remains success. Completion is deduplicated
through the existing repository. Keep these contexts separate from choice-based
Make 5 and Dinosaur Counting Tray; do not infer generalised mastery from filling a
fixed frame.

For Dinosaur Counting Tray, tapping an object into or out of a space is an in-progress
manipulation and creates no attempt event. Pressing Check records the current count
as correct or incorrect. Replay and Help are attached as support to the checked
attempt; completing a round emits the normal completion event. This keeps exploratory
touches from inflating practice counts and does not infer mastery.

School Skills phrase-round attempts record recognition of an authored phrase in its
scenario prompt. They do not imply that the child used that phrase in real life,
preferred it, or has a social/emotional competency. Phrase examples are possibilities,
not universal correct responses; keep this activity's skill separate from classroom
behaviour, speech production or help-seeking mastery.

The separate classroom-actions round records matching a spoken/written classroom
instruction to its illustrated action. It does not record physical task completion,
independence, classroom compliance or a generalised ability to follow instructions.

The two-actions-in-order challenge records matching an authored ordered instruction pair
to a pair of action pictures. Keep its sequence skill and saved activity identity
separate from one-action recognition; it does not prove real-world action performance.

The three-actions-in-order challenge applies the same boundary to an ordered triple.
Progress records selecting a picture sequence, not completing the classroom actions.

Classroom Helper first requires selecting the authored item in the prompt, then records
the chosen destination. Wrong-item exploration is not an attempt event; destination
choices are. This evidence describes interaction with the app board only, not moving
real objects, independence or classroom performance.

## Generalisation
A skill should only become Secure after success across multiple genuinely varied contexts, not repeated success with one memorised object pairing.

Use **interest first, ordinary context next**. For “under”, for example:
- dinosaur egg-tree
- snake-rock
- pencil-book
- shoe-chair
- crocodile-bridge

Track context IDs explicitly so repeated success in one pairing cannot by itself mark the skill Secure.

## Spaced review
Bring secure skills back periodically:
- next day
- several days later
- following week

## Recency weighting
Recent results should matter more than old mistakes.

## Speaking progress
Avoid automatic pronunciation scoring initially.
Track:
- attempted
- word
- short phrase
- sentence
- longer description

No recording storage required.

## Parent observation
Optional:
Seen outside app ✓

## Universal support ladder
Use the same broad support progression where applicable:
1. independent attempt
2. replay
3. subtle visual/verbal hint
4. stronger model/help
5. optional parent help

Support is not failure. Record the least-supportive level needed for a successful attempt and avoid harsh Wrong/Fail framing.

## Suggested Focus
Recommend only 3–4 current areas, e.g.:
- two-step spoken instructions
- “between”
- describing pictures with a verb
- quantities 4–5

## Today’s Adventure
Daily mix:
- 1 confidence task
- 1 focus task
- 1 communication task
- 1 game/reward task

## Parent dashboard
Show useful change and next steps, not grades, comparisons or vanity totals.

Prefer summaries such as:

**Going well**
- one-step instructions
- quantities 1–5
- under / next to

**Suggested focus**
- two-step instructions
- between
- describing actions

Useful trends can say things like “Needed Replay less often for two-step instructions this week.” A headline such as “723 questions answered” should not be the main measure of progress.

## Implementation direction
Establish a minimal shared progress event/storage layer immediately after the native content/session foundation, before many new native activities are built. The first version does not require the full parent dashboard.

Minimum early event data:
- stable skill ID
- outcome/result
- support level
- context ID
- session/event ID
- local persistence
- deduplication

Example:

```text
skill.spatial.under
independent_success
context = crocodile_bridge
```

Prefer shared native Kotlin models:
- SkillDefinition
- SkillProgress
- AttemptRecord
- ContextExposure
- ActivityResult
- ParentObservation

Every future activity should report progress through the same API so longitudinal data is collected from the start instead of retrofitted later.

## Implemented native event storage (schema 1)

The first implementation is `learning/progress`, separate from legacy WebView progress/recovery. It is an unwired foundation for native activities, not a dashboard or adaptation system.

- `AttemptEvent` records typed session/activity/content-version origin, task instance/definition, skill, context, difficulty, canonical chosen content ID, EN/DE language, correct/incorrect outcome, attempt number and Replay/hint/parent-help support. Retry count derives from attempt identity; support is not an incorrect outcome. No display text, personal profile, device identifier or response-time score is stored.
- `CompletionEvent` records final evidence for five- or ten-task quiz rounds, or bounded ordering sequences of three Months, four Seasons, seven weekdays and eight Clock targets, including outcomes, attempts/retries and support. Completion is separate from correctness. Final evidence does not invent missing attempt history or assign the final screen language to earlier tasks. Abandonment/interruption is not represented as completion or failure.
- Attempt keys derive from session/task ordinal/attempt number; completion keys derive only from session ID, never delivery number. IDs must never be recycled. Identical delivery returns the original record; conflicting payloads or reused sessions with different activity/content versions fail explicitly.
- `StoredProgressEvent` adds a monotonically increasing acceptance sequence and injected-clock timestamp at first acceptance. Sequence, not wall-clock sorting, defines stable order when the clock changes. These are acceptance times, not precise interaction/reaction times.
- `ProgressRepository.append/read` returns typed success/failure. `ProgressQuery` supports combined skill/session/activity/event-kind filters, chronological or newest-first order and a bounded limit. Skill filtering includes relevant completion summaries; callers must not count summaries as extra attempts.

`FileProgressRepository` uses a deterministic binary snapshot, schema version 1, with a checksum and strict field/count/enum/reference-shape validation. The store is bounded to **10,000 events / 16 MiB**. Capacity exhaustion is explicit; no silent pruning occurs. Reads and writes reject corrupt, truncated, unknown-schema/record or extra-field data without partial results, reset or overwrite. There is no automatic schema migration yet; a future incompatible change requires an explicit tested migration. Historical semantic references remain readable without requiring today's content catalogue.

`AtomicProgressStorage` serializes read/deduplicate/write using process and file locks, syncs a temporary file, atomically replaces the data file, then syncs the directory. An abandoned temporary file is ignored. Failures before or after replacement are explicit; retrying the same event reconfirms durability without adding a record. `AndroidProgressRepository.create` supplies Android atomic rename/directory sync and private `noBackupFilesDir/native-progress` storage. Android excludes this location from [Auto Backup](https://developer.android.com/identity/data/autobackup); no cloud integration is added. Blocking repository operations belong on a worker thread. The bounded whole-file implementation is intentionally small; larger history/query needs should trigger a measured storage migration rather than raising bounds indefinitely or moving history into settings.

`SessionProgressRecorder` validates the existing reducer's `RecordAttempt` and `Complete` effects against the frozen plan. It maps persistence success (including duplicate success) to the current completion-delivery acknowledgement. Failure remains retryable with the original logical event key. The host dispatches acknowledgements to its serialized session owner; the reducer performs no I/O. Restored pending completion can explicitly retry with a new delivery number but the same stored completion identity. Restoring an acknowledged session does not emit completion again.

Integration is still required: hosts must retain failed attempt effects, perform worker-thread writes and coordinate checkpoints/delivery before discarding effects. Session snapshots are not a durable outbox; process death before an effect reaches storage can lose that undelivered attempt. This foundation does not claim crash-safe delivery of effects that were never submitted. No activity, reward persistence, retention UI, dashboard or legacy behavior is changed. Real Android process/filesystem and backup-policy acceptance remains outstanding.

### First delivery integration: native Prepositions

Native Prepositions now uses the repository through `SessionProgressRecorder`. Its activity-specific write-ahead journal atomically retains the next exact checkpoint and pending event before publishing an accepted answer/completion. The journal remains until idempotent delivery succeeds and the acknowledgement/removal is itself saved. Retry re-reads disk after an uncertain write. See NATIVE_ARCHITECTURE_SPEC.md for ownership, bounds and failure behavior. This resolves the undelivered-effect gap for accepted transitions in this route only; other future hosts still need a delivery contract. No dashboard, reward records or legacy import is added. Physical process interruption and normal signed-upgrade persistence checks remain required.

### Follow Instructions introductory evidence (2026-10-14)

Level 1 keeps `activity.follow.instructions` and `skill.listening.one_step`, its
historical journal and stable task IDs. New rounds use revision 4/content 1.4;
revision 1–3 checkpoints retain their original meaning. Level 2 uses
`activity.follow.instructions.two` (revision 1), `skill.listening.two_step`,
`context.follow.animal_order` and its own `follow-instructions-two-session` journal.
Its task identity encodes the ordered pair. A first correct tap advances only the
step; the correct event and one completion record are emitted only after the second
target is selected in order. Incorrect taps create ordinary attempt evidence;
replay/hint use is retained as support and is not scored as failure. The frozen
two-step state and pending event restore without changing the one-step journal or
shared progress schema. No mastery or generalisation claim follows from this
single animal context.

## Wilma delivery integration (2026-09-22)

Native Wilma recognition and before/after use the shared durable session host. Ordering emits the existing typed AttemptEvent per placement attempt and CompletionEvent with seven canonical placement records. The only event-model/codec extension accepts seven completed steps in addition to five/ten; schema-1 field layout, stable dedupe keys and existing records remain unchanged. Upgrade reads existing records without rewriting their meaning. Older app versions cannot read the newly permitted seven-step completion and fail closed; downgrade over such data is unsupported.

The ordering host retains both final-placement and completion effects before accepting completion and removes them only after deduplicated delivery and durable acknowledgement. Failed/uncertain writes are retryable on reopening/Retry with the same identities. Explore day taps are not progress; returning to Learn from active practice records support. No mastery classification, dashboard, rewards, date/device metadata or cloud behavior is added.


### Seasons cycle/ordering integration (2026-09-23)

Next/Before use the existing session recorder and durable host; Build the Year records existing typed attempt events and one completion with four canonical placement records. The model/codec now permits four completed steps as well as five/seven/ten. Schema-1 layout and dedupe identities are unchanged, and existing records remain readable. Older app builds cannot read the newly allowed four-step completion; downgrading over these records is unsupported. Ordered progress remains distinct from score/mastery; Replay/Help are support, not incorrect attempts. The activity-specific journal retains final placement and completion until durable acknowledgement, preserving the same IDs after restore/retry. Explore does not create correctness events.


### Months Build the Year evidence (2026-10-12)

The introductory three-placement activity is `activity.months.build_year.three`,
revision 1/content 1.1, using `skill.months.sequence` and
`context.months.year_order`. Each position has a stable task identity tied to the
sequence's first month. Incorrect placements are recorded attempts; Replay and Help
are support, not attempts. Completion retains all three final outcomes, retries and
support. Existing Months quiz identities and journals remain unchanged. Its separate
write-ahead journal preserves the exact cyclic sequence, shuffle, partial state and
pending progress delivery for silent restoration/retry.

The completion model/codec allowlist now includes three tasks without changing the
schema-1 field layout or existing deduplication IDs. Older app builds do not accept
three-task completions; downgrade across this new progress evidence is unsupported.

### Four-month Build the Year Level 2 evidence (2026-10-14)

Level 2 records through `activity.months.build_year.four` revision 1,
`skill.months.sequence.four` and `context.months.year_order`, with a dedicated
`months-build-year-four-session` journal. Task definitions are stable per cyclic
window start; each completed task retains its four canonical final placements,
attempt/retry and support evidence. Its state and pending writes restore independently
from Level 1. No existing Months or Seasons identity is reinterpreted. The shared
completion representation already supports four-task completions; this addition does
not alter its schema or deduplication layout.

### Months Between evidence (2026-10-12)

Between uses the shared choice-session event contract with the separate
`activity.months.between` and `skill.months.between` identities and the existing
`context.months.year_order`. The semantic target is the month between the two
visible consecutive endpoints. A Year Wheel visit records hint support, not an
attempt; replay also remains support rather than an answer. Wrong answers and
supported correct answers retain their ordinary attempt evidence. Its journal is
independent of Find, Before/Next, Missing Month and Build the Year. No mastery or
adaptive progression is inferred by this introductory level.

### Months ↔ Seasons matching evidence (2026-10-12)

Introductory grouping records through the shared choice-session progress contract as
`activity.months.seasons` / revision 1, `skill.months.season`, and
`context.months.season_mapping`. Stable task definitions identify the target month;
the selected canonical season ID is the recorded choice. Incorrect assignment,
successful retry, Replay and guide/hint support are preserved in attempt/completion
evidence. It has a dedicated `months-seasons-session` journal and does not alter
historical Months or Seasons identities, records or journals. No adaptive mastery or
cross-context generalisation is inferred.

### Clock Make This Time evidence (2026-10-08)

`activity.time.clock.make` revision 1/content 1.1 records only explicit Check
submissions, using `skill.time.clock.make.whole` / `.half` and
`context.time.analogue_clock`. Submitted semantic times retain hour and whole/half
position; drag/button adjustments are not attempts. The second wrong check reveals
a minute-hand hint for subsequent checks. Final completion preserves all eight
target-specific results, attempts, retries and support. First-attempt accuracy can
be derived separately from eventual success; neither is labelled mastery.

The completion model/codec allowlist adds eight tasks to four/five/seven/ten,
without changing schema-1 encoding or dedupe IDs. Existing progress remains readable;
older app builds do not accept new eight-task completions (downgrade unsupported).
The separate write-ahead Clock journal retains failed delivery for idempotent retry.
Explore still creates no correctness evidence. See NATIVE_ARCHITECTURE_SPEC.md.

### Rainbow Order evidence (2026-10-24)

Rainbow Order uses `activity.colours.rainbow_order` revision 1/content 1.1,
`skill.colours.rainbow_sequence`, and distinct Starter/Full task definitions and
contexts. Starter contains four positions (Red, Yellow, Blue, Violet) with the
complete seven-band model visible; Full contains all seven conventional
positions. Because the shared support schema has no “model visible” field,
Starter attempt and completion evidence uses `SupportUse.hint=true` for each
assessed position. This conservative existing representation prevents Starter
from being recorded as unsupported independent seven-colour mastery. Full only
records hint support when Help is requested. Replay is persisted support metadata
but does not create an attempt.

Each accepted placement produces an attempt event. Completion contains exactly
the four or seven assessed tasks, preserving actual attempts, retries and support.
The activity-owned RBO1 write-ahead journal persists pending events until the
Progress Repository accepts them; stable attempt/session event IDs make recovery
idempotent. Starter and Full journals are independent and do not reuse or migrate
any existing Colours journal. Rainbow Explore remains unscored. No shared progress
schema or deduplication format changed.

## Pattern Builder evidence (2026-11-10)

Separate skill.reasoning.pattern.ab/aab/abc identities record checked pattern
extensions, using actual context.patterns.animals/shapes contexts. Placing,
removing, undoing and pronouncing pictures creates no attempt. An incomplete
Check or repeated unchanged incorrect Check also creates none. A complete changed
Check records the ordered submitted group, selected language and cumulative
Replay/Hint support. Correct work locks; explicit Next and pending-write recovery
deliver one shared completion event for the existing 5/10 round lengths.

Help names the repeating group without awarding success. Do not infer reading,
shape naming, generalised reasoning mastery or real-world transfer from this
bounded extension task. No new progress wire format, dashboard, scoring scheme
or activity-specific progress repository is introduced.

## One More / One Less evidence (2026-11-11)

Separate `skill.math.one_more.within_5/within_10` and
`skill.math.one_less.within_5/within_10` identities record checked relative quantity
construction. Context identifies the canonical animal. Unscored taps, Undo and
Help never fabricate attempts or a successful model. Only Check with a changed
quantity records a semantic number response; zero is valid. Replay/Hint support
is retained on attempts and shared deduplicated 5/10 completion. Evidence means
constructing a relative quantity in this app, not generalised maths mastery or
proof of counting aloud, reading numerals or obeying an action instruction.


## Number Stories (2026-11-16)

Number Stories uses separate
`skill.math.number_stories.{add|take_away}.within_{5|10}` skills and matching
activity identities. Context identifies pond/dinosaur or picnic/apple. Only a
changed checked count creates an attempt; edits, Undo and listening create no
assessment result. Equivalent rearrangements of the last wrong count cannot
resubmit it. Support stays attached; completed rounds deliver deduplicated normal
5/10-task evidence through the existing write-ahead outbox. No speech scoring or
claim of generalised real-world skill.

Implementation and validation: [Number Stories review](docs/number-stories-2026-11-16/README.md).

## Same Amount (2026-11-20)

Only changed checked relations produce attempts. SAME tasks report `skill.math.quantity_conservation.within_{5|10}`; changed tasks report `skill.math.quantity_change_comparison.within_{5|10}`. Context identifies dinosaur/apple; content responses are quantity.fewer/same/more. Moving, selecting, Undo and listening are unscored; support persists across retries. Completion uses shared deduplicated 5/10-task evidence. A correct answer does not establish that the child moved objects, used one-to-one matching or mastered conservation generally.

Implementation and current verification: [Same Amount review](docs/same-amount-2026-11-20/README.md).


## Longer / Shorter (2026-11-23)

Longer / Shorter records only explicit changed comparison checks after both starts align. `activity.math.length_comparison` revision1 uses `skill.math.length.direct_comparison` and `context.math.length.strips`, with task IDs from the frozen ordered length pair. Palette and translation do not change the semantic task. Selection, alignment/movement and Undo are exploratory, not additional attempts. Replay/Help support accompanies checked evidence. Idempotent shared 5/10 completion follows final Next; no movement proficiency, ruler skill or generalised measurement mastery is claimed. Accessibility descriptions expose equivalent internal drawing lengths in comparison units; nonvisual measured comparison is not proof of visual discrimination.

Implementation and verification: [Length comparison review](docs/length-comparison-2026-11-23/README.md).


## Order by Length (2026-11-25)

activity.math.length_order revision1 reports skill.math.length.order_three in context.math.length.strips. One explicit Check of a complete changed three-strip order emits one whole-order AttemptEvent. Per-position guesses, placement, removal and Undo are unscored. Replay/Help support persists, and final Next emits deduplicated 5/10-task completion through the existing shared progress store. Correct order does not prove ruler skill or generalised measurement. Accessibility descriptions expose internal comparison lengths, so nonvisual measured ordering is not visual-discrimination evidence.

Implementation and local validation: [Order by Length review](docs/length-order-2026-11-25/README.md).


## Noun-number recognition evidence — 2026-12-17

Only explicit picture-choice submissions in One and Many create attempts through
the shared durable choice host. Skills are `skill.language.noun_number.singular`
and `.plural`; context identifies the canonical everyday object, and the normal
event language preserves EN/DE evidence separately. Explore/listening/speaking
invitations create no attempt or expressive-language evidence. Replay/Help and
returning from unsolved practice to Learn retain existing support accounting.
Completion is deduplicated. Recognition within six nouns/counts 1–3 does not prove
spoken plural production, reading, generalisation or mastery of other plural rules.
[Review](docs/noun-number-2026-12-17/README.md).


### Say it first is unscored — 2026-12-17

Advancing, revealing, hiding and listening in Say it first create no attempts,
completion records, participation claims or expressive-language mastery evidence.
The app cannot establish that the child spoke or used a correct plural. Existing
picture-recognition evidence stays separate; its plan/progress is not rewritten
by recall-mode actions. The established return-to-Learn hint accounting and
language policy still apply to that recognition journal.
[Review](docs/noun-say-2026-12-17/README.md).


### Unscored School Start — 2026-12-20

School-bag Listen, Say/reveal/model-listen and adult companion navigation create
no assessment attempt, completion or independent-packing claim. Bundle browsing
state is not progress. Future assessed tasks must use shared skill evidence with
explicit task definitions; no isolated readiness score or medical screening model.
The journey cannot mutate Vocabulary selection or its existing journals. Hidden
Vocabulary language reconciliation is deferred until that activity returns.
[Review and preservation checks](docs/school-start-2026-12-18/README.md).

## Spatial Copying evidence — 2026-12-22

`activity.reasoning.spatial_copy` revision 1/content 1.1 writes only explicit checked
arrangements to `skill.reasoning.spatial.copy_2x2` in `context.spatial_copy.shapes`.
The full model remains visible, so evidence conservatively carries `hint=true`.
Moving, selection, Undo and Help/companion navigation do not create attempts.
The separate journal durably retains pending events and deduplicates attempt and
5/10 completion identities. Opening the companion does not infer parent-help use
or successful motor/physical execution. No handwriting/readiness/recall score is
introduced. [Implementation and evidence](docs/spatial-copy-2026-12-22/README.md).

## Try together is unscored — P6 — 2026-12-22

Companion navigation, model reveal, phrase listening, pause/resume and Finish are
browsing actions. They emit no attempts, completion, parent observation, readiness
or motor/attention evidence. Android saved-task state retains visible choices only.
Existing Helpful Phrases recognition evidence keeps its prior meaning/identity;
role-play does not change it. [Review](docs/together-companions-2026-12-22/README.md).
