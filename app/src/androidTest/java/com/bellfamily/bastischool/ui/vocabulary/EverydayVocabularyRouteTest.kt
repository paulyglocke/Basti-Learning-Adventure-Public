package com.bellfamily.bastischool.ui.vocabulary

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.lifecycle.ViewModelProvider
import androidx.test.core.app.ActivityScenario
import androidx.test.platform.app.InstrumentationRegistry
import com.bellfamily.bastischool.*
import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.progress.*
import com.bellfamily.bastischool.learning.progress.android.AndroidProgressRepository
import com.bellfamily.bastischool.learning.session.*
import com.bellfamily.bastischool.learning.vocabulary.*
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized
import java.io.File

@RunWith(Parameterized::class)
class EverydayVocabularyRouteTest(private val de:Boolean) {
    @get:Rule val compose=createEmptyComposeRule()
    companion object {@JvmStatic @Parameterized.Parameters(name="de={0}") fun cases()=listOf(false,true)}

    @Test fun everydayExploreBothQuizzesAndExistingFoodRoundSurviveLanguageAndRecreation() {
        val context=InstrumentationRegistry.getInstrumentation().targetContext
        val prefs=context.getSharedPreferences("basti_shell",0)
        val keys=setOf("lang","audioMode","round","sound")
        val original=prefs.all.filterKeys {it in keys}
        val stores=listOf("vocabulary-selection","native-progress")+VocabularyContent.categories.flatMap { category ->
            listOf("find","name").map {"vocabulary-${category.value.substringAfter('.')}-$it"}
        }+listOf("vocabulary-find","vocabulary-name")
        val backup=File(context.cacheDir,"everyday-vocabulary-test-${System.nanoTime()}").apply {check(mkdirs())}
        try {
            stores.forEach {name -> val old=File(context.noBackupFilesDir,name);if(old.exists())check(old.renameTo(File(backup,name)))}
            prefs.edit().putString("lang",if(de)"de"else"en").putString("audioMode","off").putBoolean("sound",false).putInt("round",5).commit()
            ActivityScenario.launch(MainActivity::class.java).use {scenario ->
                fun vm():VocabularyViewModel {lateinit var v:VocabularyViewModel;scenario.onActivity {v=ViewModelProvider(it)[VocabularyViewModel::class.java]};return v}
                fun ready()=compose.waitUntil(20_000) {val v=vm();v.selection!=null&&!v.busy&&!v.saveFailed&&VocabularyArtwork.paths.keys.all {it in v.images}}
                fun click(tag:String) {
                    val node=compose.onNodeWithTag(tag)
                    if(compose.onAllNodes(hasTestTag(tag) and hasAnyAncestor(hasScrollAction())).fetchSemanticsNodes().isNotEmpty())node.performScrollTo()
                    node.assertIsDisplayed().performClick();ready()
                }
                fun state()=checkNotNull(vm().quiz)
                fun back() {scenario.onActivity {it.onBackPressedDispatcher.onBackPressed()};ready()}
                compose.openHomeActivity(if(de)"Wortschatz"else"Vocabulary Booster");ready()
                click("vocabulary-category-food");click("vocabulary-open-FIND")
                val oldFood=SessionCheckpoint.encode(state())
                val foodBytes=File(context.noBackupFilesDir,"vocabulary-food-find/events.bin").readBytes()
                click("vocabulary-choose-activity");click("vocabulary-category-everyday");click("vocabulary-open-EXPLORE")
                val language=if(de)ContentLanguage.GERMAN else ContentLanguage.ENGLISH
                for(item in VocabularyContent.everydayPack.items) {
                    click("word-${item.id.value}")
                    compose.onNodeWithTag("vocabulary-word").assertTextEquals(item.text.display[language])
                    compose.onNodeWithText(item.example.display[language]).performScrollTo().assertIsDisplayed()
                    click("vocabulary-example")
                    compose.onNodeWithTag("vocabulary-art-${item.id.value}",useUnmergedTree=true).performScrollTo().assertIsDisplayed()
                    captureNativeDisplayReview("everyday-production-${if(de)"de"else"en"}-${item.id.value.substringAfter('.')}",compose)
                }
                scenario.recreate();ready()
                assertEquals(VocabularyContent.everyday,vm().selection!!.category)
                assertEquals(ContentId("home.brush"),vm().selection!!.selected) // sorted canonical IDs: brush is last
                assertTrue((AndroidProgressRepository.create(context).read() as ProgressReadResult.Events).records.isEmpty())
                assertArrayEquals(foodBytes,File(context.noBackupFilesDir,"vocabulary-food-find/events.bin").readBytes())
                click("vocabulary-choose-activity")
                for(phase in listOf(VocabularyPhase.FIND,VocabularyPhase.NAME)) {
                    if(phase==VocabularyPhase.NAME) {
                        click("shell-options");click("options-round-10");back()
                    }
                    click("vocabulary-open-${phase.name}")
                    assertEquals(if(phase==VocabularyPhase.FIND)5 else 10,state().plan.tasks.size)
                    click("vocabulary-help")
                    var s=state();click("answer-${s.task.question.choices.first {it!=s.task.question.correct}.value}")
                    val wrong=SessionCheckpoint.encode(state());scenario.recreate();ready()
                    assertArrayEquals(wrong,SessionCheckpoint.encode(state()))
                    click("vocabulary-retry")
                    while(state().phase!=SessionPhase.COMPLETED) {
                        s=state();click("answer-${s.task.question.correct.value}");click("vocabulary-next")
                    }
                    val completed=SessionCheckpoint.encode(state());scenario.recreate();ready()
                    assertArrayEquals(completed,SessionCheckpoint.encode(state()))
                    assertEquals(CompletionState.ACKNOWLEDGED,state().completion)
                    back()
                }
                click("vocabulary-category-food");click("vocabulary-open-FIND")
                assertArrayEquals(oldFood,SessionCheckpoint.encode(state()))
                val events=(AndroidProgressRepository.create(context).read() as ProgressReadResult.Events).records.map {it.event}
                assertEquals(17,events.filterIsInstance<AttemptEvent>().size)
                assertEquals(2,events.filterIsInstance<CompletionEvent>().size)
                assertTrue(events.all {it.origin.activity in listOf(VocabularyPhase.FIND,VocabularyPhase.NAME).map {p->VocabularyContent.activity(p,VocabularyContent.everyday)}})
            }
        } finally {
            stores.forEach {name -> val current=File(context.noBackupFilesDir,name);check(!current.exists()||current.deleteRecursively());val old=File(backup,name);if(old.exists())check(old.renameTo(current))}
            check(backup.deleteRecursively())
            val edit=prefs.edit();keys.forEach(edit::remove)
            original.forEach {(k,v)->when(v){is String->edit.putString(k,v);is Boolean->edit.putBoolean(k,v);is Int->edit.putInt(k,v)}};edit.commit()
        }
    }
}
