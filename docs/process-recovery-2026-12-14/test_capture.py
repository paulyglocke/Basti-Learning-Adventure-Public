import importlib.util
from pathlib import Path
import unittest
from unittest.mock import patch

spec = importlib.util.spec_from_file_location('process_probe', Path(__file__).with_name('capture.py'))
probe = importlib.util.module_from_spec(spec)
spec.loader.exec_module(probe)


class DeviceGuardsTest(unittest.TestCase):
    def test_physical_or_unspecified_serial_is_rejected_before_any_adb_call(self):
        for serial in ['physical-phone', '', 'all', 'emulator-5554; echo unsafe']:
            with patch.object(probe.subprocess, 'run') as invoke:
                with self.assertRaises(ValueError): probe.Probe(serial)
                invoke.assert_not_called()

    def test_non_emulator_guest_is_rejected_before_avd_or_mutation(self):
        with patch.object(probe.Probe, 'call', return_value=b'0\n') as invoke:
            with self.assertRaisesRegex(ValueError, 'Not an emulator'): probe.Probe('emulator-5554')
            invoke.assert_called_once_with('shell', 'getprop', 'ro.kernel.qemu')

    def test_other_avd_is_rejected_before_any_mutation(self):
        with patch.object(probe.Probe, 'call', side_effect=[b'1\n', b'Stable_Personal_Device\nOK\n']) as invoke:
            with self.assertRaisesRegex(ValueError, 'owned Basti'): probe.Probe('emulator-5554')
            self.assertEqual(2, invoke.call_count)
            self.assertEqual(('emu','avd','name'), invoke.call_args.args)

    def test_corrupt_journal_is_never_accepted_as_restored_work(self):
        for value in [b'', b'not-a-checkpoint', b'\0'*120]:
            with self.assertRaises(ValueError): probe.decode_state(value)


class SavedStateGuardTest(unittest.TestCase):
    def test_requires_matching_task_stopped_state_and_retained_bundle(self):
        record = ('* Hist  #0: ActivityRecord{abc u0 ' + probe.PACKAGE + '/.MainActivity t42}\n'
                  ' mHaveState=true mIcicle=Bundle[mParcelledData.dataSize=100]\n state=STOPPED\n')
        self.assertTrue(probe.saved_stopped_record(record, '42'))
        self.assertFalse(probe.saved_stopped_record(record, '43'))
        for before, after in [('STOPPED','RESUMED'),('mHaveState=true','mHaveState=false'),('mIcicle=Bundle','mIcicle=null')]:
            self.assertFalse(probe.saved_stopped_record(record.replace(before,after),'42'))

    def test_another_activity_saved_state_does_not_satisfy_this_app(self):
        record = '* Hist #0: ActivityRecord{abc u0 example.other/.MainActivity t42}\n mHaveState=true mIcicle=Bundle[] state=STOPPED'
        self.assertFalse(probe.saved_stopped_record(record, '42'))


if __name__ == '__main__': unittest.main()
