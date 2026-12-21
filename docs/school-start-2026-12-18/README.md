# School Start — first milestone

Implementation began 18 December and continued 20 December 2026 from `3f6f151`.
Scope follows the owner-approved [Brandenburg delivery plan](../school-readiness-2026-12-18/IMPLEMENTATION_PLAN.md): P0 + P1 only. Earlier engineering review and all-state research are preserved separately.

## Delivered behaviour

- Vocabulary blocks Answer in both UI and owner until essential current-question art exists: FIND all candidates, NAME target only. Replay/help/navigation remain usable. A distinct retry reopens only missing or corrupt pictures and retains successful bitmap instances and the exact saved round.
- One School Start Home entry under Everyday Skills, appended to All Activities: 38 live entries, 35 native and the same three web activities.
- One bilingual My school bag / Mein Rucksack journey with canonical backpack, book, pencil and paper illustrations. Freely selectable Listen, Try saying and Do together modes; no compulsory twelve-screen sequence.
- Hidden sentence models have no visible/accessibility/audio leak. Reveal and sentence listening are separate. Next/Finish do not require speech or certify real-world performance.
- Bounded versioned Bundle state preserves word/mode/reveal through Options, language changes, background and framework recreation. Invalid combinations fall safely Home. New School Start entries open the hub; a fresh app task retains the normal Home launch.
- Existing Vocabulary selection, frozen tasks and journal/progress bytes are preserved while School Start runs. Global language changes now defer hidden Vocabulary writes until that activity returns silently.

## Engineering boundaries

No new raster assets, assessed questions, content/progress schema, speech engine, lesson framework or storage migration. Journey content refers directly to canonical records. Its media owner uses the shared bounded image cache and lazy owned speech. Restoring is silent; explicit new entry/word/mode actions can narrate an instruction before decoding completes without a delayed replay queue.

Independent senior-engineer review found no blocking production correctness issue. It caught an old artwork-placeholder assertion in a test and noted cold-entry narration could be dropped before decoding; both were addressed.

## Validation

- **779/779 JVM tests**, app/test APK builds and lint passed. Lint retains 7 warnings and 2 informational findings, with no errors. Final production build: [width-fix-build.log](evidence/width-fix-build.log).
- **54 distinct Android cases passed on the same final APK pair**: 15 Vocabulary failure/loader/screen cases, 20 School Start owner/layout/route cases, 5 Home/Vocabulary route cases, and 14 Home-layout cases. [Derived cases and timings](evidence/android-summary.json).
- School Start checks all four words × three modes × EN/DE × phone/short/tablet portrait/tablet landscape × font scales 1/2, plus real Options/language/background/framework recreation. Existing Vocabulary checkpoints/selection/journal/progress bytes remain exact. OFF stays lazy; hidden models never reach audio.
- Both languages traverse all **38 Home entries** and framework restoration. Existing Food and Everyday Vocabulary practice passes.
- Four canonical illustrations and all **14 unchanged, device-hash-verified screenshots** were visually inspected. [Gallery](gallery.html), [provenance](evidence/captures.json), [visual review scope](evidence/visual-review.json). Production captures are current scroll excerpts; fixture captures use local density and may occupy only part of the physical display.
- The dedicated API 35 arm64 emulator's **89 original file paths/bytes and settings match** after restoration; it was closed. [Restoration](evidence/restoration.json).
- CI now selects 45 unique source-backed classes, including the new owner/layout/route failures. The new candidate has not been committed, pushed or run on hosted CI.

P0 passed its initial 775 JVM / 15 Android checkpoint before adding School Start. Original P1 failures are retained: one stale debug Home-category count in JVM tests; 16 Android layout cases stopped at an unobservable fixture hub flag; the corrected fixture then caught intrinsic-width prompt overflow. The fixture uses Compose state and the production prompt fills available width. Final checks above pass with the original strict overflow/model/preservation assertions. APK/source identities, original failure logs/XML and final installed APK matches are retained in [evidence](evidence/).

## Published CI issue checked before publication

The owner requested review of a recent GitHub failure before commit/push. Manual
[run 226](https://github.com/paulyglocke/Basti-Learning-Adventure-Public/actions/runs/50492055960)
on published `3f6f151` failed one screenshot-capture regression, while build and
browser passed. The local presentation regression is now fixed and reproduced with
a nonfocusable cover; the final 150-case emulator selection passes. Two older route
tests were also repaired after discovering zero-byte journals in original emulator
data. [Diagnosis, original hosted report and final local evidence](../ci-capture-2026-12-20/README.md).
Hosted push run 227 passed build, browser and Android instrumentation; distribution
was skipped by its workflow gate. [Run 227](https://github.com/paulyglocke/Basti-Learning-Adventure-Public/actions/runs/50777705175).

Physical S24/Fire acceptance, actual TalkBack navigation and audible installed offline voice quality remain owner-managed checks. Instrumentation fake-engine checks do not prove acoustic output. Off-screen independence, medical screening and admission readiness are not measured by this journey. P2 sound play and later curriculum are not part of this milestone.
