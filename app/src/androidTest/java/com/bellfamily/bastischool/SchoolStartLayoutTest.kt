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
import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.schoolstart.*
import com.bellfamily.bastischool.ui.common.*
import com.bellfamily.bastischool.ui.schoolstart.*
import com.bellfamily.bastischool.ui.testing.LayoutTestActivity
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized

@RunWith(Parameterized::class)
class SchoolStartLayoutTest(private val de:Boolean,private val window:String,private val scale:Float) {
    @get:Rule val compose=createAndroidComposeRule<LayoutTestActivity>()
    companion object {@JvmStatic @Parameterized.Parameters(name="de={0}-{1}-font={2}") fun cases()=listOf(false,true).flatMap {de->
        listOf("phone","short","tabletportrait","tabletlandscape").flatMap {w->listOf(1f,2f).map {arrayOf<Any>(de,w,it)}}}}
    private fun readable(tag:String) {
        val layouts=mutableListOf<TextLayoutResult>()
        compose.onNodeWithTag(tag,useUnmergedTree=true).performScrollTo().assertIsDisplayed()
            .performSemanticsAction(SemanticsActions.GetTextLayoutResult) {assertTrue(it(layouts))}
        val result=layouts.single()
        assertFalse("Overflow $tag/$de/$window/$scale: ${result.layoutInput.text.text}, size=${result.size}, width=${result.multiParagraph.width}, height=${result.multiParagraph.height}",result.hasVisualOverflow)
        repeat(layouts.single().lineCount) {assertFalse(layouts.single().isLineEllipsized(it))}
    }
    @Test fun allWordsAndStagesStayReachableAndHiddenModelIsAbsentFromTextAndSemantics() {
        val landscape=window=="short"||window=="tabletlandscape"
        compose.activity.requestedOrientation=if(landscape)ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE else ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
        compose.waitUntil(10_000) {compose.activity.resources.configuration.orientation==
            if(landscape)Configuration.ORIENTATION_LANDSCAPE else Configuration.ORIENTATION_PORTRAIT}
        val (w,h)=when(window) {"phone"->360 to 800;"short"->640 to 320;"tabletportrait"->800 to 1100;else->1100 to 800}
        val lang=if(de)ContentLanguage.GERMAN else ContentLanguage.ENGLISH
        val loaded=SchoolStartContent.words.associate {it.id to checkNotNull(BundledArtworkCache.load(compose.activity.assets,it.item.artwork!!,384))}
        var images by mutableStateOf<Map<ContentId,ImageBitmap>>(loaded)
        var state by mutableStateOf(SchoolStartState());var listens=0;var models=0;var hub by mutableStateOf(true);var finished=0
        compose.setContent {CompositionLocalProvider(LocalDensity provides Density(1f,scale),LocalLargerSupportText provides de) {
            MaterialTheme {Box(Modifier.size(w.dp,h.dp)) {
                if(hub)SchoolStartHubScreen(lang,{hub=false},{}) else SchoolStartJourneyScreen(state,lang,images,false,images.isEmpty(),false,
                    onAction={state=SchoolStartFlow.reduce(state,it)},onInstruction={listens++},onModel={models++},onRetry={images=loaded},onHub={finished++;hub=true})
            }}
        }}
        fun click(tag:String) {compose.onNodeWithTag(tag).performScrollTo().assertIsDisplayed().assertHeightIsAtLeast(56.dp).performClick()}
        click("school-start-bag")
        for(word in SchoolStartContent.words) {
            click("school-start-word-${word.id.value}")
            for(stage in SchoolStartStage.entries) {
                click("school-start-stage-${stage.key}")
                assertEquals(stage,state.stage);assertEquals(word.id,state.word)
                readable("school-start-prompt")
                compose.onNodeWithTag("school-start-picture").performScrollTo().assertIsDisplayed().assertContentDescriptionEquals(word.item.text.display[lang])
                click("school-start-listen")
                if(stage==SchoolStartStage.SAY) {
                    compose.onNodeWithTag("school-start-model",useUnmergedTree=true).assertDoesNotExist()
                    compose.onNodeWithText(word.model.display[lang],useUnmergedTree=true).assertDoesNotExist()
                    compose.onNodeWithContentDescription(word.model.display[lang],useUnmergedTree=true).assertDoesNotExist()
                    compose.onNodeWithTag("school-start-model-listen").assertDoesNotExist()
                    if(word==SchoolStartContent.words.first()&&scale==2f) {
                        compose.onNodeWithTag("school-start-picture").performScrollTo()
                        captureNativeDisplayReview("school-start-hidden-${if(de)"de"else"en"}-$window",compose)
                    }
                    click("school-start-reveal");readable("school-start-model");click("school-start-model-listen")
                    click("school-start-hide");compose.onNodeWithTag("school-start-model",true).assertDoesNotExist()
                    click("school-start-next");assertEquals(SchoolStartStage.TOGETHER,state.stage)
                } else if(stage==SchoolStartStage.LISTEN) {readable("school-start-model");click("school-start-model-listen")}
                else compose.onNodeWithTag("school-start-model-listen").assertDoesNotExist()
            }
        }
        assertEquals(12,listens);assertEquals(8,models)
        click("school-start-stage-say");compose.runOnIdle {images=emptyMap()}
        compose.onNodeWithTag("school-start-listen").assertIsNotEnabled()
        compose.onNodeWithTag("school-start-reveal").assertIsNotEnabled()
            .performSemanticsAction(SemanticsActions.OnClick) {it()}
        assertFalse(state.revealed)
        click("school-start-artwork-retry");click("school-start-reveal");assertTrue(state.revealed)
        click("school-start-stage-together");click("school-start-hub-back");assertEquals(1,finished)
        compose.onNodeWithTag("school-start-hub").assertExists()
    }
}
