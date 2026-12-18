# Published One and Many compatibility fixtures

Captured before the vocabulary expansion, using the unchanged published
`NounNumberContent` at `f33a7696ae4b67cc5636ad2ec8bd1f2d56f768ef`.
The one-time `NounLegacyFixtureCaptureTest` ran with activity revision 1/content
1.1 and seed 173, German, both 5/10 rounds. It used the real durable host and JVM
atomic storage, Replay + Hint, then either a wrong answer, a solved first question,
or the complete acknowledged round. No regeneration from revision 2 is involved.

Each `.bin` is the actual version-1 write-ahead journal after progress delivery;
its `.checkpoint` is the exact corresponding `SessionCheckpoint.encode` output.
`NounNumberCompatibilityTest` protects exact bytes on opening, silent recovery,
continued v1 attempt origins, completion deduplication and v2-only Play again.
The fixture capture build log is preserved in the vocabulary expansion evidence.
