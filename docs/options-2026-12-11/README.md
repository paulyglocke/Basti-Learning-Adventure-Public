# Options presentation and recovery — 2026-12-11

Base: clean published `8a908c6`. Its [hosted run 219](https://github.com/paulyglocke/Basti-Learning-Adventure-Public/actions/runs/48758956915)
passed build, Android instrumentation and browser jobs; signed distribution was
skipped. Those are baseline results, not hosted confirmation of this follow-up.

## Change

The existing Options presentation moves out of MainActivity into
`ui/options/NativeOptions.kt`, reusing the Home design palette, spacing, shapes,
typography and shared action button. Preference ownership, save/sync callbacks,
audio cancellation, shell navigation and learning state stay in the existing shell.

Six headed sections group Language, Audio guidance, Reading support, Questions per
round, Number level and Activity introductions. Choices use one full-row radio
selection target, at least 56dp high, with natural wrapping and an explicit selected
indicator/border. Round choices remain side by side; long choices stack. The page
has a 760dp reading-width cap and scrolling. Existing EN/DE language labels and
preference values remain compatible. A stored non-preset maximum (37 in the fixture)
is displayed without silently replacing it or selecting a false preset.

Introduction reset is a separate shared secondary action with an explanation that
it offers future introductions, does not speak here and does not erase work. Its
existing reset epoch/callback are unchanged. Number-level scope remains explicit;
round copy acknowledges activity-specific lengths. Reading-support copy now describes
the preference generally instead of naming an incomplete four-activity subset.
No settings, speech engine, persistence format, learning reducer or route is added.

## Validation

[Original build/import failure](evidence/build-missing-import.log) was corrected
with the extracted screen import. [Initial Android run](evidence/android-initial.txt)
passed 12/19: six new strict overflow checks and the new exact-pixel Options scroll
assertion failed. [Diagnostic run](evidence/android-diagnostic.txt) retains text,
widget and paragraph sizes. Examples: Current maximum used a 192px widget with
296px reported paragraph width; another one-line description used 538px with a
576px paragraph. The text blocks now explicitly fill the allocated width without
font reductions or line limits; strict overflow/ellipsis/bounds guards remain.

The new recovery test initially demanded exact scroll pixels after recreation
(2711 vs 2669). Exact pixel preservation is not an established Options contract.
The final test checks the actual context: the same reset control remains visible,
the page does not jump to the top, all choices persist and Back restores the exact
partial tray state (apart from the intentionally changed language). This is a new
fixture correction, not a claimed runtime scroll fix. All original assertions/results
are retained separately; the original failure is not presented as a passing run.

Eight new layout cases cover EN/DE across 360×800 at 1× and 320×800, 640×320 and
1100×800 at 2× text. They inspect every section's text, touch targets, radio semantics,
selection/exact callbacks, keyboard Enter, reset and the larger-support switch.
The new production case checks Options recreation, preference persistence after a
fresh launch, reset epoch, sound compatibility flag, language change and return to
an unchanged five-task partial Counting Tray after choosing ten for future rounds.

The focused selection also includes existing four support-text component cases,
its real Prepositions preference route, two Maths/tray navigation cases, Build 5/10
production route, startup and retained Numbers/WebView Options/recreation. The latter
protects the retained legacy question/DOM through this presentation change.
CI adds the eight layout cases and one production case without removing existing
classes (80 expected cases, not a claim that the full selection ran locally).

Only the dedicated Basti_Pattern_20261111/API35 emulator is used, with its 89 original
files and settings preserved. No wipe/uninstall/app clear or physical/stable-device
access. Component screenshots have explicit density/bounds and omit production
inset handling; MainActivity captures are separate. Physical S24/Fire, child,
TalkBack/switch, audible voices and hosted follow-up acceptance remain pending.
Owner requested commit and push of this validated checkpoint; hosted confirmation remains pending.


## Final result — verified 2026-12-13

- Full JVM **754/754**, no failures/errors/skips; both debug APKs and lint pass
  (0 errors, 7 warnings, 2 informational findings).
- Final focused Android **19/19**, no failures/errors/skips. The raw duration is
  5,059.639 seconds and includes a long host/session pause; it is not a performance
  measurement. The build similarly includes that pause (53m26s).
- Six final PNGs match the device SHA-256 values; the German 2× phone fixture and
  actual MainActivity language/audio view were visually inspected. The production
  screenshot retains the existing shell header; this is a body presentation change.
  The 2× fixture's long radio label wraps naturally, with all words intact. Visible
  fixture status-bar overlap is not a production inset result.
- [Final Android raw runner](evidence/android.txt), [corrected build/JVM/lint](evidence/build-corrected.log),
  [test APK build](evidence/build-test-corrected.log), [source/APK identities and counts](evidence/identities-results.json),
  [JVM XML archive](evidence/jvm-results.zip), [lint XML](evidence/lint-results.xml),
  [capture hashes](evidence/captures.json). [Gallery](index.html).


## Restoration completed — 2026-12-14

[Restoration verification](evidence/restoration.json) confirms all 89 original
file paths/bytes and recorded settings match the pre-test archive. Generated data
remains in `cache/options-20261211-generated`. The immediate extraction check
reported one WebView metrics-file difference; a fresh verification after the
server interruption matched all files without another extraction. The dedicated
emulator was closed gracefully. Source hashes still match the tested candidate.
