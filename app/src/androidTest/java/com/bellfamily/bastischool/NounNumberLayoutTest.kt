package com.bellfamily.bastischool

import android.content.pm.ActivityInfo
import android.content.res.Configuration
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.unit.*
import androidx.test.platform.app.InstrumentationRegistry
import com.bellfamily.bastischool.learning.grammar.NounNumberContent
import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.session.*
import com.bellfamily.bastischool.ui.common.*
import com.bellfamily.bastischool.ui.grammar.NounNumberScreen
import com.bellfamily.bastischool.ui.testing.LayoutTestActivity
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized

@RunWith(Parameterized::class)
class NounNumberLayoutTest(private val de: Boolean, private val window: String) {
    @get:Rule val compose = createAndroidComposeRule<LayoutTestActivity>()
    companion object {
        @JvmStatic @Parameterized.Parameters(name="de={0}-{1}") fun cases() = listOf(false, true).flatMap { de ->
            listOf("phone", "short", "tabletPortrait", "tabletLandscape").map { arrayOf<Any>(de, it) }
        }
    }
    private fun readable(tag: String) {
        val layouts = mutableListOf<TextLayoutResult>()
        compose.onNodeWithTag(tag, useUnmergedTree=true).performScrollTo().assertIsDisplayed()
            .performSemanticsAction(SemanticsActions.GetTextLayoutResult) { assertTrue(it(layouts)) }
        assertFalse("Overflow $tag/$de/$window", layouts.single().hasVisualOverflow)
        repeat(layouts.single().lineCount) { assertFalse(layouts.single().isLineEllipsized(it)) }
    }
    @Test fun everydayModelsAndPracticeStayReadableAndDoNotAssessListening() {
        val short = window == "short" || window == "tabletLandscape"
        compose.activity.requestedOrientation = if(short) ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE else ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
        compose.waitUntil(10_000) { compose.activity.resources.configuration.orientation ==
            if(short) Configuration.ORIENTATION_LANDSCAPE else Configuration.ORIENTATION_PORTRAIT }
        val (w,h) = when(window) { "phone" -> 360 to 800; "short" -> 640 to 320; "tabletPortrait" -> 800 to 1100; else -> 1100 to 800 }
        val language = if(de) ContentLanguage.GERMAN else ContentLanguage.ENGLISH
        val assets = InstrumentationRegistry.getInstrumentation().targetContext.assets
        val images = NounNumberContent.words.associate { it.vocabulary to checkNotNull(BundledArtworkCache.load(assets, it.item.artwork!!, 384)) }
        var pictures by mutableStateOf<Map<ContentId,ImageBitmap>>(images)
        var practice by mutableStateOf(false); var word by mutableStateOf(ContentId("food.banana")); var count by mutableIntStateOf(2)
        val plan = (NounNumberContent.generate(SessionId("layout"), RoundLength.FIVE, 1) as GenerationResult.Generated).plan
        var state by mutableStateOf(SessionReducer.start(plan, language, NounNumberContent.repository).state)
        var listened = 0
        compose.setContent { CompositionLocalProvider(LocalDensity provides Density(1f, 2f), LocalLargerSupportText provides de) {
            MaterialTheme { Box(Modifier.size(w.dp, h.dp)) {
                NounNumberScreen(state, language, practice, word, count, false, false, false,
                    onWord={word=it}, onCount={count=it}, onPhrase={listened++}, onContrast={listened++}, onIntroduction={listened++},
                    onPractice={practice=true}, onLearn={practice=false}, onAction={state=SessionReducer.reduce(state,it).state},
                    onReplay={listened++}, onAgain={}, onRetry={}, onHome={}, images=pictures,
                    artworkFailed=pictures.isEmpty(), artworkBusy=false, onRetryArtwork={pictures=images}, onExample={listened++})
            } }
        } }
        readable("noun-number-intro")
        for(item in NounNumberContent.words) {
            compose.onNodeWithTag("noun-number-word-${item.vocabulary.value}").performScrollTo().assertHeightIsAtLeast(56.dp).performClick()
            compose.onNodeWithTag("noun-number-count-3").performScrollTo().performClick()
            readable("noun-number-phrase-1"); readable("noun-number-phrase-3")
            readable("noun-number-example-copy")
            compose.onNodeWithTag("noun-number-example").performScrollTo().assertHeightIsAtLeast(56.dp).performClick()
            compose.onNodeWithTag("noun-number-model-3").assertContentDescriptionEquals(item.group(3).text.display[language])
            if(item in NounNumberContent.newWords && window=="phone") {
                compose.onNodeWithTag("noun-number-model-3").performScrollTo().assertIsDisplayed()
                captureNativeDisplayReview("everyday-plural-${if(de)"de"else"en"}-${item.vocabulary.value.substringAfter('.')}",compose)
            }
        }
        compose.onNodeWithTag("noun-number-word-food.banana").performScrollTo().performClick()
        compose.onNodeWithTag("noun-number-count-2").performScrollTo().performClick()
        compose.onNodeWithTag("noun-number-model-2").performScrollTo().performClick()
        assertEquals(11, listened); assertEquals(0, state.current.attempts)
        captureNativeDisplayReview("noun-number-learn-${if(de)"de"else"en"}-${window.lowercase()}", compose) {
            compose.onNodeWithTag("noun-number-model-2").assertIsDisplayed()
        }
        compose.onNodeWithTag("noun-number-practise").performScrollTo().performClick()
        readable("noun-number-question")
        compose.runOnIdle { pictures=emptyMap() }
        compose.onNodeWithTag("noun-number-answer-${state.task.question.correct.value}").assertIsNotEnabled()
        compose.onNodeWithTag("noun-number-artwork-retry").performScrollTo().performClick()
        compose.onNodeWithTag("noun-number-help").performScrollTo().performClick()
        readable("noun-number-hint-copy"); assertEquals(0,state.current.attempts)
        captureNativeDisplayReview("noun-number-practice-${if(de)"de"else"en"}-${window.lowercase()}", compose)
        compose.onNodeWithTag("noun-number-answer-${state.task.question.correct.value}").performScrollTo().assertHeightIsAtLeast(56.dp).performClick()
        assertEquals(1,state.current.attempts); assertEquals(AnswerState.CORRECT,state.current.answer)
        compose.onNodeWithTag("noun-number-next").performScrollTo().assertIsDisplayed()
    }
}
