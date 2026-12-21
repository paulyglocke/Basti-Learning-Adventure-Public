# Independent senior engineer agent notes

Agent: `/root/senior_engineer_review`. Reviewed published commit
`3f6f151be4369fee0de23c630d1dcbf757d168cf`. These are a summary of the agent's
independent findings, with the primary agent's count correction noted explicitly.
The agent made no application/artwork/Git/device changes and ran no fresh build
or device tests. The primary agent performed the separate machine/image inventory
and tooling checks linked from the consolidated review.

1. **Eventual capacity lockout:** ProgressCodec's 10,000-event/16 MiB ceiling,
   whole-history append and DurableSessionHost's retained pending effect/failure
   gate mean practice can eventually block. Existing tests deliberately protect
   the no-pruning boundary. Typed capacity/corruption/transient failures and a
   parent export/archive/repair path are the missing capabilities; simply raising
   a bound is not the solution. Generic Retry cannot repair every storage failure.
2. **Missing-art assessment:** Vocabulary FIND/NAME choices and owner actions do
   not require their essential images, while the loader caches failed loads.
   A blank image can still lead to an assessment. Existing artwork tests check
   preserved task state during missing artwork but omit attempted answers then.
   Gate owner and UI, expose artwork retry, retain Replay/Home, and test zero
   invalid evidence. All current main-asset images decoded in the parent's
   independent inventory; the finding concerns the failure path.
3. **Focused CI scope:** 40 selected instrumentation class names, versus 164
   Kotlin instrumentation files containing `@Test`; 124 file/class names are
   outside the selection. Home, Follow, Tell Me, Prepositions and many calendar/
   colour routes are omitted. Retain the fast gate and add a wider controlled
   lane; keep physical/audio/actual accessibility acceptance distinct.
4. **Shell streamlining:** MainActivity combines feature creation, route rendering,
   settings and lifecycle visibility. Extract bounded settings/feature/lifecycle
   responsibilities while preserving routes, journals and cancellation. The
   agent's initial approximate count was 41; the primary agent measured **43**
   native owner initialisations at lines 276–318, plus a separate celebration
   owner elsewhere. File size/count does not by itself prove a startup defect.
5. **Resource lifetime worth profiling:** Speech engines allocate lazily, then
   usually stay alive until their Activity-scoped owner clears. Leaving a screen
   cancels; it does not close the engine. A sound-enabled tour can retain engines
   and image maps. This is a source-visible lifetime pattern, not an observed OOM,
   confirmed leak or measured latency regression. Profile Fire/long-tour use
   before changing ownership. The shared cache budget excludes other retained maps.
6. **Data lifetime:** Native progress/journals in `noBackupFilesDir` are not backed
   up by the manifest's `allowBackup=true`. This is deliberate, not a platform
   backup bug. Upgrades and reinstall/device replacement are distinct. Local
   parent export/import would address an actual missing recovery capability.

Strengths identified: strict frozen plans, explicit old-content readers, atomic
writes and stale-writer protection, write-ahead deduplicated delivery, silent
restoration, original offline artwork, policy-controlled lazy speech and unscored
recall. No source-proven immediate crash or data-deleting regression was identified
in the inspected boundaries.

Scope covered storage/session delivery, shell lifecycle, audio, artwork loading,
current Vocabulary/NounNumber and CI/test selection. It was not a line-by-line
proof of every production Kotlin file. The primary agent independently covered
asset/APK/repository size, exact duplicates, packaging trims, visual samples,
legacy retirement boundaries, current documentation and curriculum priorities.

[Consolidated priorities, evidence and recommended sequence](README.md).
