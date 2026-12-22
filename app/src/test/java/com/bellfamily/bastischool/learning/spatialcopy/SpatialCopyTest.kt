package com.bellfamily.bastischool.learning.spatialcopy

import com.bellfamily.bastischool.audio.*
import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.progress.*
import com.bellfamily.bastischool.learning.session.*
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.IOException

class SpatialCopyTest {
    @get:Rule val temp = TemporaryFolder()
    private fun disk() = AtomicProgressStorage(temp.newFolder(), JvmAtomicCommit)
    private fun progress() = FileProgressRepository(disk(), ProgressClock { 1 })
    private fun start(round: RoundLength = RoundLength.FIVE) = SpatialCopy.start(SessionId("copy"), round, 7, ContentLanguage.ENGLISH)
    private fun act(s: SpatialCopy.State, a: SpatialCopy.Action) = SpatialCopy.reduce(s, a)
    private fun arrange(initial: SpatialCopy.State, board: List<ContentId?>): SpatialCopy.State {
        var s = initial
        SpatialCopy.shapes.forEach { id -> s = act(s, SpatialCopy.Action.Select(id)); s = act(s, SpatialCopy.Action.Remove) }
        board.forEachIndexed { index, id -> if (id != null) {
            s = act(s, SpatialCopy.Action.Select(id)); s = act(s, SpatialCopy.Action.Cell(index))
        } }
        return s
    }
    private fun solve(h: SpatialCopyHost) {
        SpatialCopy.shapes.forEach { id -> h.dispatch(SpatialCopy.Action.Select(id)); h.dispatch(SpatialCopy.Action.Remove) }
        h.state!!.task.target.forEachIndexed { i, id -> if (id != null) {
            h.dispatch(SpatialCopy.Action.Select(id)); h.dispatch(SpatialCopy.Action.Cell(i))
        } }
        h.dispatch(SpatialCopy.Action.Check)
    }
    @Test fun seededAuthoredPlansBalanceTwoAndThreeShapesAndDoNotRepeatAtRoundBoundaries() {
        val seen = mutableSetOf<SpatialCopyTask>()
        for (round in RoundLength.entries) for (seed in 0L..300) {
            val plan = SpatialCopy.generate(round, seed)
            assertEquals(plan, SpatialCopy.generate(round, seed))
            assertEquals(round.count, plan.distinctBy { it.key }.size)
            assertTrue(plan.zipWithNext().all { (a, b) -> a.count != b.count })
            assertTrue(kotlin.math.abs(plan.count { it.count == 2 } - plan.count { it.count == 3 }) <= 1)
            plan.forEach { assertTrue(SpatialCopy.validBoard(it.target)); assertTrue(it.count in 2..3) }
            val again = SpatialCopy.generate(round, seed, plan)
            assertNotEquals(plan.first(), again.first()); assertNotEquals(plan.last(), again.first())
            seen += plan
        }
        assertEquals(SpatialCopy.bank.toSet(), seen)
    }
    @Test fun selectionMovementSwapReplacementRemovalAndUndoAreReversibleAndUnscored() {
        var s = start(); val c = SpatialCopy.shapes[0]; val square = SpatialCopy.shapes[1]
        assertSame(s, act(s, SpatialCopy.Action.Check))
        assertSame(s, act(s, SpatialCopy.Action.Cell(-1)))
        s = act(s, SpatialCopy.Action.Select(c)); s = act(s, SpatialCopy.Action.Cell(0))
        s = act(s, SpatialCopy.Action.Cell(3))
        assertEquals(listOf(null, null, null, c), s.current.board)
        s = act(s, SpatialCopy.Action.Select(square)); s = act(s, SpatialCopy.Action.Cell(1))
        s = act(s, SpatialCopy.Action.Cell(3))
        assertEquals(listOf(null, c, null, square), s.current.board)
        val before = s; s = act(s, SpatialCopy.Action.Remove)
        assertEquals(listOf(null, c, null, null), s.current.board)
        s = act(s, SpatialCopy.Action.Undo); assertEquals(before, s)
        s = act(s, SpatialCopy.Action.Select(SpatialCopy.shapes[2])); s = act(s, SpatialCopy.Action.Cell(1))
        assertFalse(c in s.current.board)
        assertEquals(0, s.current.attempts)
        assertEquals(start().tasks, s.tasks)
    }
    @Test fun changedExplicitChecksPreserveWrongWorkAndEmptyPositionsUntilTheChildCorrectsIt() {
        var s = start()
        val wrong = s.task.target.reversed()
        s = arrange(s, wrong); s = act(s, SpatialCopy.Action.Check)
        assertTrue(s.needsCorrection); assertFalse(s.solved); assertEquals(1, s.current.attempts)
        assertEquals(wrong, s.current.board); assertSame(s, act(s, SpatialCopy.Action.Check))
        s = act(s, SpatialCopy.Action.Remove); s = act(s, SpatialCopy.Action.Undo)
        assertTrue(s.needsCorrection); assertSame(s, act(s, SpatialCopy.Action.Check))
        s = arrange(s, s.task.target); assertFalse(s.solved)
        s = act(s, SpatialCopy.Action.Check); assertTrue(s.solved); assertEquals(2, s.current.attempts)
        for (a in listOf(SpatialCopy.Action.Check, SpatialCopy.Action.Undo, SpatialCopy.Action.Remove, SpatialCopy.Action.Cell(0))) assertSame(s, act(s, a))
        val next = act(s, SpatialCopy.Action.Next)
        assertEquals(1, next.index); assertNull(next.selected); assertTrue(next.undo.isEmpty())
        assertEquals(List<ContentId?>(4) { null }, next.current.board)
    }
    @Test fun undoHistoryIsBoundedAndNeverErasesAttemptsOrSupport() {
        var s = start()
        s = act(s, SpatialCopy.Action.Select(SpatialCopy.shapes.first()))
        repeat(110) { s = act(s, SpatialCopy.Action.Cell(0)); s = act(s, SpatialCopy.Action.Remove) }
        assertEquals(100, s.undo.size)
        s = arrange(s, s.task.target.reversed()); s = act(s, SpatialCopy.Action.Check)
        s = act(s, SpatialCopy.Action.Replay); val checked = s.current.checked
        s = act(s, SpatialCopy.Action.Remove); s = act(s, SpatialCopy.Action.Undo)
        assertEquals(checked, s.current.board); assertEquals(1, s.current.attempts)
        assertEquals(1, s.current.support.replays); assertTrue(s.current.support.hint)
    }
    @Test fun companionAndHelpAreUnscoredAndDoNotInferParentParticipationOrPhysicalSuccess() {
        val d = disk(); val p = progress(); val h = SpatialCopyHost(d, p)
        h.open(SessionId("companion"), RoundLength.FIVE, 1, ContentLanguage.ENGLISH)
        h.dispatch(SpatialCopy.Action.Help); h.dispatch(SpatialCopy.Action.Companion)
        h.dispatch(SpatialCopy.Action.Replay)
        assertTrue(h.state!!.helpShown && h.state!!.companionShown)
        assertFalse(h.state!!.current.support.parentHelp)
        assertEquals(0, h.state!!.current.attempts)
        assertTrue((p.read() as ProgressReadResult.Events).records.isEmpty())
        assertEquals(h.state, SpatialCopyHost.decode(d.access { it.read() }!!).first)
    }
    @Test fun fiveAndTenRoundsRestorePartialWrongSolvedAndCompletedPhasesAndDeliverExactlyOnce() {
        for (round in RoundLength.entries) {
            val d = disk(); val p = progress(); var h = SpatialCopyHost(d, p)
            assertTrue(h.open(SessionId("round-${round.name}"), round, 8, ContentLanguage.GERMAN))
            h.dispatch(SpatialCopy.Action.Select(SpatialCopy.shapes.first())); h.dispatch(SpatialCopy.Action.Cell(0))
            val partial = h.state!!
            assertTrue((p.read() as ProgressReadResult.Events).records.isEmpty())
            h = SpatialCopyHost(d, p); assertFalse(h.open(SessionId("ignored"), RoundLength.FIVE, 99, ContentLanguage.ENGLISH))
            assertEquals(partial, h.state)
            repeat(round.count) {
                solve(h); val solved = h.state!!
                h = SpatialCopyHost(d, p); h.open(SessionId("ignored"), round, 1, ContentLanguage.ENGLISH)
                assertEquals(solved, h.state)
                h.dispatch(SpatialCopy.Action.Next)
            }
            val completed = h.state!!; assertTrue(completed.completed && completed.acknowledged)
            h = SpatialCopyHost(d, p); h.open(SessionId("ignored"), round, 99, ContentLanguage.ENGLISH)
            assertEquals(completed, h.state)
            h.dispatch(SpatialCopy.Action.Next)
            val records = (p.read() as ProgressReadResult.Events).records
            assertEquals(round.count, records.count { it.event is AttemptEvent })
            assertEquals(1, records.count { it.event is CompletionEvent })
            val event = records.last().event as CompletionEvent
            assertEquals(setOf("skill.reasoning.spatial.copy_2x2"), event.tasks.map { it.evidence.skill.value }.toSet())
            assertTrue(event.tasks.all { it.support.hint && !it.support.parentHelp })
            assertEquals(records, ProgressCodec.decode(ProgressCodec.encode(records)))
            h.again(SessionId("again-${round.name}"), round, 8, ContentLanguage.ENGLISH)
            assertNotEquals(completed.tasks.first(), h.state!!.tasks.first())
        }
    }
    @Test fun snapshotsRetainSelectionHistoryLanguageAndFrozenTargetsAndRejectInvalidData() {
        val initial = start()
        val wrong = act(arrange(initial, initial.task.target.reversed()), SpatialCopy.Action.Check)
        val solved = act(arrange(wrong, wrong.task.target), SpatialCopy.Action.Check)
        for (s in listOf(initial, wrong, solved)) {
            val de = act(s, SpatialCopy.Action.Language(ContentLanguage.GERMAN))
            assertEquals(s.tasks, de.tasks); assertEquals(s.work, de.work); assertEquals(s.undo, de.undo); assertEquals(s.selected, de.selected)
            val bytes = SpatialCopyHost.encode(de, emptyList())
            assertEquals(de, SpatialCopyHost.decode(bytes).first)
            val changed = bytes.copyOf(); changed[20] = (changed[20].toInt() xor 1).toByte()
            for (bad in listOf(changed, bytes + byteArrayOf(1), bytes.copyOf(bytes.size - 1), ByteArray(32001)))
                assertTrue(runCatching { SpatialCopyHost.decode(bad) }.isFailure)
        }
        assertTrue(runCatching { initial.copy(selected = ContentId("unknown.shape")) }.isFailure)
        assertTrue(runCatching { SpatialCopyWork(listOf(SpatialCopy.shapes[0], SpatialCopy.shapes[0], null, null)) }.isFailure)
        assertTrue(runCatching { SpatialCopyHost.decode(SpatialCopyHost.encode(wrong, listOf(SpatialCopy.attempt(solved)))) }.isFailure)
    }
    @Test fun obsoleteRenderedStatesCannotSelectPlaceCheckOrAdvanceLaterWork() {
        val h = SpatialCopyHost(disk(), progress()); h.open(SessionId("stale"), RoundLength.FIVE, 2, ContentLanguage.ENGLISH)
        val old = h.state!!
        h.dispatch(SpatialCopy.Action.Select(SpatialCopy.shapes.first()), old)
        val selected = h.state!!
        h.dispatch(SpatialCopy.Action.Cell(0), old); assertEquals(selected, h.state)
        solve(h); val solved = h.state!!; h.dispatch(SpatialCopy.Action.Next, old); assertEquals(solved, h.state)
        h.dispatch(SpatialCopy.Action.Next, solved); val next = h.state!!
        h.dispatch(SpatialCopy.Action.Check, solved); h.dispatch(SpatialCopy.Action.Cell(0), solved); assertEquals(next, h.state)
    }
    @Test fun acceptedButUncertainProgressRetriesTheSameAttemptAndCompletionKeys() {
        val d = disk(); val actual = progress(); var fail = true
        val flaky = object: ProgressRepository {
            override fun read(query: ProgressQuery) = actual.read(query)
            override fun append(event: ProgressEvent): ProgressWriteResult {
                val result = actual.append(event)
                return if (fail) ProgressWriteResult.Failed(ProgressFailure.IO) else result
            }
        }
        var h = SpatialCopyHost(d, flaky); h.open(SessionId("pending"), RoundLength.FIVE, 5, ContentLanguage.ENGLISH); solve(h)
        assertTrue(h.failure && h.hasPending); val pending = h.state
        h.dispatch(SpatialCopy.Action.Next); assertEquals(pending, h.state)
        fail = false; h = SpatialCopyHost(d, flaky); h.open(SessionId("ignored"), RoundLength.TEN, 8, ContentLanguage.GERMAN)
        assertEquals(pending, h.state); assertFalse(h.failure || h.hasPending)
        assertEquals(1, (actual.read() as ProgressReadResult.Events).records.size)
        h.dispatch(SpatialCopy.Action.Next)
        repeat(4) { solve(h); if (it == 3) fail = true; h.dispatch(SpatialCopy.Action.Next) }
        assertTrue(h.state!!.completed && !h.state!!.acknowledged)
        assertTrue(runCatching { h.again(SessionId("early"), RoundLength.FIVE, 1, ContentLanguage.ENGLISH) }.isFailure)
        h = SpatialCopyHost(d, actual); h.open(SessionId("ignored"), RoundLength.FIVE, 1, ContentLanguage.ENGLISH)
        assertTrue(h.state!!.acknowledged)
        assertEquals(1, (actual.read() as ProgressReadResult.Events).records.count { it.event is CompletionEvent })
    }
    @Test fun uncertainCheckpointWritesConcurrentOwnersAndCorruptionNeverEraseAcceptedWork() {
        val actual = disk(); var fail = false
        val uncertain = object: ProgressStorage {
            override fun <T> access(block: (ProgressTransaction) -> T): T = actual.access { tx -> block(object: ProgressTransaction {
                override fun read() = tx.read()
                override fun replace(bytes: ByteArray) { tx.replace(bytes); if (fail) throw IOException("accepted then interrupted") }
            }) }
        }
        val p = progress(); val h = SpatialCopyHost(uncertain, p)
        h.open(SessionId("checkpoint"), RoundLength.FIVE, 7, ContentLanguage.ENGLISH)
        val stale = SpatialCopyHost(actual, p); stale.open(SessionId("ignored"), RoundLength.FIVE, 7, ContentLanguage.ENGLISH)
        h.dispatch(SpatialCopy.Action.Select(SpatialCopy.shapes.first()))
        fail = true; assertTrue(runCatching { h.dispatch(SpatialCopy.Action.Cell(0)) }.isFailure)
        val bytes = actual.access { it.read() }!!
        assertTrue(runCatching { stale.dispatch(SpatialCopy.Action.Help) }.isFailure)
        assertArrayEquals(bytes, actual.access { it.read() })
        fail = false; h.retryWrites()
        assertEquals(SpatialCopy.shapes.first(), h.state!!.current.board[0]); assertEquals(1, h.state!!.undo.size)
        assertTrue((p.read() as ProgressReadResult.Events).records.isEmpty())
        val bad = bytes.copyOf(); bad[20] = (bad[20].toInt() xor 1).toByte(); actual.access { it.replace(bad) }
        assertTrue(runCatching { h.retryWrites() }.isFailure); assertArrayEquals(bad, actual.access { it.read() })
    }
    @Test fun speechUsesSharedModesAndCancellationAndCompanionIsManual() {
        for (mode in AudioMode.entries) for (language in ContentLanguage.entries) {
            val engine = FakeSpeechEngine(); val audio = SpatialCopyAudio(DefaultAudioController(engine, mode)); audio.visible(true)
            val s = start().copy(language = language)
            audio.speak(s, SpatialCopy.prompt, SpeechKind.QUESTION)
            audio.speak(s, SpatialCopy.feedback(s), SpeechKind.FEEDBACK)
            audio.speak(s, SpatialCopy.hint, SpeechKind.EXPLANATION, true)
            audio.speak(s, SpatialCopy.companion, SpeechKind.EXPLANATION, true)
            audio.speak(s, SpatialCopy.complete, SpeechKind.COMPLETION)
            assertEquals(when (mode) { AudioMode.ALL -> 5; AudioMode.QUESTIONS -> 3; AudioMode.OFF -> 0 }, engine.spoken.size)
            val count = engine.spoken.size; audio.visible(false); audio.speak(s, SpatialCopy.prompt, SpeechKind.QUESTION, true)
            assertEquals(count, engine.spoken.size)
            assertEquals(SpatialCopy.companion, SpatialCopyAudio.current(s.copy(companionShown = true)))
            audio.close()
        }
    }
}
