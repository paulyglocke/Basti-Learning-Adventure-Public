# Counting Tray and Build 5/10 guidance — 2026-12-11

Base: published `ff2b83d`. Hosted run 218 confirmed the preceding Home-card
checkpoint (build, 59 Android cases, 63 browser cases, 57 Python tests).
This bounded follow-up improves understanding of existing construction activities.

## Findings and change

Counting Tray spoke only the requested quantity. Its visible add/remove text sat
below the live board and did not mention Check. Build 5/10's full controls were
also only visible/buried in Help. Both now show controls before the board and speak
the task plus controls on the opening question of each fresh round. Later automatic
questions retain short prompts. Listen again includes controls for editable work;
solved-task and completion narration retain their original meaning. Restored rounds
stay silent. This is repeatable round-entry guidance, not a heard-once tutorial:
no preferences/reset epochs or callback-consumption rules are added.

Optional **Show me how / Zeig mir, wie es geht** reveals a labelled passive
before/after example immediately below that action. Counting Tray shows an empty
five-space tray becoming two dinosaurs. Build 5 shows two starting eggs and three
additions; Build 10 shows six starting eggs and four additions. Fixed/additional
egg colours match the live activity. The same canonical dinosaur image is reused.
The separately labelled **Your group / Deine Gruppe** retains the actual partial
board, and Check/Next remain explicit. No generated artwork, animation, timing,
mandatory intro, automatic placement or new curriculum is introduced.

Existing Help actions save hint support. Repeating Show me how narrates the same
example without changing placements, targets, attempts or completion. Help survives
Options/language/recreation through the unchanged task journal. Viewing an example
is not correctness or mastery evidence. Static examples intentionally do not add a
new model-support category or checkpoint schema. The shared support-text component
retains the larger-hints preference; text wraps naturally, with scrolling.

## Validation and limits

- Full JVM: **754/754**, no failures/errors/skips. New adapter tests cover EN/DE,
  both egg levels, ALL/QUESTIONS/OFF, opening instructions, later short questions,
  explicit Replay, example narration and background cancellation.
- Final focused emulator **18/18 passed**, zero failures/errors/skips, 42.923s.
- Both debug APKs and lint pass; final source/APK identities and machine-readable
  reports accompany the evidence. Local lint retains the existing warnings.
- Twelve new component cases cover three activities × EN/DE × phone/short-landscape
  at 2× Android font scale, with the larger-hints setting also enabled in German. They verify readable instructions/example copy, repeat
  Help, correct accessible before/after counts, preserved partial work and zero
  attempts, reachable Replay/Check, minimum Help targets and fixed starting eggs.
- Existing tray screen tests retain normal build/check/adjust/completion behavior.
  The real Build 5/10 route now opens Help during partial construction and verifies
  persistence after recreation and language/Options changes. The two real Maths
  navigation cases now check saved tray Help with partial work and unchanged
  journals/progress during browsing. Startup remains included.
- Original obstructed run: **4/18 passed, 14 failed** at capture focus guards.
  A genuine screenshot shows a **System UI isn't responding** dialog covering
  the fixture. The device was awake/unlocked; last-ANR API returned no record and
  crash buffer was empty. These limitations are preserved, not reinterpreted as
  a Basti runtime fix. A no-wipe emulator restart cleared the obstruction and the
  unchanged selection then passed **18/18**. No wait extension/assertion removal.
- CI adds the twelve new cases to its prior 59-case selection; no cases are removed.
  Current hosted/full configured selection, physical S24/Fire, child, actual
  TalkBack/switch and audible offline-voice acceptance are not claimed.

The fixture host uses explicit 360×800 or 640×320 dp at density 1 and 2× text;
its captures omit production inset handling. Production route captures are distinct.
Only the dedicated Basti_Pattern_20261111/API35 emulator is used, no stable/physical
device, wipe, uninstall or app clear. Original 89 files/settings are preserved
before testing; generated data is retained separately during restoration.
Owner requested commit and push of this validated checkpoint; hosted confirmation remains pending.


Evidence: [final Android run](evidence/android.txt), [final runtime build/lint](evidence/build-support-text.log),
[final test APK](evidence/build-test-final.log), [final JVM run](evidence/jvm-final.log),
[original obstructed run](evidence/android-system-ui-obstructed.txt),
[System UI dialog](evidence/system-ui-anr.png). The intermediate passing run before
shared support-text adoption remains [separate](evidence/android-before-support-text.txt).


Final [source/APK identities and result counts](evidence/identities-results.json),
[JVM XML archive](evidence/jvm-results.zip), [lint XML](evidence/lint-results.xml) and
[four device-verified captures](evidence/captures.json) are retained. The German
tray and Build 10 phone examples were visually inspected: correct before/after
counts, same starting eggs in both pictures, distinct additions and whole dinosaurs.
Fixture status-bar overlap is not a production inset result. Long text requires
scrolling at 2× and with larger hints; this is not physical/child usability acceptance.


[Restoration](evidence/restoration.json) verifies all 89 original paths/bytes and
all recorded device settings match their pre-run values. Generated runtime data
remains in `cache/maths-guidance-20261211-generated`. An immediate comparison
reported a WebView metrics-file difference; a subsequent fresh read matched all
files without another extraction. The dedicated emulator was closed gracefully.
See the [screenshot gallery](index.html).
