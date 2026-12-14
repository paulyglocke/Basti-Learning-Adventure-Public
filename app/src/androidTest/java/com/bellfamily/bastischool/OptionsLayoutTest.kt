package com.bellfamily.bastischool

import android.content.pm.ActivityInfo
import android.content.res.Configuration
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.key.Key
import androidx.test.platform.app.InstrumentationRegistry
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.*
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.unit.*
import com.bellfamily.bastischool.ui.options.NativeOptions
import com.bellfamily.bastischool.ui.testing.LayoutTestActivity
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized

@RunWith(Parameterized::class)
class OptionsLayoutTest(private val de: Boolean, private val window: String) {
    @get:Rule val compose = createAndroidComposeRule<LayoutTestActivity>()
    companion object {
        @JvmStatic @Parameterized.Parameters(name="de={0}-{1}")
        fun cases()=listOf(false,true).flatMap { de -> listOf("phone", "large", "short", "tablet").map { arrayOf<Any>(de,it) } }
    }
    private fun readable(tag: String) {
        val texts = compose.onAllNodes(hasAnyAncestor(hasTestTag(tag)) and
            SemanticsMatcher.keyIsDefined(SemanticsActions.GetTextLayoutResult), useUnmergedTree=true)
        texts.fetchSemanticsNodes().indices.forEach { index ->
            val node=texts[index].performScrollTo().assertIsDisplayed()
            val results=mutableListOf<TextLayoutResult>()
            node.performSemanticsAction(SemanticsActions.GetTextLayoutResult) { assertTrue(it(results)) }
            results.forEach { layout ->
                assertFalse("Overflow in $tag/$window/$de: ${layout.layoutInput.text.text}; size=${layout.size}; paragraph=${layout.multiParagraph.width} x ${layout.multiParagraph.height}; maxLines=${layout.multiParagraph.didExceedMaxLines}",layout.hasVisualOverflow)
                repeat(layout.lineCount) { assertFalse(layout.isLineEllipsized(it)) }
                val bounds=node.getUnclippedBoundsInRoot()
                assertTrue(with(compose.density){bounds.width.toPx()}+1 >= layout.size.width)
                assertTrue(with(compose.density){bounds.height.toPx()}+1 >= layout.size.height)
            }
        }
        assertTrue("Missing copy in $tag",texts.fetchSemanticsNodes().isNotEmpty())
    }
    @Test fun optionsKeepReadableCopySingleSelectionAndExactCallbacksAtLargeText() {
        val landscape=window in listOf("short","tablet")
        compose.activity.requestedOrientation=if(landscape) ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE else ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
        compose.waitUntil(10_000) { compose.activity.resources.configuration.orientation ==
            if(landscape) Configuration.ORIENTATION_LANDSCAPE else Configuration.ORIENTATION_PORTRAIT }
        var language by mutableStateOf(if(de) "de" else "en")
        var mode by mutableStateOf("off"); var round by mutableStateOf(5)
        var maximum by mutableStateOf(37); var larger by mutableStateOf(false)
        val calls=mutableListOf<String>();var reset=0
        val (w,h)=when(window) {"phone"->360 to 800;"large"->320 to 800;"short"->640 to 320;else->1100 to 800}
        compose.setContent { CompositionLocalProvider(LocalDensity provides Density(1f,if(window=="phone") 1f else 2f)) {
            Box(Modifier.size(w.dp,h.dp)) {
                NativeOptions(language,mode,round,maximum,PaddingValues(0.dp),"failed",larger,
                    {larger=it;calls+="support:$it"},{language=it;calls+="language:$it"},
                    {mode=it;calls+="audio:$it"},{round=it;calls+="round:$it"},
                    {maximum=it;calls+="number:$it"},{reset++})
            }
        } }
        listOf("language","audio","support","round","numbers","introductions").forEach { readable("options-section-$it") }
        assertEquals(37,maximum)
        listOf(10,20,50,100).forEach { compose.onNodeWithTag("options-number-$it").assertIsNotSelected() }
        @OptIn(ExperimentalTestApi::class)
        fun choose(tag:String, keyboard:Boolean=false) {
            val node=compose.onNodeWithTag(tag).performScrollTo().assertHeightIsAtLeast(56.dp).assertWidthIsAtLeast(56.dp)
                .assert(SemanticsMatcher.expectValue(SemanticsProperties.Role,Role.RadioButton))
            if(keyboard) {
                InstrumentationRegistry.getInstrumentation().sendKeyDownUpSync(android.view.KeyEvent.KEYCODE_TAB)
                node.performSemanticsAction(SemanticsActions.RequestFocus) { assertTrue(it()) }
                node.assertIsFocused().performKeyInput { pressKey(Key.Enter) }
            } else node.performTouchInput { click() }
            compose.onNodeWithTag(tag).assertIsSelected()
        }
        choose("options-language-${if(de) "en" else "de"}")
        choose("options-language-${if(de) "de" else "en"}")
        listOf("all","questions","off").forEach { choose("options-audio-$it",it=="questions") }
        choose("options-round-10");compose.onNodeWithTag("options-round-5").assertIsNotSelected()
        listOf(10,20,50,100).forEach { choose("options-number-$it") }
        compose.onNodeWithTag("larger-support-text").performScrollTo().assertIsOff().performClick().assertIsOn()
        compose.onNodeWithTag("options-reset-introductions").performScrollTo().assertHeightIsAtLeast(56.dp).performClick()
        assertEquals(1,reset)
        assertEquals(11,calls.size)
        assertEquals(listOf("audio:all","audio:questions","audio:off"),calls.filter { it.startsWith("audio:") })
        captureNativeDisplayReview("options-${if(de) "de" else "en"}-$window-reset",compose) {
            compose.onNodeWithTag("options-reset-introductions").assertIsDisplayed()
        }
        compose.onNodeWithTag("options-language-${if(de) "de" else "en"}").performScrollTo()
        captureNativeDisplayReview("options-${if(de) "de" else "en"}-$window-language",compose) {
            compose.onNodeWithTag("options-language-${if(de) "de" else "en"}").assertIsDisplayed()
        }
    }
}
