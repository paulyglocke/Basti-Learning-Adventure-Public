# Home activity-card readability — resumed 2026-12-10

Continues the preserved December 4 work on `main` at `ff54677`.
The interrupted test did not compile because `TextLayoutInput.density` was used
as a Density receiver. It now uses the Compose test rule's density.

Activity cards in category pages and All Activities now adapt to their actual
inner width and font scale. Artwork stays alongside copy when at least 240 scaled
dp remain for reading after the 88dp thumbnail and 16dp gap; otherwise the artwork
sits above full-width copy. Labels retain their typography and natural height.
Cards keep one Button activation target, decorative artwork, catalogue wording,
IDs and dispatch. Stacked cards can increase scrolling at ordinary phone sizes;
child usability and physical acceptance remain separate.

## Evidence

- [Original interrupted compiler logs](evidence/build-before-corrected.log) remain intact.
- [Resumed compilation](evidence/build-resumed.log) passed.
- [Baseline instrumentation](evidence/layout-before.txt): 5/10 passed; one genuine
  German phone 2× failure split “Zahlenfolge” across two lines. Four tablet cases
  failed the screenshot filename guard because the unfinished fixture used mixed
  case. Names now use lowercase; no production capture helper was changed.
- [Baseline screenshot](evidence/before-de-2x.png) visibly shows “Zahlenfolg / e”.
- [Build/JVM/lint](evidence/build-final.log) passed: 752 JVM tests, no failures or
  skips; lint 0 errors, 7 warnings, 2 informational findings. The corrected test
  APK was then [rebuilt](evidence/build-test-final.log).
- [Source/APK identities and counts](evidence/validation-identities.json).
- [Final emulator run](evidence/layout-final.txt): **17/17 passed**, zero failures/errors/skips, 106.059s. Covers ten bilingual card cases,
  four Maths section layouts, two production navigation/restoration cases and startup.
  The card cases check all 36 titles/descriptions, no overflow/ellipsis, visible
  thumbnails, minimum targets, Button semantics and exact single callbacks, including
  keyboard Enter on Number Order. German phone titles must fit Zahlenfolge on one line.
- CI's existing selection now includes the ten card cases without removing others.
  Hosted build 217 passed for the preceding baseline; hosted confirmation of this change remains pending.

The component host uses bounded 360×800, 640×320, 800×1100 and 1100×800 dp windows
with explicit density/font scale. It omits production inset handling; status-bar
intersection in fixture images is not a production inset result. The production
navigation cases exercise MainActivity, Options/language, recreation, partial work,
journal/progress preservation and browse position. No physical S24/Fire, child,
TalkBack/switch or audible offline-voice acceptance is claimed.

Only the dedicated Basti_Pattern_20261111/API35 emulator was used. All 88 original
December 4 app files still matched before resuming; all 89 currently present files
were archived before validation. [Preservation manifest](evidence/resumed-data-preservation.json).
No wipe, app clear or uninstall was used. Owner requested committing and pushing this validated checkpoint.

## Final review and cleanup

[Gallery](index.html) compares the original German word break with the final
full-width label and retains tablet/short-window fixtures plus genuine production
EN/DE entry captures. Four final screenshots were visually inspected (German 2×,
tablet EN, short DE and production DE); fixture chrome overlap remains distinguished
from the correctly inset production host. All five final PNGs match their
[device SHA-256 values](evidence/captures.json).

[Restoration](evidence/restoration.json) verifies all 89 file paths/bytes exactly
match the pre-run archive, including all 88 original December 4 files. Generated
runtime data remains in `cache/home-cards-20261210-generated`. Original pre-interruption
settings are restored, including removal of the display override, animation scales
1/1/null and font scale 1.0. The first immediate post-extraction comparison reported a mismatch; a subsequent
fresh read showed no missing, extra or changed files without another extraction. [JVM XML archive](evidence/jvm-results.zip) and
[lint report](evidence/lint-results.xml) retain the machine-readable results.

The dedicated emulator was gracefully closed; adb reports no attached devices.
