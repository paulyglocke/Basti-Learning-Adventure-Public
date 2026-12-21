# Published One and Many revision 2 fixtures

Captured once from the published v2 source at `06d85f4`, before revision 3 changed
noun-number content. The one-time `NounNumberV2FixtureCaptureTest` used the real
revision-2 `DurableSessionHost`, JVM atomic storage, German, seed 173, and both
5/10 round lengths. Each round captured a wrong first answer, a solved first
answer, or a completed/acknowledged round after Replay and Hint.

Each `.bin` is the actual v2 write-ahead journal after progress delivery. Its
`.checkpoint` is the exact `SessionCheckpoint.encode` snapshot of the same state.
The capture test lived only in the isolated v2 checkout and was removed after
capture; the current `NounNumberCompatibilityTest` opens these frozen files to
verify exact restoration, old progress origins, continuation and v3-only Play
again. The six pairs are unchanged after capture.
