package com.bellfamily.bastischool.ui.spatialcopy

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
import com.bellfamily.bastischool.captureNativeDisplayReview
import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.session.*
import com.bellfamily.bastischool.learning.spatialcopy.*
import com.bellfamily.bastischool.ui.testing.LayoutTestActivity
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized

@RunWith(Parameterized::class)
@OptIn(ExperimentalComposeUiApi::class, ExperimentalTestApi::class)
class SpatialCopyLayoutTest(private val de: Boolean, private val window: String, private val scale: Float) {
    @get:Rule val compose = createAndroidComposeRule<LayoutTestActivity>()
    companion object {
        @JvmStatic @Parameterized.Parameters(name = "de={0}-{1}-font={2}") fun cases() = listOf(
            arrayOf(false, "phone", 1f), arrayOf(true, "phone", 2f),
            arrayOf(false, "short", 1f), arrayOf(true, "short", 2f),
            arrayOf(true, "tabletportrait", 2f), arrayOf(false, "tabletlandscape", 1f))
    }
    @Test fun stableBoardsKeyboardMovesCorrectionUndoAndCompanionStayReachable() {
        val landscape = window == "short" || window == "tabletlandscape"
        compose.activity.requestedOrientation = if (landscape) ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE else ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
        compose.waitUntil(10_000) { compose.activity.resources.configuration.orientation ==
            if (landscape) Configuration.ORIENTATION_LANDSCAPE else Configuration.ORIENTATION_PORTRAIT }
        val (w, h) = when (window) { "phone" -> 360 to 800; "short" -> 640 to 320; "tabletportrait" -> 800 to 1100; else -> 1100 to 800 }
        val language = if (de) ContentLanguage.GERMAN else ContentLanguage.ENGLISH
        var state by mutableStateOf(SpatialCopy.start(SessionId("copy-layout"), RoundLength.FIVE, 7, language))
        lateinit var input: InputModeManager
        compose.setContent {
            input = LocalInputModeManager.current
            CompositionLocalProvider(LocalDensity provides Density(1f, scale)) {
                MaterialTheme { Box(Modifier.size(w.dp, h.dp)) {
                    SpatialCopyContent(state, language, false, false, false,
                        { expected, action -> if (expected == state) state = SpatialCopy.reduce(state, action) }, {}, {}, {})
                } }
            }
        }
        fun click(tag: String) = compose.onNodeWithTag(tag).performScrollTo().assertIsDisplayed().performClick()
        fun keyboard(tag: String) {
            val node = compose.onNodeWithTag(tag).performScrollTo().assertIsDisplayed()
                .assertHeightIsAtLeast(48.dp).assertWidthIsAtLeast(48.dp)
            compose.runOnUiThread { input.requestInputMode(InputMode.Keyboard) }
            node.performSemanticsAction(SemanticsActions.RequestFocus) { it() }
            node.performKeyInput { pressKey(Key.Enter) }
        }
        fun readable(tag: String) {
            val layouts = mutableListOf<TextLayoutResult>()
            compose.onNodeWithTag(tag, true).performScrollTo().assertIsDisplayed()
                .performSemanticsAction(SemanticsActions.GetTextLayoutResult) { assertTrue(it(layouts)) }
            val result = layouts.single()
            if (result.hasVisualOverflow) captureNativeDisplayReview("spatial-copy-overflow-${if (de) "de" else "en"}-$window-${(scale * 10).toInt()}", compose)
            assertFalse("Overflow $tag/$de/$window/$scale: ${result.layoutInput.text.text}; size=${result.size}; paragraph=${result.multiParagraph.width}x${result.multiParagraph.height}; constraints=${result.layoutInput.constraints}; width=${result.didOverflowWidth}; height=${result.didOverflowHeight}", result.hasVisualOverflow)
        }
        fun select(id: ContentId) = keyboard("spatial-copy-select-${id.value.substringAfter('.')}")
        fun arrange(board: List<ContentId?>) {
            SpatialCopy.shapes.forEach { id -> if (id in state.current.board) { select(id); click("spatial-copy-remove") } }
            board.forEachIndexed { index, id -> if (id != null) { select(id); keyboard("spatial-copy-work-$index") } }
        }
        readable("spatial-copy-prompt")
        val source = (0..3).map { compose.onNodeWithTag("spatial-copy-source-$it").performScrollTo().fetchSemanticsNode().boundsInRoot }
        val work = (0..3).map { compose.onNodeWithTag("spatial-copy-work-$it").performScrollTo().fetchSemanticsNode().boundsInRoot }
        assertTrue(source.zip(work).all { (a, b) -> kotlin.math.abs(a.width - b.width) <= 1.1f && a.height == b.height })
        source.forEach { assertTrue(it.width >= 48f && it.height >= 48f) }
        (0..3).forEach { index ->
            val a = compose.onNodeWithTag("spatial-copy-source-$index").getUnclippedBoundsInRoot()
            val b = compose.onNodeWithTag("spatial-copy-work-$index").getUnclippedBoundsInRoot()
            assertEquals(a.top, b.top); assertEquals(a.bottom, b.bottom)
        }
        val task = state.task
        select(SpatialCopy.shapes.first()); keyboard("spatial-copy-work-0")
        assertEquals(0, state.current.attempts)
        click("spatial-copy-undo"); assertTrue(state.current.board.all { it == null })
        arrange(task.target.reversed()); click("spatial-copy-check"); assertTrue(state.needsCorrection)
        compose.onNodeWithTag("spatial-copy-check").assertIsNotEnabled()
        click("spatial-copy-help"); readable("spatial-copy-hint")
        click("spatial-copy-companion"); readable("spatial-copy-companion-text")
        assertFalse(state.current.support.parentHelp)
        arrange(task.target); click("spatial-copy-check"); assertTrue(state.solved)
        assertEquals(task, state.task)
        readable("spatial-copy-feedback")
        compose.onNodeWithTag("spatial-copy-work-0").performScrollTo()
        captureNativeDisplayReview("spatial-copy-layout-${if (de) "de" else "en"}-$window-${(scale * 10).toInt()}", compose)
        click("spatial-copy-next"); assertEquals(1, state.index)
    }
}
