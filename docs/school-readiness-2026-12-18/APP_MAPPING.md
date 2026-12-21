# Current app coverage and school-readiness opportunities

Source baseline: `3f6f151`. The independent senior engineer agent checked this
mapping against native curriculum implementation. It describes opportunities for
practice, not evidence that Basti has mastered a domain or a medical interpretation
of any state's examination.

| Area | Already implemented | Useful expansion / evidence limit |
| --- | --- | --- |
| Understanding German | Vocabulary, Prepositions, animal instructions and classroom actions/placements | Use known words in another context or with real objects. A particular picture choice is not broad comprehension evidence. |
| Speaking German | 81-scene Tell Me, questions/models/parent expansions; Say it first; spoken examples; 53 verb lessons | Word → useful detail → action/location sentence → short retell. Free speech remains optional and unscored. |
| Phonological awareness | Written initial matching across 19 animals | Genuine sound-play gap: language-specific syllables/rhyme/listening with reviewed audio. Written initials do not establish sound awareness. |
| Auditory memory / following instructions | Animal one-/two-step tasks; school one-, two- and three-action sequences; Classroom Helper | Explicit hear-then-act/cue modes and real-object companions. Existing picture-sequence recognition is not proof of remembered real action. |
| Early quantities | Subitising, numeral/quantity, comparison, counting tray, bonds/build 5/10, add/take-away, number stories, conservation, length | Already broad. Vary materials and daily use; do not make higher numerals the main readiness target. |
| Visual perception / copying | Sorting, matching, Memory Pairs, AB/AAB/ABC patterns, shapes and length ordering | Spatial-layout copying plus paper/block companions. Screen success does not demonstrate pencil control. |
| Gross movement | Illustrated/animated action vocabulary | No dedicated real-world motor practice/assessment found. Adult-led invitations can guide movement, not judge it from taps. |
| Attention / self-regulation | Untimed short tasks, explicit continuation, Replay/Help, memory/pattern activities, break-request language | Predictable turn-taking and a calm break/return routine. Completion is not an attention diagnosis. |
| Self-advocacy / independence | Five helpful phrases, classroom placement, Wash Hands sequencing | Role-play actual choices and extend dressing/packing/tidying contexts. Picture order is not routine independence. |

Implementation references:

- [VocabularyContent](../../app/src/main/java/com/bellfamily/bastischool/learning/vocabulary/VocabularyContent.kt),
  [NounSay](../../app/src/main/java/com/bellfamily/bastischool/learning/grammar/NounSay.kt),
  [VerbContent](../../app/src/main/java/com/bellfamily/bastischool/learning/verbs/VerbContent.kt).
- [TellMeFlow](../../app/src/main/java/com/bellfamily/bastischool/learning/tellme/TellMeFlow.kt),
  [scene catalogue](../../app/src/main/java/com/bellfamily/bastischool/learning/scenedescription/BundledSceneDescriptions.kt),
  [LettersContent](../../app/src/main/java/com/bellfamily/bastischool/learning/letters/LettersContent.kt).
- [FollowContent](../../app/src/main/java/com/bellfamily/bastischool/learning/follow/FollowContent.kt),
  [SchoolActionsContent](../../app/src/main/java/com/bellfamily/bastischool/learning/schoolskills/SchoolActionsContent.kt),
  [SchoolActionSequenceContent](../../app/src/main/java/com/bellfamily/bastischool/learning/schoolskills/SchoolActionSequenceContent.kt),
  [SchoolActionTripleContent](../../app/src/main/java/com/bellfamily/bastischool/learning/schoolskills/SchoolActionTripleContent.kt),
  [ClassroomHelperContent](../../app/src/main/java/com/bellfamily/bastischool/learning/schoolskills/ClassroomHelperContent.kt).
- [PatternBuilder](../../app/src/main/java/com/bellfamily/bastischool/learning/patterns/PatternBuilder.kt),
  [MemoryPairs](../../app/src/main/java/com/bellfamily/bastischool/learning/memory/MemoryPairs.kt),
  [SchoolSkillsContent](../../app/src/main/java/com/bellfamily/bastischool/learning/schoolskills/SchoolSkillsContent.kt),
  [WashHands](../../app/src/main/java/com/bellfamily/bastischool/learning/washhands/WashHands.kt).

The proposed first slice and Brandenburg context are in the [research proposal](README.md).
