package com.bellfamily.bastischool

import android.app.Activity
import android.app.Application
import android.os.Bundle
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.lifecycle.ViewModelProvider
import androidx.test.core.app.ActivityScenario
import androidx.test.platform.app.InstrumentationRegistry
import androidx.lifecycle.Lifecycle
import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.schoolstart.*
import com.bellfamily.bastischool.learning.session.*
import com.bellfamily.bastischool.ui.schoolstart.SchoolStartViewModel
import com.bellfamily.bastischool.ui.vocabulary.*
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized
import java.util.concurrent.atomic.AtomicReference

@RunWith(Parameterized::class)
class SchoolStartRouteTest(private val de:Boolean) {
    @get:Rule val compose=createEmptyComposeRule()
    companion object {@JvmStatic @Parameterized.Parameters(name="de={0}")fun cases()=listOf(false,true)}
    @Test fun optionsLanguageBackgroundAndFrameworkRecreationKeepJourneyAndVocabularyBytes()=isolatedVocabularyStores {
        val i=InstrumentationRegistry.getInstrumentation();val context=i.targetContext
        val prefs=context.getSharedPreferences("basti_shell",0)
        val keys=setOf("lang","audioMode","round","sound");val original=prefs.all.filterKeys {it in keys}
        val saved=AtomicReference<Bundle>()
        val listener=object:Application.ActivityLifecycleCallbacks {
            override fun onActivitySaveInstanceState(a:Activity,b:Bundle) {if(a is MainActivity)saved.set(Bundle(b))}
            override fun onActivityCreated(a:Activity,b:Bundle?) {}
            override fun onActivityStarted(a:Activity) {}
            override fun onActivityResumed(a:Activity) {}
            override fun onActivityPaused(a:Activity) {}
            override fun onActivityStopped(a:Activity) {}
            override fun onActivityDestroyed(a:Activity) {}
        }
        val app=context.applicationContext as Application;i.runOnMainSync {app.registerActivityLifecycleCallbacks(listener)}
        fun files()=context.noBackupFilesDir.walkTopDown().filter {it.isFile&&
            (it.relativeTo(context.noBackupFilesDir).path.startsWith("vocabulary-")||it.relativeTo(context.noBackupFilesDir).path.startsWith("native-progress/"))}
            .associate {it.relativeTo(context.noBackupFilesDir).path to it.readBytes().toList()}
        try {
            prefs.edit().putString("lang",if(de)"de"else"en").putString("audioMode","off").putBoolean("sound",false).putInt("round",5).commit()
            ActivityScenario.launch(MainActivity::class.java).use {scenario ->
                fun vocabulary():VocabularyViewModel {lateinit var v:VocabularyViewModel;scenario.onActivity {v=ViewModelProvider(it)[VocabularyViewModel::class.java]};return v}
                fun school():SchoolStartViewModel {lateinit var v:SchoolStartViewModel;scenario.onActivity {v=ViewModelProvider(it)[SchoolStartViewModel::class.java]};return v}
                fun ready() {compose.waitUntil(20_000) {val v=vocabulary();!v.busy&&!v.artworkBusy&&!v.saveFailed}}
                fun click(tag:String) {
                    val node=compose.onNodeWithTag(tag)
                    if(compose.onAllNodes(hasTestTag(tag) and hasAnyAncestor(hasScrollAction())).fetchSemanticsNodes().isNotEmpty())node.performScrollTo()
                    node.assertIsDisplayed().performClick();ready()
                }
                fun back() {scenario.onActivity {it.onBackPressedDispatcher.onBackPressed()};ready()}
                fun recreate():Bundle {saved.set(null);scenario.recreate();ready();return checkNotNull(saved.get())}
                compose.openHomeActivity(if(de)"Wortschatz"else"Vocabulary Booster");ready()
                click("vocabulary-category-food");click("vocabulary-open-FIND");click("vocabulary-help")
                val checkpoint=SessionCheckpoint.encode(vocabulary().quiz!!);val selection=vocabulary().selection
                back();back()
                val bytes=files();assertTrue(bytes.isNotEmpty())
                compose.openHomeActivity(if(de)"Mein Schulstart"else"Getting Ready for School");ready()
                compose.waitUntil(20_000) {school().images.size==4&&!school().artworkBusy}
                captureNativeDisplayReview("school-start-production-${if(de)"de"else"en"}-hub",compose)
                click("school-start-bag");click("school-start-word-school.paper");click("school-start-next")
                compose.onNodeWithTag("school-start-model",true).assertDoesNotExist()
                val hidden=recreate();assertEquals("SCHOOL_START_JOURNEY",hidden.getString("screen"))
                assertEquals("school.paper",hidden.getString("schoolStartWord"));assertEquals("say",hidden.getString("schoolStartStage"));assertFalse(hidden.getBoolean("schoolStartRevealed"))
                compose.onNodeWithTag("school-start-picture").performScrollTo()
                captureNativeDisplayReview("school-start-production-${if(de)"de"else"en"}-hidden",compose)
                click("shell-options");scenario.recreate();compose.onNodeWithTag("options-screen").assertExists();back()
                assertFalse(recreate().getBoolean("schoolStartRevealed"))
                click("school-start-reveal");click("school-start-model-listen")
                val shown=recreate();assertTrue(shown.getBoolean("schoolStartRevealed"))
                click("shell-options");click(if(de)"options-language-en"else"options-language-de");scenario.recreate();back()
                compose.onNodeWithTag("school-start-model",true).performScrollTo().assertTextEquals(
                    SchoolStartContent.word(ContentId("school.paper")).model.display[if(de)ContentLanguage.ENGLISH else ContentLanguage.GERMAN])
                captureNativeDisplayReview("school-start-production-${if(de)"en"else"de"}-revealed",compose)
                scenario.moveToState(Lifecycle.State.CREATED);scenario.moveToState(Lifecycle.State.RESUMED);ready()
                assertTrue(recreate().getBoolean("schoolStartRevealed"))
                assertEquals(selection,vocabulary().selection)
                // A newly recreated hidden owner has not reopened or rewritten Vocabulary.
                vocabulary().quiz?.let {assertArrayEquals(checkpoint,SessionCheckpoint.encode(it))}
                assertEquals(bytes,files())
                click("school-start-next");assertFalse(recreate().getBoolean("schoolStartRevealed"))
                click("school-start-hub-back");compose.onNodeWithTag("school-start-hub").assertExists()
                back();compose.onNodeWithTag("home-scroll").assertExists()
                assertEquals(bytes,files())
            }
        } finally {
            i.runOnMainSync {app.unregisterActivityLifecycleCallbacks(listener)}
            val edit=prefs.edit();keys.forEach(edit::remove)
            original.forEach {(k,v)->when(v){is String->edit.putString(k,v);is Boolean->edit.putBoolean(k,v);is Int->edit.putInt(k,v)}};edit.commit()
        }
    }
}
