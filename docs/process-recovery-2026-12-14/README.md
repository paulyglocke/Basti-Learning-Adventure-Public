# Controlled process-death recovery — 2026-12-14–15

Published baseline: `6813f20bc993b9aaeee22fab06c47075c32da911`.
[Hosted run 220](https://github.com/paulyglocke/Basti-Learning-Adventure-Public/actions/runs/49264614439)
passed for the preceding Options checkpoint. This follow-up adds an external
recovery probe and evidence; it does not change application code or wire formats.

## What the probe establishes

Language, Sound Off and round length are selected through the actual Options
controls. Counting Tray, Build 5 and Build 10 each receive one reversible addition in a new
five-task round, in English and German. No Check is submitted. The script reads
the checksummed journal independently, records its exact bytes and snapshots every
shared-progress file. It opens Options from the live partial activity, backgrounds
the app and requires Android to report that exact task's MainActivity as STOPPED
with `mHaveState=true` and a saved Bundle before terminating the process.

A signal sent as the app's own debug UID kills only its verified current PID.
The script requires that PID to disappear completely, then opens the existing
launcher task and requires a different PID, the same task ID, restored Options,
and Back to the original activity. Journal bytes, session ID, frozen target plan,
round, language, index, placement mask and results must remain identical. Shared
progress bytes must remain identical. The restored UI must expose exactly one
added object. This is stronger than ActivityScenario.recreate(), which keeps the
process alive. It is a **controlled background SIGKILL on an API35 emulator**, not
an observation of real memory-pressure eviction, arbitrary in-flight write loss,
power failure or Samsung/Fire behavior.

Sound is Off throughout. No audible silent-return/offline-voice quality claim is
made by this probe; existing adapter policy tests cover their separate scope.
Only committed partial groups are killed; pending/failed writes, answered and
completed sessions, other activities and every possible death timing are outside
this bounded checkpoint. The first successful case alone was recorded separately
under `evidence/pilot`; it is not counted twice in the final matrix.

## Fixture corrections and retained unsuccessful attempts

- The first setup tried a `/dev/tty` UI hierarchy dump and got no XML. The fixture
  now writes and reads an explicit UI Automator dump file, following existing
  capture scripts. No process-death experiment ran in that attempt.
- The library card is “Build a Dinosaur Group”, distinct from the activity title
  “Dinosaur Counting Tray”. The original missing-label log is retained.
- Reruns initially collided with an old preservation directory; each probe run now
  has a unique namespace. Original data was restored after the failed setup.
- `am kill` left the background process alive; that attempt is not a recovery pass.
  The controlled signal is explicit, rather than silently treating that command as
  process death or using force-stop for the measured event. Force-stop is used only
  for initial setup and final cleanup, outside the measured death/resume interval.
- One matrix attempt resumed Home rather than Options. The fixture had not retained
  proof of an open Options body or a saved Android Activity bundle before death.
  Its exact cause is not established by that evidence. The final fixture adds those
  explicit preconditions and retains the original attempt separately; it does not
  claim an application fix or suppress that observation.

The original unsuccessful logs, restoration checks, first pilot and final matrix
remain separate. No larger timeout or removed journal/progress/PID/task assertion
is used to obtain a pass.

- A later setup used direct preference-file editing: English completed, but the
  German case still displayed English before the experiment. That setup attempt is
  preserved under `language-setup-attempt`; the final fixture uses real Options
  controls and asserts the resulting journal language before termination.

## Safety and reproducibility

`capture.py` requires an explicit emulator serial, emulator guest property, the
owned `Basti_Pattern_20261111` AVD name and the exact installed APK SHA-256 from
the validated Options checkpoint before changing anything. It cannot run against
a physical device or another AVD. It archives the original app files outside Git,
uses isolated test journals, records device settings and restores all file paths/
bytes/settings in a finally block. Generated runtime data remains in emulator cache.
No uninstall, wipe, app clear, stable device access or production signing operation.

`test_capture.py` checks rejection of physical/unspecified serials, a non-emulator
guest, another AVD, corrupt journals, the wrong task and missing/not-stopped saved
state. These six deterministic safety checks are added to CI. The external process
matrix remains an owned-emulator validation task, not a claim that CI runs it.

Run from the repository root with the already-installed matching debug APK:

```sh
python3 -m unittest discover -s docs/process-recovery-2026-12-14 -p 'test_*.py'
python3 docs/process-recovery-2026-12-14/capture.py --serial emulator-5554
```

A single case can be selected with `--case tray-en` (also tray-de/five-en/five-de/
ten-en/ten-de). A rerun creates new preservation locations. It intentionally refuses
a different installed APK; update the identity reference only after validating the
new candidate. Physical-device, child, real TalkBack/switch, audible speech and
signed-upgrade acceptance remain owner-managed and separate.


## Final result — 2026-12-15

**6/6 controlled recovery cases passed**, with **6/6 safety/decoder/saved-state guard
tests passed**. No application source or recovery logic changed. This checkpoint
verifies compatible committed partial groups under the stated preconditions; it
does not close every process-death, audio, filesystem or physical-device gate.

| Case | Old PID | New PID | Retained Android task | Journal/progress bytes |
| --- | ---: | ---: | ---: | --- |
| tray-en | 10257 | 10659 | 1626 | Unchanged |
| tray-de | 10788 | 11220 | 1627 | Unchanged |
| five-en | 11351 | 11755 | 1628 | Unchanged |
| five-de | 11885 | 12291 | 1629 | Unchanged |
| ten-en | 12421 | 12824 | 1630 | Unchanged |
| ten-de | 12955 | 13385 | 1631 | Unchanged |

[Complete runner](evidence/full-run.log), [structured results](evidence/results.json),
[installed APK identity](evidence/apk-identity.json), [probe/workflow identities](evidence/probe-identities.json)
and [guard tests](evidence/guard-tests.txt) retain exact scope. Each case also retains
its UI XML, Activities before/background/after, background process state, decoded
journal fields and an unaltered `adb exec-out screencap -p` image with recorded SHA-256.
These are direct device captures, not the instrumentation frame-commit helper.
English tray, English Build 5 and German Build 10 were visually inspected: one
addition is retained; Build 5 remains unsubmitted even when that addition fills the
group. [Gallery](index.html).

[Restoration](evidence/restoration.json) verifies all **89 original file paths/bytes**
and every recorded display setting match their pre-run values. Generated runtime
data remains in the recorded emulator cache directory. Original backup archives
remain outside Git. Only the owned emulator was used; no runtime app change was
needed. The raw runner contains a Python Element-truth deprecation warning; actual
successful predicates returned nonempty validated UI roots. No app failure is
attributed to that warning. Owner requested commit and push of this validated checkpoint; hosted confirmation of the added guard step remains pending.

The owned emulator was gracefully closed; adb reports no attached devices.
