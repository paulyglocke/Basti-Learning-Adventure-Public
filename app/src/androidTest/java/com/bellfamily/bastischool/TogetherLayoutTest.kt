package com.bellfamily.bastischool

import android.content.pm.ActivityInfo
import android.content.res.Configuration
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.input.InputMode
import androidx.compose.ui.input.InputModeManager
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalInputModeManager
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.unit.*
import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.schoolstart.*
import com.bellfamily.bastischool.ui.common.LocalLargerSupportText
import com.bellfamily.bastischool.ui.schoolstart.TogetherScreen
import com.bellfamily.bastischool.ui.testing.LayoutTestActivity
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized

@RunWith(Parameterized::class)
@OptIn(ExperimentalComposeUiApi::class, ExperimentalTestApi::class)
class TogetherLayoutTest(private val de: Boolean, private val window: String, private val scale: Float) {
    @get:Rule val compose = createAndroidComposeRule<LayoutTestActivity>()
    companion object {
        @JvmStatic @Parameterized.Parameters(name = "de={0}-{1}-font={2}") fun cases() = listOf(
            arrayOf(false, "phone", 1f), arrayOf(true, "phone", 2f), arrayOf(false, "short", 1f),
            arrayOf(true, "short", 2f), arrayOf(true, "tabletportrait", 2f), arrayOf(false, "tabletlandscape", 1f))
    }
    @Test fun allFiveIdeasPhrasesHiddenModelsAndChosenBreakWorkByKeyboardAtLargeText() {
        val landscape = window == "short" || window == "tabletlandscape"
        compose.activity.requestedOrientation = if (landscape) ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE else ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
        compose.waitUntil(10_000) { compose.activity.resources.configuration.orientation ==
            if (landscape) Configuration.ORIENTATION_LANDSCAPE else Configuration.ORIENTATION_PORTRAIT }
        val (w, h) = when (window) { "phone" -> 360 to 800; "short" -> 640 to 320; "tabletportrait" -> 800 to 1100; else -> 1100 to 800 }
        val lang = if (de) ContentLanguage.GERMAN else ContentLanguage.ENGLISH
        var state by mutableStateOf(TogetherState()); var sound by mutableStateOf(false); var failed by mutableStateOf(false)
        var listens = 0; var finish = 0; lateinit var input: InputModeManager
        compose.setContent {
            input = LocalInputModeManager.current
            CompositionLocalProvider(LocalDensity provides Density(1f, scale), LocalLargerSupportText provides de) {
                MaterialTheme { Box(Modifier.size(w.dp, h.dp)) {
                    TogetherScreen(state, lang, sound, failed, { state = TogetherFlow.reduce(state, it) }, { listens++ }, { finish++ })
                } }
            }
        }
        fun click(tag: String) = compose.onNodeWithTag(tag).performScrollTo().assertIsDisplayed().assertHeightIsAtLeast(56.dp).performClick()
        fun keyboard(tag: String) {
            val node = compose.onNodeWithTag(tag).performScrollTo().assertIsDisplayed().assertHeightIsAtLeast(56.dp)
            compose.runOnUiThread { input.requestInputMode(InputMode.Keyboard) }
            node.performSemanticsAction(SemanticsActions.RequestFocus) { it() }; node.performKeyInput { pressKey(Key.Enter) }
        }
        fun readable(tag: String) {
            val layouts = mutableListOf<TextLayoutResult>()
            compose.onNodeWithTag(tag, true).performScrollTo().assertIsDisplayed()
                .performSemanticsAction(SemanticsActions.GetTextLayoutResult) { assertTrue(it(layouts)) }
            val result = layouts.single()
            assertFalse("Overflow $tag/$de/$window/$scale: ${result.layoutInput.text}; ${result.size}; ${result.multiParagraph.width}x${result.multiParagraph.height}", result.hasVisualOverflow)
        }
        compose.onNodeWithTag("together-listen").performScrollTo().assertIsNotEnabled()
        assertEquals(0, listens)
        compose.runOnIdle { sound = true }
        for (card in TogetherContent.cards) {
            click("together-card-${card.key}"); readable("together-prompt"); readable("together-card-title")
            compose.waitUntil(10_000) { compose.onAllNodesWithTag("bundled-art-${card.artwork}", useUnmergedTree = true).fetchSemanticsNodes().size == 1 }
            compose.onNodeWithTag("bundled-art-${card.artwork}", useUnmergedTree = true).performScrollTo().assertIsDisplayed()
            if (card.key == "move") captureNativeDisplayReview("together-layout-${if (de) "de" else "en"}-$window-${(scale * 10).toInt()}-idea", compose)
            compose.onNodeWithTag("together-model").assertDoesNotExist()
            compose.onNodeWithTag("together-model-listen").assertDoesNotExist()
            compose.onNodeWithText(card.model.display[lang], true).assertDoesNotExist()
            keyboard("together-listen"); val count = listens
            keyboard("together-model-toggle"); assertEquals(count, listens); readable("together-model")
            click("together-model-listen")
            for (phrase in TogetherContent.phrases) {
                click("together-phrase-${phrase.id.value}"); assertEquals(phrase.id, state.phrase)
            }
            readable("together-phrase"); click("together-phrase-listen")
            val before = state; keyboard("together-pause")
            assertTrue(state.paused); readable("together-pause-prompt")
            compose.onNodeWithTag("together-model").assertDoesNotExist(); compose.onNodeWithTag("together-phrase").assertDoesNotExist()
            keyboard("together-resume"); assertEquals(before, state)
            keyboard("together-model-toggle"); compose.onNodeWithTag("together-model").assertDoesNotExist()
        }
        compose.runOnIdle { failed = true }; readable("together-audio-unavailable")
        click("together-pause"); readable("together-pause-prompt")
        captureNativeDisplayReview("together-layout-${if (de) "de" else "en"}-$window-${(scale * 10).toInt()}", compose)
        keyboard("together-resume"); keyboard("together-next"); assertEquals("move", state.card)
        keyboard("together-hub"); assertEquals(1, finish)
    }
}
