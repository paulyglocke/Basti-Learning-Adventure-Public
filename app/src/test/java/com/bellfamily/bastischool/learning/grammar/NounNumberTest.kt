package com.bellfamily.bastischool.learning.grammar

import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.progress.*
import com.bellfamily.bastischool.learning.session.*
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File

class NounNumberTest {
    @get:Rule val temp = TemporaryFolder()
    @Test fun everydayFormsAreExplicitInBothLanguagesAndArtworkExists() {
        val expected = listOf(
            listOf("food.banana", "one banana", "two bananas", "three bananas", "eine Banane", "zwei Bananen", "drei Bananen"),
            listOf("food.apple", "one apple", "two apples", "three apples", "ein Apfel", "zwei Äpfel", "drei Äpfel"),
            listOf("food.orange", "one orange", "two oranges", "three oranges", "eine Orange", "zwei Orangen", "drei Orangen"),
            listOf("school.book", "one book", "two books", "three books", "ein Buch", "zwei Bücher", "drei Bücher"),
            listOf("school.pencil", "one pencil", "two pencils", "three pencils", "ein Bleistift", "zwei Bleistifte", "drei Bleistifte"),
            listOf("school.bag", "one backpack", "two backpacks", "three backpacks", "ein Rucksack", "zwei Rucksäcke", "drei Rucksäcke"),
            listOf("home.box", "one box", "two boxes", "three boxes", "eine Schachtel", "zwei Schachteln", "drei Schachteln"),
            listOf("home.brush", "one brush", "two brushes", "three brushes", "eine Bürste", "zwei Bürsten", "drei Bürsten"),
            listOf("clothing.shoe", "one shoe", "two shoes", "three shoes", "ein Schuh", "zwei Schuhe", "drei Schuhe"),
            listOf("body.tooth", "one tooth", "two teeth", "three teeth", "ein Zahn", "zwei Zähne", "drei Zähne"),
            listOf("clothing.sock", "one sock", "two socks", "three socks", "eine Socke", "zwei Socken", "drei Socken"),
            listOf("clothing.coat", "one coat", "two coats", "three coats", "ein Mantel", "zwei Mäntel", "drei Mäntel"),
            listOf("clothing.hat", "one hat", "two hats", "three hats", "ein Hut", "zwei Hüte", "drei Hüte"),
            listOf("clothing.glove", "one glove", "two gloves", "three gloves", "ein Handschuh", "zwei Handschuhe", "drei Handschuhe"))
        assertEquals(expected.map { it[0] }, NounNumberContent.words.map { it.vocabulary.value })
        expected.forEach { forms ->
            val word = NounNumberContent.word(ContentId(forms[0]))
            for(count in 1..3) {
                assertEquals(forms[count], word.group(count).text.speech.en)
                assertEquals(forms[count + 3], word.group(count).text.speech.de)
                assertEquals(count, NounNumberContent.group(word.group(count).id).count)
            }
            val bytes = File("src/main/assets", word.item.artwork!!).readBytes()
            assertTrue(bytes.size > 100)
            if(word.item.artwork!!.endsWith(".png")) assertArrayEquals(byteArrayOf(-119,80,78,71),bytes.take(4).toByteArray())
            else if (word.item.artwork!!.endsWith(".webp")) {
                assertEquals("RIFF", bytes.copyOfRange(0, 4).toString(Charsets.US_ASCII))
                assertEquals("WEBP", bytes.copyOfRange(8, 12).toString(Charsets.US_ASCII))
            } else assertArrayEquals(byteArrayOf(-1,-40),bytes.take(2).toByteArray())
        }
        assertEquals(42, NounNumberContent.groups.map { it.id }.distinct().size)
        assertThrows(IllegalArgumentException::class.java) { NounNumberContent.words.first().group(0) }
        assertThrows(IllegalArgumentException::class.java) { NounNumberContent.contrast(ContentId("food.banana"), 1) }
    }
    @Test fun frozenRoundsBalanceBothFormsAndAnswerPositionsWithoutDuplicateFacts() {
        for(round in RoundLength.entries) for(seed in 0L..100L) {
            fun start() = SessionReducer.start((NounNumberContent.generate(SessionId("grammar"), round, seed) as GenerationResult.Generated).plan,
                ContentLanguage.ENGLISH, NounNumberContent.repository).state
            val s = start(); NounNumberContent.validate(s)
            assertArrayEquals(SessionCheckpoint.encode(s), SessionCheckpoint.encode(start()))
            val tasks = s.plan.tasks
            assertEquals(round.count, tasks.size)
            val nouns=tasks.map { NounNumberContent.group(it.question.correct).vocabulary }
            assertEquals(round.count,nouns.distinct().size)
            assertEquals(if(round==RoundLength.TEN)4 else 2,nouns.count {id -> NounNumberContent.newWords.any { it.vocabulary==id }})
            assertEquals(round.count, tasks.map { it.question.correct }.distinct().size)
            assertTrue(tasks.count { NounNumberContent.group(it.question.correct).count == 1 } in round.count/2..(round.count+1)/2)
            assertTrue(tasks.count { it.question.choices.first() == it.question.correct } in round.count/2..(round.count+1)/2)
            tasks.forEach { task ->
                val q = task.question; val groups = q.choices.map(NounNumberContent::group)
                assertEquals(1, groups.count { it.count == 1 }); assertEquals(1, groups.count { it.count > 1 })
                assertEquals(1, groups.map { it.vocabulary }.distinct().size)
                assertEquals(setOf(q.correct), q.acceptedAnswers)
            }
        }
    }
    @Test fun hintsWrongAnswersLanguageAndCompletionRestoreWithDeduplicatedEvidence() {
        for(round in RoundLength.entries) {
            val disk = AtomicProgressStorage(temp.newFolder(), JvmAtomicCommit)
            val progress = ProgressFixtures.repository(temp.newFolder())
            fun restore(): DurableSessionHost = NounNumberContent.host(disk, progress).also {
                it.open(SessionId("grammar"), round, 12, ContentLanguage.ENGLISH)
            }
            var host = restore(); val first = host.state!!
            host.dispatch(SessionAction.Replay(first.task.id)); host.dispatch(SessionAction.Hint(first.task.id))
            assertEquals(0, host.state!!.current.attempts)
            assertTrue(ProgressFixtures.records(progress).isEmpty())
            val wrong = first.task.question.choices.single { it != first.task.question.correct }
            host.dispatch(SessionAction.Answer(first.nextAttempt!!, wrong))
            host.dispatch(SessionAction.Language(ContentLanguage.GERMAN))
            val before = SessionCheckpoint.encode(host.state!!)
            host = restore(); assertArrayEquals(before, SessionCheckpoint.encode(host.state!!))
            host.dispatch(SessionAction.Retry(AttemptId(first.task.id, 1)))
            repeat(round.count) {
                val s = host.state!!; val answer = SessionAction.Answer(s.nextAttempt!!, s.task.question.correct)
                host.dispatch(answer); host.dispatch(answer)
                val saved = SessionCheckpoint.encode(host.state!!); host = restore()
                assertArrayEquals(saved, SessionCheckpoint.encode(host.state!!))
                host.dispatch(SessionAction.Next(host.state!!.task.id))
            }
            host = restore(); host.retryWrites()
            assertEquals(CompletionState.ACKNOWLEDGED, host.state!!.completion)
            val events = ProgressFixtures.records(progress).map { it.event }
            val attempts = events.filterIsInstance<AttemptEvent>()
            assertEquals(round.count + 1, attempts.size)
            assertTrue(attempts.drop(1).all { it.language == ContentLanguage.GERMAN })
            assertEquals(2, attempts.map { it.evidence.skill }.distinct().size)
            assertTrue(attempts.first().support.hint); assertEquals(1, attempts.first().support.replays)
            assertTrue(attempts.all { it.origin.activity == NounNumberContent.activity })
            assertEquals(round.count, events.filterIsInstance<CompletionEvent>().single().tasks.size)
        }
    }
    @Test fun semanticallyAlteredSavedQuestionIsRejected() {
        val original = (NounNumberContent.generate(SessionId("grammar"), RoundLength.FIVE, 1) as GenerationResult.Generated).plan
        val q = original.tasks.first().question
        val tampered = ChoiceQuestion(q.definition, q.skill, q.context, q.difficulty, ContentText.plain("Different", "Anders"),
            q.choices, q.correct, q.correctFeedback, q.wrongFeedback, q.hint)
        val plan = SessionPlan(original.id, original.activity, original.activityRevision, original.contentVersion, original.policy,
            listOf(ChoiceTask(original.tasks.first().id, tampered)) + original.tasks.drop(1), original.completionText)
        val state = SessionReducer.start(plan, ContentLanguage.ENGLISH, NounNumberContent.repository).state
        assertThrows(IllegalArgumentException::class.java) { NounNumberContent.validate(state) }
    }
}
