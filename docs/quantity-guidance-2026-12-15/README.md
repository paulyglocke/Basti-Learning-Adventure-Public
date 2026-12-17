# One More / One Less guidance — 2026-12-15–17

Base: published `ffe264369e8d8e1b0c21329419ebc7f42622060b`; hosted run 221 passed
the preceding process-recovery checkpoint. This follow-up improves the existing
four add-one/take-one-away configurations, within five and ten.

## Behavior

Mode-specific controls now appear before the live board, explaining the tap,
Check and Undo. Fresh-round opening narration includes those controls; later
automatic questions keep their original short wording. Editable-work Replay
includes controls. Solved/completed Replay and silent restoration retain their
existing behavior. Independently authored English/German copy uses the same owned
audio controller and ALL/QUESTIONS/OFF policy.

Optional **Show me how / Zeig mir, wie es geht** reveals a passive example using
the canonical dinosaur picture: two plus one becomes three, or one taken away
leaves zero. The example is separate from the pinned starting reference and **Your
group / Deine Gruppe**. Repeating Help narrates it again and stores the existing
hint-support flag. It never places an animal, consumes Undo, submits an answer or
advances a question. Example text honors the larger-hints setting; it hides on
success. Explicit Check and Next remain unchanged.

No new curriculum, artwork, preference, tutorial-consumption state, activity/content
identity, checkpoint format, reducer or progress policy is introduced. Existing
saved Help now presents the example. Shared construction examples also support a
removal label and singular nouns; Counting Tray and Build 5/10 retain their models.

## Validation

- Full JVM **757/757**, no failures/errors/skips. Three new cases cover exact short
  prompt compatibility, bilingual controls/examples including zero, and audio
  policy/Replay/background cancellation across all configurations and languages.
- Both debug APKs build; lint has **0 errors, 7 warnings, 2 informational findings**.
- Focused Android **35/35**, no failures/errors/skips, 97.401s. Sixteen new cases
  cover four configurations × EN/DE × phone/short-landscape, at 2× font scale and
  additionally 1.25× support text in German. Assertions retain readable/uncapped
  copy, correct accessible counts, passive examples, repeat Help, minimum 56dp
  Help targets, unchanged partial work/Undo/tasks, zero attempts, Replay, reachable
  Check and functional Undo. Four existing layout cases cover pinned references,
  keyboard/Undo/zero. Owner restoration/Replay, real route and startup pass.
- The real route opens Help during partial work, then verifies recreation, language/
  Options return, Undo, wrong/correct work, zero and five/ten-task completion for all
  four configurations. The twelve existing Counting Tray/Build 5/10 guidance cases
  pass against the shared component change.
- CI adds the sixteen new cases to the prior 80-case selection (96 configured).
  The full configured/hosted selection is not claimed for this unpublished candidate.

The initial test compilation had one extra positional callback. It was removed
from the fixture; no runtime change was needed. The original full failure log was
overwritten by the corrected build; a clearly labelled diagnostic excerpt remains.
No Android failures, relaxed assertions or extended waits in the final selection.

## Evidence and limits

[Build/JVM/lint](evidence/build-final.log), [Android output](evidence/android.txt),
[identities and counts](evidence/identities-results.json), [JVM XML](evidence/jvm-results.zip),
[lint XML](evidence/lint-results.xml), [initial compile diagnostic](evidence/build-initial-issue.txt).
Four genuine display PNGs have matching device/local hashes in
[capture provenance](evidence/captures.json); see the [gallery](index.html).
Both German phone images were visually inspected: one-to-zero and two-to-three
counts are correct, whole dinosaurs remain visible, and the actual starting frame
stays separate. Captures are scrolled to the after-example and show only the end
of its copy. Automated layout checks separately inspect the full copy.

Component hosts use explicit 360×800 or 640×320 dp at density 1 and 2× text,
occupying part of the emulator display. Status-bar overlap in these fixtures is
not a production inset result. Long text requires scrolling. Physical S24/Fire,
child usability, actual TalkBack/switch use, audible offline voices and true
process death for this activity remain separate acceptance work.

Only the dedicated Basti_Pattern_20261111/API35 emulator was used. No wipe,
uninstall or app clear. [Restoration](evidence/restoration.json) verifies all 89
original paths/bytes and recorded settings match. Generated data remains separately
in `cache/quantity-guidance-20261216-generated`. Owner requested commit and push
of this validated checkpoint; hosted confirmation remains pending.
