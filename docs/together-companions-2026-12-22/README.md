# Try together — P6 — 22 December 2026

Baseline: `c9744a1` on `main`. Owner authorized commit and push after validation.

School Start now offers **Try together / Gemeinsam ausprobieren**: five optional
adult-led ideas for gentle movement, trying a sock, packing a book, finding a
place for a book and taking turns with a book. All five existing helpful phrases
remain selectable for role-play; their canonical wording and identities are reused.
Different spoken responses, pointing, watching, passing a turn and stopping are
welcome. There is no round, score, success confirmation, observation or readiness
inference. The companion has no progress repository or journal dependency.

## Content and shared presentation

Movement reuses the existing parrot artwork as a pretend-wing cue and explicitly
allows sitting or standing and comfortable chosen movement. Dressing reuses the
canonical sock illustration/sentence; packing reuses the existing bag/book journey
invitation/model. Tidying reuses the book/shelf action illustration/instruction;
turn-taking uses the canonical book picture. No raster assets or dependencies were
added. Text and optional listening retain the activity meaning if a picture fails.

A small `CompanionCard` presents an invitation and a separate listening control.
Both P6 and the bag journey's Do together stage now consume it. Existing bag text,
control tags, picture readiness and listening policy remain unchanged; Listen/Say
continue using their existing presenter. This is a shared card, not a curriculum
engine or parent-observation system.

## Interaction and saved state

Choose any idea, optionally reveal an adult sentence example, listen explicitly,
or choose one of the five helpful phrases and swap roles. Reveal alone stays
silent. Choosing a different idea resets that idea's sentence reveal/default phrase;
choosing the current idea leaves work intact. Next idea is optional and cycles
without awarding completion or checking whether an activity happened.

Choose a quiet break switches to a calm invitation without a timer. Resume restores
the exact idea, phrase and model visibility. While paused, old model/phrase controls
are absent and cannot speak through stale callbacks. Finish and system Back return
to the School Start hub. A fresh explicit hub entry starts at the first idea.

Typed `TogetherState` uses versioned Android task Bundle keys only: idea, phrase,
model reveal and paused state. Options, language, Activity recreation and saved-task
restoration retain those fields silently. Unknown new versions/IDs fail safely;
old routes ignore the additive keys. Rendered-state checks reject obsolete edits.
This does not promise a new durable cross-launch observation history or prove
actual OS process-death recovery.

## Audio

`TogetherAudio` owns a lazy shared controller. Invitation, model and phrase requests
are manual, obey All/Questions/Off, validate displayed state and language, and cancel
on navigation, pause, card/phrase/model changes, background or language changes.
Hidden models never speak. Entering, revealing, restoring and resuming do not start
audio. Off never allocates the engine; missing voice has a read-together fallback.

## Verification

Initial app build and **26/26 focused JVM cases** passed: seven new content/flow/
audio/navigation tests, four existing bag-journey tests and fifteen shell tests.
The full JVM selection passed **802/802**, zero failures/errors/skips; raw XML is
retained in `evidence/full-jvm-results.zip`, with a separately labelled derived
summary. Both debug APKs and lint passed (no lint errors, eight existing warnings,
two informational findings). The final targeted
Android selection passed **30/30**, zero failures/errors/skips, in 236.13 seconds:
nine new companion cases, twenty existing bag owner/route/layout regressions and
real app startup. Raw direct runner output is retained in
[evidence/android-instrumentation.txt](evidence/android-instrumentation.txt); the
JSON summary is explicitly derived, not a native JUnit report. Both language route
cases preserved exact existing Vocabulary selection/checkpoint/shared-progress
bytes after real wrong-answer evidence, Options, language changes, background and
Activity recreation.

The Android selection covers new owner/six layout fixtures/two production route
cases, existing bag owner/route/layout regressions, and app startup. It checks all
five illustrations decode, hidden model semantics, keyboard/56dp controls, complete
text at enlarged fonts, exact paused/revealed state through Options/language/
background/recreation and byte-preservation of existing Vocabulary/shared progress.
The focused CI selection includes the three new classes; no hosted result is claimed.

Physical S24/Fire, adult/child comprehension, natural wording in use, actual
TalkBack/switch access, installed offline voice quality and normal signed upgrades
remain distinct acceptance checks. No clinical or movement-performance claim is made.

## Artifacts and acceptance limits

[Gallery](gallery.html): eighteen unchanged emulator captures: six actual production
views and twelve component idea/pause views. Five were visually inspected: English
production movement/model, German production pause and German 2× phone/short idea
fixtures. All retained PNGs match their device originals; both installed APKs match
the recorded local builds. See `evidence/source-and-apk-sha256.json`,
`evidence/installed-apks.json` and `evidence/screenshot-sha256.json`.

Component fixtures constrain 360×800, 640×320, 800×1100 and 1100×800 logical layouts
at density 1 and font scales 1/2 inside a real host; German support copy also uses
the enlarged support-text setting. The page scrolls, so short captures deliberately
show part of the full text. Host/status bars can overlap the constrained fixture;
production-route screenshots separately exercise the real shell insets. These do
not establish physical tablet, TalkBack/switch or audible offline voice acceptance.

Local validation uses the owned API 35 `Basti_Spatial_20261222` AVD from P5, four
virtual CPUs, 4 GB RAM and a software renderer. Existing personal AVDs are untouched.
The final source/APKs remained identical during runtime checks. No full-app Android,
hosted or browser result is claimed. Debug APKs remain in the usual build outputs.

The owned emulator was closed after validation; adb reports no connected devices.
The reusable AVD and local evidence remain available. Git history and remote status
record delivery of this validated checkpoint.
