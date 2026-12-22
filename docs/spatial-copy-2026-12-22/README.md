# Spatial Copying — P5 — 22 December 2026

Baseline: `cf0a1bf` on `main`. Owner authorized commit and push after validation.

School Start now offers **Copy the shapes / Formen nachlegen**. Sixteen authored
2×2 models use the canonical circle, square and triangle, with two or three shapes
and intentional empty spaces. Deterministic 5/10 rounds alternate the two counts,
use unique layouts and avoid repeating the last/first model at a new-round boundary.

Choose a shape in the tray, then tap a board cell. A placed selected shape moves;
tapping another occupied cell swaps the shapes. Selecting an unplaced shape and
placing it in an occupied cell returns that previous shape to the tray. Remove
selected shape and bounded Undo remain available before a solved Check. The model,
cell positions and shape sizes stay fixed. Shared heading rows keep both grids
aligned when translated or large-text labels wrap. The page scrolls on short screens.
Touch, keyboard and position/shape accessibility labels use the same controls.

Check requires at least the model's number of shapes. An extra shape or a misplaced
shape is incorrect; empty positions are part of the target. An unchanged wrong
board cannot produce another attempt. Wrong work stays editable; successful work
waits for explicit Next. Edits, selection, Undo and companion navigation do not
write attempts. Rendered-state guards reject obsolete callbacks at owner and host
boundaries. Options round-length changes apply to Play again, never an active round.

## Progress and persistence

- Activity `activity.reasoning.spatial_copy`, revision 1 / content 1.1.
- Skill `skill.reasoning.spatial.copy_2x2`, context `context.spatial_copy.shapes`.
- Independent atomic `spatial-copy-session` journal, `SPC1` format, 32,000-byte bound.
- Frozen models, exact board/selection, last checked arrangement, attempts, support,
  undo history, language and visible Help/companion state restore silently.
- The journal saves pending shared-progress events before publication, then delivers
  and acknowledges them idempotently. Uncertain writes re-read the accepted journal;
  corrupt or concurrently changed data remains intact with explicit retry.
- All evidence carries `hint=true` because the complete model stays visible, following
  the existing conservative visible-model convention. This is copying with a model,
  with no inference about recall, handwriting, graphomotor skill or readiness.
- Opening Help or the paper/block companion does not infer actual parent assistance,
  participation or physical success. The companion is an unscored invitation.

The new canonical `LearningShape` enum and `ShapePicture` renderer are shared with
Pattern Builder. `PatternShape` remains a source-compatible alias; existing IDs,
shape order, drawing geometry and Pattern Builder journal identities are preserved.
No raster assets, runtime dependency, progress-schema migration or Home entry was added.

## Audio and navigation

New rounds may narrate under the existing All/Questions/Off policy. Replay, Help
and companion listening are manual; Off stays silent with lazy engine construction.
Hidden/background/language-changed work cancels owned speech. Restored work opens
silently. A text/picture-based shared-play fallback remains available without speech.

System Back and the activity's School Start button return to its hub. Completion
also keeps the shared Home button returning Home and adds a distinct hub action.
The existing shared celebration is optional and does not create extra completion.

## Verification

The first full JVM run executed 795 tests with one failure in the existing
Vocabulary artwork fixture: it assumed all non-PNG files were JPEG, excluding
P3's already shipped clothing WebPs. The failure XML is retained under
`evidence/initial-full-jvm/`. The fixture now checks RIFF/WEBP signatures, exact
container length and supported VP8/VP8L/VP8X chunk types. This is a test-only
compatibility correction; clothing assets/content are unchanged.


Focused JVM: **39/39 passed** (11 spatial state/storage/audio cases, one navigation
case, 12 existing Pattern Builder cases and 15 shell-navigation cases). The complete
JVM rerun passed **795/795**, with zero failures/errors/skips; raw XML is in
`evidence/full-jvm-results.zip`, with a separately labelled derived summary.
Debug app/test-APK builds and lint passed. Lint reports no errors, eight existing
warnings and two informational findings.

The first 11-case Android selection passed seven cases and found four prompt
intrinsic-width overflow failures in the short/tablet component fixtures. Its raw
runner log and source/APK identities are retained with `initial-` prefixes. The
prompt now fills available width, matching the earlier School Start correction;
strict overflow assertions remain. The final selection passed **11/11**, zero failures/errors/skips, in 115.913 seconds:
six layout/keyboard cases, new owner and production route, existing Pattern Builder
owner/route and real app startup. The raw direct runner output is
[evidence/android-instrumentation.txt](evidence/android-instrumentation.txt); its
JSON summary is explicitly derived, not a native JUnit report. The route completes
both round lengths and records exactly 17 attempts/two completions after two wrong
checks; Options/recreation/backgrounding do not inflate evidence.

Component fixtures explicitly constrain 360×800, 640×320, 800×1100 and 1100×800
logical layouts with density 1 and font scales 1/2 inside a real emulator host.
They do not establish physical-tablet or production inset acceptance. Full-display
component captures can include the surrounding host/status bars and a scrolled
page; production-route captures exercise the actual shell's insets.

Physical S24/Fire, child use, actual TalkBack/switch access, installed offline voice
quality and signed upgrade acceptance remain separate. The new UI checks are added
to the focused CI selection; no hosted result is claimed.

## Artifacts and cleanup

[Gallery](gallery.html): nine genuine final-source captures, five visually reviewed
(English component phone, English production start, German production retry, German
2× short and German 2× tablet portrait fixture). Both installed APK hashes match the
built files; every retained PNG hash matches its device original. Identities live in
[evidence/source-and-apk-sha256.json](evidence/source-and-apk-sha256.json) and
[evidence/device-identity.json](evidence/device-identity.json).

All testing used the new owned API 35 `Basti_Spatial_20261222` AVD, four virtual CPUs,
4 GB RAM and a software renderer. Existing AVD data/configuration was not changed.
Test helpers restore isolated stores/settings. The owned emulator is closed; its
AVD and local review evidence remain available. No full-app Android suite, hosted
run, browser run or physical-device result is claimed.
