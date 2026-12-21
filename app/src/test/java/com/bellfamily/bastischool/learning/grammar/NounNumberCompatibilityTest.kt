package com.bellfamily.bastischool.learning.grammar

import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.progress.*
import com.bellfamily.bastischool.learning.session.*
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File

class NounNumberCompatibilityTest {
    @get:Rule val temp=TemporaryFolder()
    private fun fixture(name:String)=checkNotNull(javaClass.getResourceAsStream("/noun-number-v1/$name")).use { it.readBytes() }

    @Test fun publishedWrongSolvedAndCompletedJournalsKeepExactPlansAndContinueBeforeV2() {
        for(round in RoundLength.entries) for(phase in listOf("wrong","solved","completed")) {
            val name="${round.count}-$phase"
            val original=fixture("$name.bin")
            val checkpoint=fixture("$name.checkpoint")
            val disk=AtomicProgressStorage(temp.newFolder(),JvmAtomicCommit).also { it.access { tx->tx.replace(original) } }
            val progress=ProgressFixtures.repository(temp.newFolder())
            fun open():DurableSessionHost=NounNumberContent.host(disk,progress).also {
                assertTrue(it.open(SessionId("ignored-new-settings"),RoundLength.TEN,999,ContentLanguage.ENGLISH).isEmpty())
            }
            var host=open()
            assertArrayEquals(checkpoint,SessionCheckpoint.encode(host.state!!))
            assertArrayEquals(original,disk.access {it.read()!!})
            assertEquals(1,host.state!!.plan.activityRevision)
            assertEquals(ContentVersion(1,1),host.state!!.plan.contentVersion)
            assertEquals(ContentLanguage.GERMAN,host.state!!.language)
            assertTrue(ProgressFixtures.records(progress).isEmpty())
            while(host.state!!.phase!=SessionPhase.COMPLETED) {
                var s=host.state!!
                if(s.current.answer==AnswerState.RETRY_AVAILABLE) {
                    host.dispatch(SessionAction.Retry(AttemptId(s.task.id,s.current.attempts)));s=host.state!!
                }
                if(!s.current.locked) host.dispatch(SessionAction.Answer(s.nextAttempt!!,s.task.question.correct))
                val solved=SessionCheckpoint.encode(host.state!!)
                host=open();assertArrayEquals(solved,SessionCheckpoint.encode(host.state!!))
                host.dispatch(SessionAction.Next(host.state!!.task.id))
            }
            val events=ProgressFixtures.records(progress).map {it.event}
            val expectedAttempts=when(phase) {"wrong"->round.count;"solved"->round.count-1;else->0}
            assertEquals(expectedAttempts,events.filterIsInstance<AttemptEvent>().size)
            assertTrue(events.all {it.origin.activityRevision==1 && it.origin.contentVersion==ContentVersion(1,1)})
            val completed=SessionCheckpoint.encode(host.state!!)
            host=open();host.retryWrites()
            assertArrayEquals(completed,SessionCheckpoint.encode(host.state!!))
            assertEquals(events,ProgressFixtures.records(progress).map {it.event})
            host.newRound(SessionId("expanded-$name"),round,173L,ContentLanguage.ENGLISH)
            assertEquals(3,host.state!!.plan.activityRevision)
            assertEquals(ContentVersion(1,3),host.state!!.plan.contentVersion)
            NounNumberContent.validate(host.state!!)
        }
    }

    @Test fun v1CannotClaimNewWordIdentityAndMalformedBytesStayRejected() {
        val saved=(NounNumberContent.restore(fixture("5-wrong.checkpoint")) as SessionRestoreResult.Restored).state
        val word=NounNumberContent.newWords.first()
        val question=NounNumberContent.question(word.group(1).id,listOf(word.group(1).id,word.group(2).id))
        val p=saved.plan
        val forged=SessionPlan(p.id,p.activity,p.activityRevision,p.contentVersion,p.policy,
            listOf(ChoiceTask(p.tasks.first().id,question))+p.tasks.drop(1),p.completionText)
        val counterfeit=com.bellfamily.bastischool.learning.content.BundledContentRepository(ContentVersion(1,1),NounNumberContent.groups,emptyList())
        val state=SessionReducer.start(forged,ContentLanguage.GERMAN,counterfeit).state
        assertTrue(NounNumberContent.restore(SessionCheckpoint.encode(state)) is SessionRestoreResult.Rejected)
        assertTrue(NounNumberContent.restore(byteArrayOf(1,2,3)) is SessionRestoreResult.Rejected)
    }
    @Test fun publishedV2WrongSolvedAndCompletedJournalsKeepExactPlansAndContinueBeforeV3() {
        fun legacyFixture(name:String)=checkNotNull(javaClass.getResourceAsStream("/noun-number-v2/$name")).use { it.readBytes() }
        for(round in RoundLength.entries) for(phase in listOf("wrong","solved","completed")) {
            val name="${round.count}-$phase"
            val original=legacyFixture("$name.bin")
            val checkpoint=legacyFixture("$name.checkpoint")
            val disk=AtomicProgressStorage(temp.newFolder(),JvmAtomicCommit).also { it.access { tx->tx.replace(original) } }
            val progress=ProgressFixtures.repository(temp.newFolder())
            fun open():DurableSessionHost=NounNumberContent.host(disk,progress).also {
                assertTrue(it.open(SessionId("ignored-v3-settings"),RoundLength.TEN,999,ContentLanguage.ENGLISH).isEmpty())
            }
            var host=open()
            assertArrayEquals(checkpoint,SessionCheckpoint.encode(host.state!!))
            assertArrayEquals(original,disk.access {it.read()!!})
            assertEquals(2,host.state!!.plan.activityRevision)
            assertEquals(ContentVersion(1,2),host.state!!.plan.contentVersion)
            assertEquals(ContentLanguage.GERMAN,host.state!!.language)
            assertTrue(ProgressFixtures.records(progress).isEmpty())
            while(host.state!!.phase!=SessionPhase.COMPLETED) {
                var state=host.state!!
                if(state.current.answer==AnswerState.RETRY_AVAILABLE) {
                    host.dispatch(SessionAction.Retry(AttemptId(state.task.id,state.current.attempts)))
                    state=host.state!!
                }
                if(!state.current.locked) host.dispatch(SessionAction.Answer(state.nextAttempt!!,state.task.question.correct))
                val solved=SessionCheckpoint.encode(host.state!!)
                host=open();assertArrayEquals(solved,SessionCheckpoint.encode(host.state!!))
                host.dispatch(SessionAction.Next(host.state!!.task.id))
            }
            val events=ProgressFixtures.records(progress).map {it.event}
            val expectedAttempts=when(phase) {"wrong"->round.count;"solved"->round.count-1;else->0}
            assertEquals(expectedAttempts,events.filterIsInstance<AttemptEvent>().size)
            assertTrue(events.all {it.origin.activityRevision==2 && it.origin.contentVersion==ContentVersion(1,2)})
            val completed=SessionCheckpoint.encode(host.state!!)
            host=open();host.retryWrites()
            assertArrayEquals(completed,SessionCheckpoint.encode(host.state!!))
            assertEquals(events,ProgressFixtures.records(progress).map {it.event})
            host.newRound(SessionId("clothing-v3-$name"),round,173L,ContentLanguage.ENGLISH)
            assertEquals(3,host.state!!.plan.activityRevision)
            assertEquals(ContentVersion(1,3),host.state!!.plan.contentVersion)
            NounNumberContent.validate(host.state!!)
        }
    }

}
