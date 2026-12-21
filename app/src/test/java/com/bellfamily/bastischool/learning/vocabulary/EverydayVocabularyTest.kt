package com.bellfamily.bastischool.learning.vocabulary

import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.progress.*
import com.bellfamily.bastischool.learning.session.*
import com.bellfamily.bastischool.learning.grammar.NounNumberContent
import com.bellfamily.bastischool.ui.vocabulary.VocabularyArtwork
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

class EverydayVocabularyTest {
    @get:Rule val temp=TemporaryFolder()
    @Test fun canonicalMeaningsExamplesAndPicturesAreSharedAcrossVocabularyAndGrammar() {
        val expected=mapOf("home.box" to ("Box" to "Schachtel"),"home.brush" to ("Brush" to "Bürste"),
            "clothing.shoe" to ("Shoe" to "Schuh"),"body.tooth" to ("Tooth" to "Zahn"))
        assertEquals(expected.keys,VocabularyContent.everydayPack.items.map {it.id.value}.toSet())
        assertEquals(30,VocabularyContent.categories.flatMap(VocabularyContent::items).map {it.id}.distinct().size)
        for(item in VocabularyContent.everydayPack.items) {
            val label=expected.getValue(item.id.value)
            assertEquals(label.first,item.text.speech.en);assertEquals(label.second,item.text.speech.de)
            assertSame(item,NounNumberContent.word(item.id).item)
            assertEquals(item.artwork,VocabularyArtwork.paths[item.id])
            assertTrue(item.example.speech.en.isNotBlank());assertTrue(item.example.speech.de.isNotBlank())
        }
        assertEquals("I brush my hair.",VocabularyContent.item(ContentId("home.brush")).example.speech.en)
        assertEquals("Ich ziehe meine Schuhe an.",VocabularyContent.item(ContentId("clothing.shoe")).example.speech.de)
        assertEquals(5,VocabularyContent.categories.size)
    }
    @Test fun bothDirectionsCoverFourWordsBeforeRepeatingAndRestoreExactFiveAndTenRounds() {
        for(phase in listOf(VocabularyPhase.FIND,VocabularyPhase.NAME)) for(round in RoundLength.entries) for(seed in 0L..40L) {
            fun start():SessionState {
                val plan=(VocabularyContent.generate(phase,VocabularyContent.everyday,SessionId("everyday"),round,seed) as GenerationResult.Generated).plan
                return SessionReducer.start(plan,ContentLanguage.GERMAN,VocabularyContent.everydayPack.repository).state
            }
            val s=start();VocabularyContent.validate(phase,VocabularyContent.everyday,s)
            val targets=s.plan.tasks.map {it.question.correct}
            assertTrue(targets.chunked(4).all {it.distinct().size==it.size})
            assertTrue(targets.zipWithNext().none {(a,b)->a==b})
            assertEquals(round.count,s.plan.tasks.map {it.question.definition}.distinct().size)
            s.plan.tasks.forEach {task ->
                assertEquals(VocabularyContent.everydayPack.items.map {it.id}.toSet(),task.question.choices.toSet())
                assertTrue(task.question.correct in task.question.choices)
            }
            val bytes=SessionCheckpoint.encode(s)
            assertArrayEquals(bytes,SessionCheckpoint.encode(start()))
            val restored=SessionCheckpoint.restore(bytes,VocabularyContent.activity(phase,VocabularyContent.everyday),1,
                VocabularyContent.everydayPack.repository) as SessionRestoreResult.Restored
            VocabularyContent.validate(phase,VocabularyContent.everyday,restored.state)
            assertArrayEquals(bytes,SessionCheckpoint.encode(restored.state))
            assertTrue(SessionCheckpoint.restore(bytes,VocabularyContent.activity(phase,VocabularyContent.food),1,
                VocabularyContent.foodPack.repository) is SessionRestoreResult.Rejected)
        }
    }
    @Test fun browsingAndBothDurableQuizzesHaveSeparateStableStorageAndProgressIdentities() {
        val selection=VocabularySelectionStore(AtomicProgressStorage(temp.newFolder(),JvmAtomicCommit))
        for(item in VocabularyContent.everydayPack.items) for(phase in VocabularyPhase.entries) {
            val s=VocabularySelection(item.id,phase,VocabularyContent.everyday)
            selection.write(s);assertEquals(s,selection.read())
        }
        for(phase in listOf(VocabularyPhase.FIND,VocabularyPhase.NAME)) {
            val disk=AtomicProgressStorage(temp.newFolder(),JvmAtomicCommit)
            val progress=ProgressFixtures.repository(temp.newFolder())
            fun open()=VocabularyContent.host(phase,VocabularyContent.everyday,disk,progress).also {
                it.open(SessionId("everyday-${phase.name}"),RoundLength.TEN,9,ContentLanguage.ENGLISH)
            }
            var host=open()
            host.dispatch(SessionAction.Hint(host.state!!.task.id))
            val first=host.state!!
            host.dispatch(SessionAction.Answer(first.nextAttempt!!,first.task.question.choices.first {it!=first.task.question.correct}))
            val bytes=SessionCheckpoint.encode(host.state!!)
            host=open();assertArrayEquals(bytes,SessionCheckpoint.encode(host.state!!))
            host.dispatch(SessionAction.Retry(AttemptId(first.task.id,1)))
            while(host.state!!.phase!=SessionPhase.COMPLETED) {
                val s=host.state!!;host.dispatch(SessionAction.Answer(s.nextAttempt!!,s.task.question.correct))
                host.dispatch(SessionAction.Next(s.task.id))
            }
            host=open();host.retryWrites()
            val events=ProgressFixtures.records(progress).map {it.event}
            assertEquals(11,events.filterIsInstance<AttemptEvent>().size)
            assertEquals(1,events.filterIsInstance<CompletionEvent>().size)
            assertTrue(events.all {it.origin.activity==VocabularyContent.activity(phase,VocabularyContent.everyday)})
            assertTrue(events.none {it.origin.activity==NounNumberContent.activity})
        }
        assertThrows(IllegalArgumentException::class.java) {VocabularySelection(ContentId("home.box"),category=VocabularyContent.food)}
    }
}
