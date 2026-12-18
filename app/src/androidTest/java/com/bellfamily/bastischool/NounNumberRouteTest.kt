package com.bellfamily.bastischool

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.lifecycle.ViewModelProvider
import androidx.test.core.app.ActivityScenario
import androidx.test.platform.app.InstrumentationRegistry
import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.grammar.NounNumberContent
import com.bellfamily.bastischool.learning.progress.*
import com.bellfamily.bastischool.learning.progress.android.AndroidProgressRepository
import com.bellfamily.bastischool.learning.session.*
import com.bellfamily.bastischool.ui.grammar.NounNumberViewModel
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized
import java.io.File

internal fun isolatedNounNumberStores(block: () -> Unit) {
    val context = InstrumentationRegistry.getInstrumentation().targetContext
    val names = listOf("noun-number-session", "native-progress")
    val backup = File(context.cacheDir, "noun-number-test-${System.nanoTime()}").apply { check(mkdirs()) }
    try {
        names.forEach { name -> val old=File(context.noBackupFilesDir,name); if(old.exists())check(old.renameTo(File(backup,name))) }
        block()
    } finally {
        names.forEach { name ->
            val current=File(context.noBackupFilesDir,name);check(!current.exists() || current.deleteRecursively())
            val old=File(backup,name);if(old.exists())check(old.renameTo(current))
        }
        check(backup.deleteRecursively())
    }
}

@RunWith(Parameterized::class)
class NounNumberRouteTest(private val round: Int) {
    @get:Rule val compose=createEmptyComposeRule()
    companion object { @JvmStatic @Parameterized.Parameters(name="round={0}") fun cases()=listOf(5,10) }
    @Test fun everydayLearningAndSavedPracticeSurviveOptionsLanguageWrongAnswersAndCompletion()=isolatedNounNumberStores {
        val context=InstrumentationRegistry.getInstrumentation().targetContext
        val prefs=context.getSharedPreferences("basti_shell",0)
        val original=prefs.all.filterKeys { it in setOf("lang","audioMode","round","sound") }
        try {
            prefs.edit().putString("lang","en").putString("audioMode","off").putBoolean("sound",false).putInt("round",round).commit()
            ActivityScenario.launch(MainActivity::class.java).use { scenario ->
                fun vm(): NounNumberViewModel { lateinit var vm:NounNumberViewModel;scenario.onActivity {vm=ViewModelProvider(it)[NounNumberViewModel::class.java]};return vm }
                fun settled(practice:Boolean=false) {compose.waitUntil(20_000) {val v=vm();!v.busy&&!v.saveFailed&&v.images.size==NounNumberContent.words.size&&(!practice||v.state!=null)}}
                fun click(tag:String) {
                    val node=compose.onNodeWithTag(tag)
                    if(compose.onAllNodes(hasTestTag(tag) and hasAnyAncestor(hasScrollAction())).fetchSemanticsNodes().isNotEmpty())node.performScrollTo()
                    node.assertIsDisplayed().performClick();settled()
                }
                fun back() {scenario.onActivity {it.onBackPressedDispatcher.onBackPressed()};settled()}
                fun snapshot()=SessionCheckpoint.encode(vm().state!!)
                compose.openHomeActivity("One and Many");settled()
                assertNull(vm().state)
                click("noun-number-model-2");click("noun-number-contrast")
                assertFalse(File(context.noBackupFilesDir,"noun-number-session/events.bin").exists())
                assertTrue((AndroidProgressRepository.create(context).read() as ProgressReadResult.Events).records.isEmpty())
                click("noun-number-word-school.book");click("noun-number-count-3")
                click("shell-options");click("options-language-de");scenario.recreate()
                compose.onNodeWithTag("options-screen").assertExists();back()
                compose.onNodeWithTag("noun-number-phrase-3",useUnmergedTree=true).performScrollTo().assertTextEquals("drei Bücher")
                captureNativeDisplayReview("noun-number-production-de-learn-$round",compose)
                click("noun-number-practise");settled(true)
                assertEquals(round,vm().state!!.plan.tasks.size)
                val wrong=vm().state!!.task.question.choices.single {it!=vm().state!!.task.question.correct}
                click("noun-number-answer-${wrong.value}");assertEquals(AnswerState.RETRY_AVAILABLE,vm().state!!.current.answer)
                val savedWrong=snapshot();scenario.recreate();settled(true);assertArrayEquals(savedWrong,snapshot())
                click("noun-number-help");assertTrue(vm().state!!.current.support.hint)
                click("noun-number-retry");click("noun-number-replay")
                assertEquals(1,vm().state!!.current.attempts)
                click("shell-options");click("options-language-en");click("options-round-${if(round==5)10 else 5}")
                scenario.recreate();back();settled(true)
                assertEquals(ContentLanguage.ENGLISH,vm().state!!.language)
                assertEquals(round,vm().state!!.plan.tasks.size)
                assertEquals(1,vm().state!!.current.attempts);assertTrue(vm().state!!.current.support.hint)
                val firstCorrect=vm().state!!.task.question.correct
                click("noun-number-answer-${firstCorrect.value}")
                assertEquals(AnswerState.CORRECT,vm().state!!.current.answer)
                val answered=snapshot();scenario.recreate();settled(true);assertArrayEquals(answered,snapshot())
                captureNativeDisplayReview("noun-number-production-en-correct-$round",compose)
                click("noun-number-next")
                val task=vm().state!!.task.id
                back();compose.onNodeWithTag("noun-number-practise").performScrollTo().assertExists()
                click("noun-number-practise");settled(true)
                assertEquals(task,vm().state!!.task.id);assertTrue(vm().state!!.current.support.hint)
                while(vm().state!!.phase!=SessionPhase.COMPLETED) {
                    click("noun-number-answer-${vm().state!!.task.question.correct.value}");click("noun-number-next")
                }
                assertEquals(CompletionState.ACKNOWLEDGED,vm().state!!.completion)
                compose.onNodeWithTag("completion-celebration").assertExists()
                compose.onNodeWithTag("balloon-0").performClick()
                val complete=snapshot();scenario.recreate();settled(true);assertArrayEquals(complete,snapshot())
                val events=(AndroidProgressRepository.create(context).read() as ProgressReadResult.Events).records.map {it.event}
                assertEquals(round+1,events.filterIsInstance<AttemptEvent>().size)
                assertEquals(round,events.filterIsInstance<CompletionEvent>().single().tasks.size)
                click("noun-number-again")
                assertEquals(if(round==5)10 else 5,vm().state!!.plan.tasks.size)
                assertEquals(0,vm().state!!.current.attempts)
            }
        } finally {
            val edit=prefs.edit();listOf("lang","audioMode","round","sound").forEach(edit::remove)
            original.forEach {(k,v)->when(v){is String->edit.putString(k,v);is Boolean->edit.putBoolean(k,v);is Int->edit.putInt(k,v)}};edit.commit()
        }
    }
}
