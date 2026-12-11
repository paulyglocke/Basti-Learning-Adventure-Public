package com.bellfamily.bastischool

import android.content.pm.ActivityInfo
import android.content.res.Configuration
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.unit.*
import com.bellfamily.bastischool.learning.counting.CountingTray
import com.bellfamily.bastischool.learning.bonds.*
import com.bellfamily.bastischool.learning.models.ContentLanguage
import com.bellfamily.bastischool.learning.session.*
import com.bellfamily.bastischool.ui.counting.CountingTrayScreen
import com.bellfamily.bastischool.ui.bonds.NumberBondsContent
import com.bellfamily.bastischool.ui.testing.LayoutTestActivity
import com.bellfamily.bastischool.ui.common.LocalLargerSupportText
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized

@RunWith(Parameterized::class)
class MathsGuidanceLayoutTest(private val activity: String, private val de: Boolean, private val short: Boolean) {
    @get:Rule val compose = createAndroidComposeRule<LayoutTestActivity>()
    companion object {
        @JvmStatic @Parameterized.Parameters(name="{0}-de={1}-short={2}")
        fun cases() = listOf("tray", "five", "ten").flatMap { activity ->
            listOf(false, true).flatMap { de -> listOf(false, true).map { arrayOf<Any>(activity, de, it) } }
        }
    }
    private fun readable(tag: String) {
        val node = compose.onNodeWithTag(tag, useUnmergedTree = true).performScrollTo().assertIsDisplayed()
        val layouts = mutableListOf<TextLayoutResult>()
        node.performSemanticsAction(SemanticsActions.GetTextLayoutResult) { assertTrue(it(layouts)) }
        assertFalse("Overflow in $activity/$de/$short: $tag", layouts.single().hasVisualOverflow)
        if(tag == "construction-example-copy") assertEquals(if(de) 20f else 16f,
            layouts.single().layoutInput.style.fontSize.value)
        repeat(layouts.single().lineCount) { assertFalse(layouts.single().isLineEllipsized(it)) }
    }
    @Test fun optionalExamplePreservesWorkAndAllControlsStayReachableAtLargeText() {
        compose.activity.requestedOrientation = if(short) ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE else ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
        compose.waitUntil(10_000) { compose.activity.resources.configuration.orientation ==
            if(short) Configuration.ORIENTATION_LANDSCAPE else Configuration.ORIENTATION_PORTRAIT }
        val language = if(de) ContentLanguage.GERMAN else ContentLanguage.ENGLISH
        var tray by mutableStateOf(CountingTray.reduce(CountingTray.start(SessionId("example-tray"), RoundLength.FIVE, 1, language), CountingTray.Action.Toggle(0)))
        val level = if(activity == "ten") BondLevel.TEN else BondLevel.FIVE
        val initial = NumberBonds.start(SessionId("example-eggs"), level, RoundLength.FIVE, 1, language)
        var eggs by mutableStateOf(NumberBonds.reduce(initial, NumberBonds.Action.Toggle(initial.shown)))
        val trayBefore = tray; val eggsBefore = eggs
        var replay = 0
        compose.setContent {
            CompositionLocalProvider(LocalDensity provides Density(1f, 2f), LocalLargerSupportText provides de) {
                MaterialTheme { Box(Modifier.size(if(short) 640.dp else 360.dp, if(short) 320.dp else 800.dp)) {
                    if(activity == "tray") CountingTrayScreen(tray,language,false,false,false,
                        {tray=CountingTray.reduce(tray,CountingTray.Action.Toggle(it))}, {}, {}, {replay++},
                        {tray=CountingTray.reduce(tray,CountingTray.Action.Help)}, {}, {}, {})
                    else NumberBondsContent(eggs,level,language,false,false,false,
                        {eggs=NumberBonds.reduce(eggs,NumberBonds.Action.Toggle(it))}, {}, {}, {replay++},
                        {eggs=NumberBonds.reduce(eggs,NumberBonds.Action.Help)}, {}, {}, {})
                } }
            }
        }
        val prefix = if(activity == "tray") "counting-tray" else "number-bonds"
        readable("$prefix-how-to")
        compose.onNodeWithTag("construction-example-copy",useUnmergedTree=true).assertDoesNotExist()
        val help = if(activity=="tray") "counting-tray-help-button" else "number-bonds-help"
        repeat(2) { compose.onNodeWithTag(help).performScrollTo().assertHeightIsAtLeast(56.dp).performClick() }
        readable("construction-example-copy")
        val start = if(activity == "tray") 0 else NumberBonds.exampleStart(level)
        val finish = if(activity == "tray") CountingTray.EXAMPLE_COUNT else level.total
        val noun = if(activity=="tray") if(de) "Dinosaurier" else "dinosaurs" else if(de) "Eier" else "eggs"
        compose.onNodeWithTag("construction-example-before").assertContentDescriptionEquals("${if(de) "Am Anfang" else "Start"}: $start $noun")
        compose.onNodeWithTag("construction-example-after").performScrollTo()
            .assertContentDescriptionEquals("${if(de) "Nach dem Dazulegen" else "After adding"}: $finish $noun")
        captureNativeDisplayReview("guidance-$activity-${if(de) "de" else "en"}-${if(short) "short" else "phone"}",compose) {
            compose.onNodeWithTag("construction-example-after").assertIsDisplayed()
        }
        compose.onNodeWithTag("$prefix-replay").performScrollTo().performClick()
        assertEquals(1,replay)
        compose.onNodeWithTag("$prefix-check").performScrollTo().assertIsDisplayed()
        if(activity == "tray") {
            assertEquals(trayBefore.placedMask,tray.placedMask); assertEquals(0,tray.current.attempts)
            assertTrue(tray.current.support.hint); assertEquals(trayBefore.targets,tray.targets)
        } else {
            assertEquals(eggsBefore.placedMask,eggs.placedMask); assertEquals(0,eggs.current.attempts)
            assertTrue(eggs.current.support.hint); assertEquals(eggsBefore.targets,eggs.targets)
            compose.onNodeWithTag("number-bonds-slot-0").assertIsNotEnabled()
        }
    }
}
