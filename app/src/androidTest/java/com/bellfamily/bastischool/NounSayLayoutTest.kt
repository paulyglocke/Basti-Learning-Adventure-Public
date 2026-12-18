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
import com.bellfamily.bastischool.learning.grammar.*
import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.ui.common.*
import com.bellfamily.bastischool.ui.grammar.NounSayScreen
import com.bellfamily.bastischool.ui.testing.LayoutTestActivity
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized

@RunWith(Parameterized::class)
class NounSayLayoutTest(private val de:Boolean,private val window:String) {
    @get:Rule val compose=createAndroidComposeRule<LayoutTestActivity>()
    companion object { @JvmStatic @Parameterized.Parameters(name="de={0}-{1}") fun cases()=listOf(false,true).flatMap { de ->
        listOf("phone","short","tabletportrait","tabletlandscape").map {arrayOf<Any>(de,it)} } }
    private fun readable(tag:String) {
        val layouts=mutableListOf<TextLayoutResult>()
        compose.onNodeWithTag(tag,useUnmergedTree=true).performScrollTo().assertIsDisplayed()
            .performSemanticsAction(SemanticsActions.GetTextLayoutResult) {assertTrue(it(layouts))}
        assertFalse("Overflow $tag/$de/$window",layouts.single().hasVisualOverflow)
        repeat(layouts.single().lineCount) {assertFalse(layouts.single().isLineEllipsized(it))}
    }
    @Test fun pictureComesBeforeTheOptionalWordsAndEverythingRemainsReachable() {
        val landscape=window=="short"||window=="tabletlandscape"
        compose.activity.requestedOrientation=if(landscape)ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE else ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
        compose.waitUntil(10_000) {compose.activity.resources.configuration.orientation==
            if(landscape)Configuration.ORIENTATION_LANDSCAPE else Configuration.ORIENTATION_PORTRAIT}
        val (w,h)=when(window) {"phone"->360 to 800;"short"->640 to 320;"tabletportrait"->800 to 1100;else->1100 to 800}
        val language=if(de)ContentLanguage.GERMAN else ContentLanguage.ENGLISH
        val assets=InstrumentationRegistry.getInstrumentation().targetContext.assets
        val loaded=NounNumberContent.words.associate {it.vocabulary to checkNotNull(BundledArtworkCache.load(assets,it.item.artwork!!,384))}
        var images by mutableStateOf<Map<ContentId,ImageBitmap>>(loaded)
        var state by mutableStateOf(NounSayState());var listened=0;var questions=0
        compose.setContent {CompositionLocalProvider(LocalDensity provides Density(1f,2f),LocalLargerSupportText provides de) {
            MaterialTheme {Box(Modifier.size(w.dp,h.dp)) {
                NounSayScreen(state,language,images,false,false,false,images.isEmpty(),false,
                    onAction={state=NounSay.reduce(state,it)},onQuestion={questions++},onModel={listened++},
                    onRetry={},onRetryArtwork={images=loaded},onLearn={},onHome={})
            }}
        }}
        readable("noun-say-question")
        for(word in NounNumberContent.words) for(count in 2..3) {
            compose.onNodeWithTag("noun-say-word-${word.vocabulary.value}").performScrollTo().assertHeightIsAtLeast(56.dp).performClick()
            compose.onNodeWithTag("noun-say-count-$count").performScrollTo().performClick()
            for(phase in NounSayPhase.entries) {
                assertEquals(phase,state.phase)
                compose.onNodeWithTag("noun-say-model",useUnmergedTree=true).assertDoesNotExist()
                compose.onNodeWithTag("noun-say-model-listen").assertDoesNotExist()
                compose.onNodeWithText(state.group.text.display[language],substring=false).assertDoesNotExist()
                compose.onNodeWithTag("noun-say-picture").performScrollTo().assertIsDisplayed()
                    .assertContentDescriptionEquals(state.pictureDescription.display[language])
                if(word==NounNumberContent.words.first()&&count==2&&phase==NounSayPhase.MANY)
                    captureNativeDisplayReview("noun-say-hidden-${if(de)"de"else"en"}-$window",compose) {compose.onNodeWithTag("noun-say-picture").assertIsDisplayed()}
                compose.onNodeWithTag("noun-say-reveal").performScrollTo().assertHeightIsAtLeast(56.dp).performClick()
                readable("noun-say-model")
                compose.onNodeWithTag("noun-say-model",useUnmergedTree=true).assertTextEquals(state.group.text.display[language])
                compose.onNodeWithTag("noun-say-model-listen").performScrollTo().performClick()
                if(word==NounNumberContent.words.first()&&count==2&&phase==NounSayPhase.MANY)
                    captureNativeDisplayReview("noun-say-revealed-${if(de)"de"else"en"}-$window",compose)
                compose.onNodeWithTag("noun-say-hide").performScrollTo().performClick()
                compose.onNodeWithTag("noun-say-model",useUnmergedTree=true).assertDoesNotExist()
                compose.onNodeWithTag("noun-say-next").performScrollTo().performClick()
            }
        }
        assertEquals(NounNumberContent.words.size * 2 * NounSayPhase.entries.size,listened)
        compose.onNodeWithTag("noun-say-question-replay").performScrollTo().performClick();assertEquals(1,questions)
        compose.runOnIdle {images=emptyMap()}
        compose.onNodeWithTag("noun-say-next").assertIsNotEnabled()
        compose.onNodeWithTag("noun-say-reveal").assertIsNotEnabled()
        compose.onNodeWithTag("noun-say-artwork-retry").performScrollTo().performClick()
        compose.onNodeWithTag("noun-say-next").assertIsEnabled()
    }
}
