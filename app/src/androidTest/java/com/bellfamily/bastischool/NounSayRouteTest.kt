package com.bellfamily.bastischool

import android.app.Activity
import android.app.Application
import android.os.Bundle
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.test.core.app.ActivityScenario
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized
import java.io.File
import java.util.concurrent.atomic.AtomicReference
import com.bellfamily.bastischool.learning.grammar.*
import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.progress.*
import com.bellfamily.bastischool.learning.progress.android.AndroidProgressRepository
import com.bellfamily.bastischool.learning.session.*
import com.bellfamily.bastischool.ui.grammar.NounNumberViewModel
import androidx.lifecycle.ViewModelProvider

@RunWith(Parameterized::class)
class NounSayRouteTest(private val de:Boolean) {
    @get:Rule val compose=createEmptyComposeRule()
    companion object {@JvmStatic @Parameterized.Parameters(name="de={0}")fun cases()=listOf(false,true)}
    @Test fun phaseAndRevealedWordsSurviveOptionsLanguageAndFrameworkRecreationWithoutAttempts()=isolatedNounNumberStores {
        val context=InstrumentationRegistry.getInstrumentation().targetContext
        val prefs=context.getSharedPreferences("basti_shell",0)
        val original=prefs.all.filterKeys {it in setOf("lang","audioMode","round","sound")}
        val instrumentation=InstrumentationRegistry.getInstrumentation()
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
        val app=context.applicationContext as Application
        instrumentation.runOnMainSync {app.registerActivityLifecycleCallbacks(listener)}
        try {
            prefs.edit().putString("lang",if(de)"de"else"en").putString("audioMode","off").putBoolean("sound",false).putInt("round",5).commit()
            ActivityScenario.launch(MainActivity::class.java).use {scenario ->
                fun vm():NounNumberViewModel {lateinit var v:NounNumberViewModel;scenario.onActivity {v=ViewModelProvider(it)[NounNumberViewModel::class.java]};return v}
                fun ready() {compose.waitUntil(20_000) {val v=vm();!v.busy&&!v.saveFailed&&v.images.size==NounNumberContent.words.size}}
                fun click(tag:String) {
                    val node=compose.onNodeWithTag(tag)
                    if(compose.onAllNodes(hasTestTag(tag) and hasAnyAncestor(hasScrollAction())).fetchSemanticsNodes().isNotEmpty())node.performScrollTo()
                    node.assertIsDisplayed().performClick();ready()
                }
                fun back() {scenario.onActivity {it.onBackPressedDispatcher.onBackPressed()};ready()}
                fun recreate():Bundle {saved.set(null);scenario.recreate();ready();return checkNotNull(saved.get())}
                compose.openHomeActivity(if(de)"Einzahl und Mehrzahl"else"One and Many");ready()
                click("noun-number-word-body.tooth");click("noun-number-count-3");click("noun-number-say")
                compose.onNodeWithTag("noun-say-model",useUnmergedTree=true).assertDoesNotExist()
                assertNull(vm().state)
                val single=recreate();assertEquals("NOUN_NUMBER_SAY",single.getString("screen"));assertEquals("one",single.getString("nounSayPhase"))
                assertFalse(single.getBoolean("nounSayRevealed"));assertEquals("body.tooth",single.getString("nounNumberWord"));assertEquals(3,single.getInt("nounNumberCount"))
                click("noun-say-next")
                compose.onNodeWithTag("noun-say-model",useUnmergedTree=true).assertDoesNotExist()
                captureNativeDisplayReview("noun-say-production-${if(de)"de"else"en"}-hidden",compose)
                click("shell-options");scenario.recreate();compose.onNodeWithTag("options-screen").assertExists();back()
                val hidden=recreate();assertEquals("many",hidden.getString("nounSayPhase"));assertFalse(hidden.getBoolean("nounSayRevealed"))
                click("noun-say-reveal")
                val model=if(de)"drei Zähne"else"three teeth"
                compose.onNodeWithTag("noun-say-model",useUnmergedTree=true).performScrollTo().assertTextEquals(model)
                click("noun-say-model-listen")
                val shown=recreate();assertTrue(shown.getBoolean("nounSayRevealed"));assertEquals("many",shown.getString("nounSayPhase"))
                click("shell-options");click(if(de)"options-language-en"else"options-language-de");scenario.recreate();back()
                compose.onNodeWithTag("noun-say-model",useUnmergedTree=true).performScrollTo().assertTextEquals(if(de)"three teeth"else"drei Zähne")
                captureNativeDisplayReview("noun-say-production-${if(de)"en"else"de"}-revealed",compose)
                click("noun-say-hide");compose.onNodeWithTag("noun-say-model",useUnmergedTree=true).assertDoesNotExist()
                click("noun-say-next");assertEquals("one",recreate().getString("nounSayPhase"))
                assertNull(vm().state)
                assertFalse(File(context.noBackupFilesDir,"noun-number-session/events.bin").exists())
                assertTrue((AndroidProgressRepository.create(context).read() as ProgressReadResult.Events).records.isEmpty())
                back();click("noun-number-practise")
                compose.waitUntil(20_000) {vm().state!=null&&!vm().busy}
                back() // Existing return-to-Learn support is committed before the comparison.
                val quiz=SessionCheckpoint.encode(vm().state!!)
                click("noun-number-say");click("noun-say-reveal");click("noun-say-model-listen");click("noun-say-next")
                assertArrayEquals(quiz,SessionCheckpoint.encode(vm().state!!))
                assertTrue((AndroidProgressRepository.create(context).read() as ProgressReadResult.Events).records.isEmpty())
            }
        } finally {
            instrumentation.runOnMainSync {app.unregisterActivityLifecycleCallbacks(listener)}
            val edit=prefs.edit();listOf("lang","audioMode","round","sound").forEach(edit::remove)
            original.forEach {(k,v)->when(v){is String->edit.putString(k,v);is Boolean->edit.putBoolean(k,v);is Int->edit.putInt(k,v)}};edit.commit()
        }
    }
}
