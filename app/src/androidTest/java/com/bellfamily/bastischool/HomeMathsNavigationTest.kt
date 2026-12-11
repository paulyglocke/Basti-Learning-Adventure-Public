package com.bellfamily.bastischool

import androidx.compose.ui.input.key.Key
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.lifecycle.ViewModelProvider
import androidx.test.core.app.ActivityScenario
import androidx.test.platform.app.InstrumentationRegistry
import com.bellfamily.bastischool.learning.counting.CountingTray
import com.bellfamily.bastischool.learning.models.ContentLanguage
import com.bellfamily.bastischool.ui.counting.CountingTrayViewModel
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized
import java.io.File

@RunWith(Parameterized::class)
class HomeMathsNavigationTest(private val language:String) {
    @get:Rule val compose=createEmptyComposeRule()
    companion object {@JvmStatic @Parameterized.Parameters(name="{0}") fun cases()=listOf("en","de")}
    private fun click(tag:String) {
        val node=compose.onNodeWithTag(tag)
        if(compose.onAllNodes(hasTestTag(tag) and hasAnyAncestor(hasScrollAction())).fetchSemanticsNodes().isNotEmpty())node.performScrollTo()
        node.assertIsDisplayed().performClick()
    }
    private fun storedBytes(path:File):Map<String,List<Byte>> = path.walkTopDown()
        .filter{it.isFile}.associate{it.relativeTo(path).path to it.readBytes().toList()}
    @OptIn(ExperimentalTestApi::class)
    @Test fun groupedEntryKeepsPartialRoundLanguageOptionsAndBrowsePosition() {
        val context=InstrumentationRegistry.getInstrumentation().targetContext
        val prefs=context.getSharedPreferences("basti_shell",0)
        val oldLang=prefs.getString("lang",null);val oldAudio=prefs.getString("audioMode",null)
        val paths=listOf("counting-tray-session","native-progress").map{File(context.noBackupFilesDir,it)}
        val backup=File(context.cacheDir,"maths-navigation-backup-${System.nanoTime()}").apply{check(mkdirs())}
        try {
            paths.forEach{if(it.exists())check(it.renameTo(File(backup,it.name)))}
            prefs.edit().putString("lang",language).putString("audioMode","off").commit()
            ActivityScenario.launch(MainActivity::class.java).use { scenario ->
                fun model():CountingTrayViewModel {lateinit var vm:CountingTrayViewModel;scenario.onActivity{vm=ViewModelProvider(it)[CountingTrayViewModel::class.java]};return vm}
                fun ready(){compose.waitUntil(10_000){val vm=model();vm.state!=null&&!vm.busy&&!vm.saveFailed}}
                fun back(){scenario.onActivity{it.onBackPressedDispatcher.onBackPressed()};compose.waitForIdle()}
                click("home-category-MATHS")
                captureNativeDisplayReview("maths-route-$language-entry",compose) {
                    compose.onNodeWithTag("home-maths-title-COUNT").assertExists()
                }
                val entry=compose.onNodeWithTag("home-activity-countingTray").performScrollTo()
                InstrumentationRegistry.getInstrumentation().sendKeyDownUpSync(android.view.KeyEvent.KEYCODE_TAB)
                entry.performSemanticsAction(SemanticsActions.RequestFocus){assertTrue(it())}
                entry.assertIsFocused().performKeyInput{pressKey(Key.Enter)}
                ready();click("counting-tray-slot-1");ready()
                val beforeHelp=model().state!!
                click("counting-tray-help-button");ready()
                val edited=model().state!!;assertEquals(1,edited.placedMask)
                assertEquals(beforeHelp.targets,edited.targets);assertEquals(0,edited.current.attempts)
                assertTrue(edited.current.support.hint)
                scenario.recreate();ready();assertEquals(edited,model().state)
                click("shell-options")
                val other=if(language=="en")"de"else"en"
                compose.onNodeWithText(if(other=="de")"🇩🇪 Deutsch"else"🇬🇧 English").performClick()
                scenario.recreate();back();ready()
                val translated=edited.copy(language=if(other=="de")ContentLanguage.GERMAN else ContentLanguage.ENGLISH)
                assertEquals(translated,model().state)
                val journal=storedBytes(paths.first());assertTrue(journal.isNotEmpty())
                val progressExisted=paths.last().exists();val progress=storedBytes(paths.last())
                click("counting-tray-home");click("home-category-MATHS")
                compose.onNodeWithTag("home-maths-title-BUILD").performScrollTo()
                captureNativeDisplayReview("maths-route-from-$language-to-$other-build",compose) {
                    compose.onNodeWithTag("home-maths-title-BUILD").assertIsDisplayed()
                }
                compose.onNodeWithTag("home-activity-buildFive").performScrollTo().assertIsDisplayed()
                click("home-settings");scenario.recreate();back()
                compose.onNodeWithTag("home-activity-buildFive").assertIsDisplayed()
                assertEquals(journal,storedBytes(paths.first()))
                assertEquals(progressExisted,paths.last().exists())
                assertEquals(progress,storedBytes(paths.last()))
                click("home-activity-countingTray");ready();assertEquals(translated,model().state)
                back();compose.onNodeWithTag("home-category-MATHS").assertExists()
            }
        } finally {
            paths.forEach{check(!it.exists()||it.deleteRecursively());val old=File(backup,it.name);if(old.exists())check(old.renameTo(it))}
            check(backup.deleteRecursively())
            prefs.edit().putString("lang",oldLang).putString("audioMode",oldAudio).commit()
        }
    }
}
