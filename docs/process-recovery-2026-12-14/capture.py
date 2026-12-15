#!/usr/bin/env python3
"""External process-death probe on the explicitly owned emulator; no instrumentation stays alive."""
import argparse
import hashlib
import io
import json
from pathlib import Path
import re
import struct
import subprocess
import tarfile
import tempfile
import time
import xml.etree.ElementTree as ET

PACKAGE = 'com.bellfamily.bastischool'
ROOT = Path(__file__).resolve().parents[2]
OUT = Path(__file__).resolve().parent / 'evidence'
ADB = '/Users/paulbell/Library/Android/sdk/platform-tools/adb'
JOURNALS = {'tray': 'counting-tray-session', 'five': 'number-bonds-five-session', 'ten': 'number-bonds-ten-session'}


def decode_state(data):
    """Independent read-only decoder for the two bounded v1 journal headers/results."""
    payload = data[:-32]
    if hashlib.sha256(payload).digest() != data[-32:]:
        raise ValueError('Journal digest mismatch')
    stream = io.BytesIO(payload)
    def integer(): return struct.unpack('>i', stream.read(4))[0]
    def utf(): return stream.read(struct.unpack('>H', stream.read(2))[0]).decode('ascii')
    def boolean():
        value = stream.read(1)
        if value not in (b'\0', b'\1'): raise ValueError('Invalid boolean')
        return value == b'\1'
    magic = integer()
    if magic not in (0x43545231, 0x4E424431) or [integer(), integer(), integer()] != [1, 1, 1]:
        raise ValueError('Unsupported journal')
    level = utf() if magic == 0x4E424431 else 'TRAY'
    session, length, language = utf(), utf(), utf()
    index, mask, completed, acknowledged = integer(), integer(), boolean(), boolean()
    count = {'FIVE': 5, 'TEN': 10}[length]
    targets = [integer() for _ in range(count)]
    results = []
    for _ in range(count):
        results.append(dict(attempts=integer(), wrong=integer(), solved=boolean(), checked=integer(),
                            replays=integer(), hint=boolean(), parent=boolean()))
    return dict(level=level, session=session, round=length, language=language, index=index,
                mask=mask, completed=completed, acknowledged=acknowledged, targets=targets, results=results)


def manifest(raw):
    with tarfile.open(fileobj=io.BytesIO(raw)) as archive:
        return {member.name: hashlib.sha256(archive.extractfile(member).read()).hexdigest()
                for member in archive if member.isfile()}


def saved_stopped_record(raw, task):
    pattern = (r'\* Hist[^\n]*ActivityRecord\{[^\n]*' + re.escape(PACKAGE) +
               r'/\.MainActivity t' + re.escape(task) + r'\}([\s\S]*?)(?=\n\s*\* Hist|\n\s*\* Task|\Z)')
    found = re.search(pattern, raw)
    if not found: return False
    block = found.group(1)
    return 'state=STOPPED' in block and 'mHaveState=true' in block and 'mIcicle=Bundle' in block


class Probe:
    def __init__(self, serial):
        if not re.fullmatch(r'emulator-\d+', serial): raise ValueError('Only explicit emulator serials allowed')
        self.adb = [ADB, '-s', serial]
        if self.shell('getprop', 'ro.kernel.qemu') != '1': raise ValueError('Not an emulator')
        if self.call('emu', 'avd', 'name').decode().splitlines()[0] != 'Basti_Pattern_20261111':
            raise ValueError('Not the owned Basti AVD')
        self.serial = serial
        self.run_id = str(time.time_ns())
        self.dumps = 0

    def call(self, *args, **kwargs):
        result = subprocess.run(self.adb + list(map(str, args)), check=False, capture_output=True,
                                timeout=45, **kwargs)
        if result.returncode:
            raise RuntimeError(f'ADB command failed ({result.returncode}): {args}: {result.stderr.decode(errors="replace")}')
        return result.stdout

    def shell(self, *args): return self.call('shell', *args).decode().strip()
    def private(self, *args): return self.call('exec-out', 'run-as', PACKAGE, *args)
    def pid(self): return self.shell('sh', '-c', f"'pidof {PACKAGE} || true'")

    def tree(self):
        path = '/sdcard/Download/basti-process-window.xml'
        report = self.shell('uiautomator', 'dump', path)
        (OUT / 'uiautomator.txt').write_text(report)
        if 'dumped to' not in report: raise ValueError('UI dump failed: ' + report)
        raw = self.call('exec-out','cat',path).decode()
        start = raw.find('<?xml')
        end = raw.rfind('</hierarchy>') + len('</hierarchy>')
        if start < 0: raise ValueError('No UI hierarchy')
        self.dumps += 1
        (OUT / 'last-window.xml').write_text(raw[start:end])
        return ET.fromstring(raw[start:end])

    def wait(self, predicate, label, timeout=20):
        deadline = time.monotonic() + timeout
        while time.monotonic() < deadline:
            value = predicate()
            if value: return value
            time.sleep(.2)
        raise AssertionError('Timed out: ' + label)

    def click(self, predicate, label, scroll=True):
        for _ in range(24 if scroll else 1):
            for node in self.tree().iter('node'):
                if predicate(node):
                    bounds = list(map(int, re.findall(r'\d+', node.get('bounds', ''))))
                    if len(bounds) == 4 and bounds[2] > bounds[0] and bounds[3] > bounds[1]:
                        self.shell('input', 'tap', (bounds[0]+bounds[2])//2, (bounds[1]+bounds[3])//2)
                        return node
            self.shell('input', 'swipe', '540', '1500', '540', '650', '300')
        raise AssertionError('Missing control: ' + label)

    def text(self, text):
        return self.click(lambda n: text in (n.get('text',''), n.get('content-desc','')) or
                          text in n.get('text','').splitlines(), text)

    def state(self, kind):
        return self.private('cat', f'no_backup/{JOURNALS[kind]}/events.bin')

    def progress(self):
        # tar handles spaces and records all existing files; no record is interpreted as new mastery.
        exists = self.shell('run-as',PACKAGE,'sh','-c',"'if [ -d no_backup/native-progress ]; then echo yes; else echo no; fi'")
        if exists not in ('yes','no'): raise AssertionError('Cannot inspect progress directory')
        if exists == 'no': return {}
        return manifest(self.private('tar', 'cf', '-', 'no_backup/native-progress'))

    def launch(self):
        return self.shell('am','start','-W','-a','android.intent.action.MAIN','-c','android.intent.category.LAUNCHER',
                          '-f','0x10200000','-n',PACKAGE+'/.MainActivity')

    def task(self):
        raw = self.shell('dumpsys','activity','activities')
        ids = re.findall(r'ActivityRecord\{[^\n]*' + re.escape(PACKAGE) + r'/\.MainActivity t(\d+)', raw)
        if not ids: raise AssertionError('No MainActivity task')
        return ids[-1], raw

    def case(self, kind, lang):
        name = f'{kind}-{lang}'
        self.shell('am','force-stop',PACKAGE)  # Setup only; the measured death below uses SIGKILL after backgrounding.
        stash = f'cache/process-recovery-20261214-generated/{self.run_id}/{name}'
        self.shell('run-as',PACKAGE,'mkdir','-p',stash)
        path = 'no_backup/'+JOURNALS[kind]
        self.shell('run-as',PACKAGE,'sh','-c',f"'if [ -d {path} ]; then mv {path} {stash}/journal-before; fi'")
        self.launch()
        print(name, 'configure through Options', flush=True)
        self.click(lambda n: n.get('text') in ('Grown-ups','Erwachsene') or
                   n.get('content-desc') in ('Grown-ups','Erwachsene'), 'Grown-ups')
        self.text('🇬🇧 English' if lang=='en' else '🇩🇪 Deutsch')
        self.text('Sound off' if lang=='en' else 'Ton aus')
        self.text('5')
        self.shell('input','keyevent','KEYCODE_BACK')
        self.text('Numbers & Maths' if lang=='en' else 'Zahlen & Rechnen')
        titles = {'tray': ('Dinosaur Counting Tray','Dinosaurier-Zählfeld'), 'five':('Build 5','Fünf legen'), 'ten':('Build 10','Zehn legen')}
        title = titles[kind][lang=='de']
        entry = ('Build a Dinosaur Group' if lang=='en' else 'Dinosauriergruppe legen') if kind=='tray' else title
        self.text(entry)
        node = self.click(lambda n: ('Empty space' in n.get('content-desc','') if lang=='en' else 'Leeres Feld' in n.get('content-desc',''))
                          if kind=='tray' else ('Empty nest' in n.get('content-desc','') if lang=='en' else 'Leeres Nest' in n.get('content-desc','')),
                          'first editable space')
        before = self.wait(lambda: self.state(kind) if decode_state(self.state(kind))['mask'].bit_count()==1 else None,'saved partial group')
        state = decode_state(before)
        assert state['index']==0 and state['round']=='FIVE' and state['language']==('ENGLISH' if lang=='en' else 'GERMAN')
        assert not state['completed'] and all(r['attempts']==0 for r in state['results'])
        progress = self.progress()
        # Enter Options with the partial round behind it; restore must retain both destination and origin.
        self.text('⚙ Options' if lang=='en' else '⚙ Optionen')
        options_tree = self.wait(lambda: (tree if any(n.get('text')==('Read everything' if lang=='en' else 'Alles vorlesen')
                                                    for n in tree.iter('node')) else None) if (tree := self.tree()) is not None else None,
                                 'Options body before background')
        (OUT/f'{name}-options-before.xml').write_bytes(ET.tostring(options_tree))
        task, raw = self.task(); (OUT/f'{name}-activities-before.txt').write_text(raw)
        old = self.pid(); assert old and old.isdigit()
        self.shell('input','keyevent','KEYCODE_HOME')
        def backgrounded():
            lines = self.shell('dumpsys','activity','activities').splitlines()
            resumed = [line for line in lines if re.search(r'(topResumedActivity=|mResumedActivity:)',line)]
            return resumed and not any(PACKAGE in line for line in resumed)
        self.wait(backgrounded, 'background activity')
        def saved_background():
            raw = self.shell('dumpsys','activity','activities')
            (OUT/f'{name}-activities-background.txt').write_text(raw)
            return saved_stopped_record(raw, task)
        self.wait(saved_background, 'stopped Activity with Android saved-state bundle')
        assert self.pid()==old, 'Process changed before controlled death'
        (OUT/f'{name}-processes-background.txt').write_text(self.shell('dumpsys','activity','processes'))
        self.shell('run-as',PACKAGE,'kill','-9',old)
        self.wait(lambda: not self.pid(),'old process absent')
        assert self.state(kind)==before and self.progress()==progress
        launch = self.launch()
        new = self.wait(lambda: self.pid(),'new process')
        assert new != old
        self.wait(lambda: any(n.get('text')==('Options' if lang=='en' else 'Optionen') for n in self.tree().iter('node')),'restored Options')
        new_task, raw = self.task(); (OUT/f'{name}-activities-after.txt').write_text(raw)
        assert new_task==task, (task,new_task)
        self.shell('input','keyevent','KEYCODE_BACK')
        self.wait(lambda: any(n.get('text')==title for n in self.tree().iter('node')),'original activity')
        self.wait(lambda: self.state(kind)==before,'exact frozen journal')
        assert self.progress()==progress
        # Observe, never tap, the restored added object to prove UI and journal agree.
        occupied = 'Dinosaur in space' if kind=='tray' else 'Added egg in nest'
        if lang=='de': occupied = 'Dinosaurier auf Feld' if kind=='tray' else 'Dazugelegtes Ei im Nest'
        for _ in range(20):
            tree = self.tree()
            visible = [n for n in tree.iter('node') if occupied in n.get('content-desc','')]
            if visible: break
            self.shell('input','swipe','540','1500','540','650','300')
        assert len(visible)==1
        (OUT/f'{name}-restored.xml').write_bytes(ET.tostring(tree))
        png=self.call('exec-out','screencap','-p');(OUT/f'{name}-restored.png').write_bytes(png)
        result=dict(case=name,old_pid=old,new_pid=new,task_id=task,same_task=True,journal_unchanged=True,
                    progress_unchanged=True,state=state,launch=launch,screenshot_sha256=hashlib.sha256(png).hexdigest())
        (OUT/f'{name}.json').write_text(json.dumps(result,indent=2)+'\n')
        print(name,'PASS',old,'->',new,flush=True)
        return result

    def run(self, cases):
        OUT.mkdir(parents=True,exist_ok=True)
        reference = json.loads((ROOT/'docs/options-2026-12-11/evidence/identities-results.json').read_text())
        expected = reference['sha256']['app/build/outputs/apk/debug/app-debug.apk']
        apk_path = self.shell('pm','path',PACKAGE).removeprefix('package:')
        actual = self.shell('sha256sum',apk_path).split()[0]
        if actual != expected: raise AssertionError('Installed APK is not the validated Options baseline')
        (OUT/'apk-identity.json').write_text(json.dumps(dict(expected=expected,installed=actual,source_commit='6813f20bc993b9aaeee22fab06c47075c32da911'),indent=2)+'\n')
        temporary=Path(tempfile.mkdtemp(prefix='basti-process-preserved-'))
        self.shell('am','force-stop',PACKAGE)
        archive=self.private('tar','cf','-','no_backup','shared_prefs','files','app_webview')
        (temporary/'before.tar').write_bytes(archive)
        settings_commands=['wm size','wm density','settings get system font_scale','settings get system accelerometer_rotation',
                           'settings get system user_rotation','settings get global window_animation_scale',
                           'settings get global transition_animation_scale','settings get global animator_duration_scale']
        settings={c:self.shell(*c.split()) for c in settings_commands}
        (OUT/'preservation.json').write_text(json.dumps(dict(backup=str(temporary),files=manifest(archive),settings=settings),indent=2)+'\n')
        try:
            self.shell('input','keyevent','KEYCODE_WAKEUP');self.shell('wm','dismiss-keyguard')
            self.shell('wm','size','1080x1920')
            for key in ['window_animation_scale','transition_animation_scale','animator_duration_scale']:
                self.shell('settings','put','global',key,'0')
            results=[self.case(kind,lang) for kind,lang in cases]
            (OUT/'results.json').write_text(json.dumps(results,indent=2)+'\n')
        finally:
            self.shell('am','force-stop',PACKAGE)
            stamp=str(time.time_ns())
            self.shell('run-as',PACKAGE,'sh','-c',f"'mkdir -p cache/process-recovery-restore-{stamp}; mv no_backup shared_prefs files app_webview cache/process-recovery-restore-{stamp}/'")
            self.call('exec-in','run-as',PACKAGE,'tar','xf','-',input=archive)
            matched=False
            for _ in range(3):
                observed=manifest(self.private('tar','cf','-','no_backup','shared_prefs','files','app_webview'))
                if observed==manifest(archive): matched=True;break
                time.sleep(.5)
            for command,value in settings.items():
                if command.startswith('wm '):
                    override=re.search(r'Override (?:size|density): (.+)',value)
                    self.shell('wm',command.split()[1],override.group(1) if override else 'reset')
                else:
                    _,_,namespace,key=command.split()
                    self.shell('settings','delete' if value=='null' else 'put',namespace,key,*([] if value=='null' else [value]))
            restored={c:self.shell(*c.split()) for c in settings}
            (OUT/'restoration.json').write_text(json.dumps(dict(files_match=matched,file_count=len(observed),settings_match=restored==settings,
                                                                backup=str(temporary),generated=f'cache/process-recovery-restore-{stamp}'),indent=2)+'\n')
            assert matched and restored==settings,'Restoration did not verify; original archive retained'


if __name__=='__main__':
    parser=argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--serial',default='emulator-5554')
    parser.add_argument('--case',choices=['tray-en','tray-de','five-en','five-de','ten-en','ten-de'])
    args=parser.parse_args()
    cases=[args.case.split('-')] if args.case else [(kind,lang) for kind in JOURNALS for lang in ['en','de']]
    Probe(args.serial).run(cases)
