package com.bellfamily.bastischool

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.lifecycle.ViewModelProvider
import androidx.test.core.app.ActivityScenario
import androidx.test.platform.app.InstrumentationRegistry
import com.bellfamily.bastischool.learning.counting.CountingTray
import com.bellfamily.bastischool.learning.models.ContentLanguage
import com.bellfamily.bastischool.learning.session.RoundLength
import com.bellfamily.bastischool.ui.counting.CountingTrayViewModel
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import java.io.File

class OptionsRecoveryTest {
    @get:Rule val compose=createEmptyComposeRule()
    private fun click(tag:String) {
        val node=compose.onNodeWithTag(tag)
        if(compose.onAllNodes(hasTestTag(tag) and hasAnyAncestor(hasScrollAction())).fetchSemanticsNodes().isNotEmpty())node.performScrollTo()
        node.assertIsDisplayed().performClick()
    }
    @Test fun optionsPersistAcrossRecreationAndRelaunchAndReturnToPartialRound() {
        val context=InstrumentationRegistry.getInstrumentation().targetContext
        val prefs=context.getSharedPreferences("basti_shell",0)
        val keys=listOf("lang","audioMode","sound","round","numberMax","largerSupportText","tutorialResetEpoch")
        val original=prefs.all.filterKeys { it in keys }
        val journal=File(context.noBackupFilesDir,"counting-tray-session")
        val backup=File(context.cacheDir,"options-recovery-${System.nanoTime()}").apply { check(mkdirs()) }
        if(journal.exists())check(journal.renameTo(File(backup,"original")))
        try {
            prefs.edit().putString("lang","en").putString("audioMode","off").putBoolean("sound",false)
                .putInt("round",5).putInt("numberMax",10).putBoolean("largerSupportText",false).commit()
            val epoch=prefs.getLong("tutorialResetEpoch",0)
            ActivityScenario.launch(MainActivity::class.java).use { scenario ->
                fun vm():CountingTrayViewModel { lateinit var vm:CountingTrayViewModel;scenario.onActivity {vm=ViewModelProvider(it)[CountingTrayViewModel::class.java]};return vm }
                fun ready() { compose.waitUntil(10_000) {val vm=vm();vm.state!=null&&!vm.busy&&!vm.saveFailed} }
                click("home-category-MATHS");click("home-activity-countingTray");ready()
                click("counting-tray-slot-1");ready()
                val before:CountingTray.State=vm().state!!
                click("shell-options")
                click("options-audio-questions");click("options-round-10");click("options-number-50")
                click("larger-support-text");click("options-reset-introductions")
                assertEquals(epoch+1,prefs.getLong("tutorialResetEpoch",0))
                compose.onNodeWithTag("options-reset-introductions").assertIsDisplayed()
                scenario.recreate()
                compose.onNodeWithTag("options-screen").assertExists()
                // Focus restoration may scroll a control slightly; preserve the visible context.
                compose.onNodeWithTag("options-reset-introductions").assertIsDisplayed()
                val restoredScroll=compose.onNodeWithTag("options-screen").fetchSemanticsNode().config[androidx.compose.ui.semantics.SemanticsProperties.VerticalScrollAxisRange].value()
                assertTrue("Options must not jump back to the top",restoredScroll>0f)
                compose.onNodeWithTag("options-number-50").assertIsSelected()
                compose.onNodeWithTag("options-round-10").assertIsSelected()
                compose.onNodeWithTag("larger-support-text").assertIsOn()
                click("options-language-de")
                captureNativeDisplayReview("options-production-de-language",compose) {
                    compose.onNodeWithTag("options-language-de").assertIsSelected()
                }
                click("options-number-50")
                captureNativeDisplayReview("options-production-de-number",compose) {
                    compose.onNodeWithTag("options-number-50").assertIsSelected()
                }
                scenario.onActivity { it.onBackPressedDispatcher.onBackPressed() };ready()
                assertEquals(before.copy(language=ContentLanguage.GERMAN),vm().state)
                assertEquals(RoundLength.FIVE,vm().state!!.round)
                assertEquals(1,vm().state!!.placedMask)
                assertEquals(0,vm().state!!.current.attempts)
                click("shell-options");click("options-audio-off")
                assertEquals("off",prefs.getString("audioMode",null));assertFalse(prefs.getBoolean("sound",true))
            }
            ActivityScenario.launch(MainActivity::class.java).use {
                click("home-settings")
                compose.onNodeWithTag("options-language-de").assertIsSelected()
                compose.onNodeWithTag("options-round-10").assertIsSelected()
                compose.onNodeWithTag("options-number-50").assertIsSelected()
                compose.onNodeWithTag("options-audio-off").assertIsSelected()
            }
        } finally {
            if(journal.exists())check(journal.renameTo(File(backup,"generated")))
            File(backup,"original").takeIf {it.exists()}?.let {check(it.renameTo(journal))}
            val editor=prefs.edit();keys.forEach(editor::remove)
            original.forEach { (key,value) -> when(value) {
                is String->editor.putString(key,value);is Int->editor.putInt(key,value)
                is Boolean->editor.putBoolean(key,value);is Long->editor.putLong(key,value)
            } };editor.commit()
        }
    }
}
