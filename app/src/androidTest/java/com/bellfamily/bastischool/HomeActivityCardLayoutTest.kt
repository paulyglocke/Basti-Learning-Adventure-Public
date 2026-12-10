package com.bellfamily.bastischool

import android.content.pm.ActivityInfo
import android.content.res.Configuration
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import androidx.test.platform.app.InstrumentationRegistry
import com.bellfamily.bastischool.ui.home.*
import com.bellfamily.bastischool.ui.testing.LayoutTestActivity
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized

@RunWith(Parameterized::class)
class HomeActivityCardLayoutTest(private val de:Boolean,private val window:String,private val scale:Float) {
    @get:Rule val compose=createAndroidComposeRule<LayoutTestActivity>()
    companion object {
        @JvmStatic @Parameterized.Parameters(name="de={0}-{1}-font={2}")
        fun cases()=listOf(false,true).flatMap { de -> listOf(
            arrayOf<Any>(de,"phone",1f),arrayOf<Any>(de,"phone",2f),
            arrayOf<Any>(de,"short",2f),arrayOf<Any>(de,"tabletPortrait",2f),
            arrayOf<Any>(de,"tabletLandscape",1f)) }
    }

    private fun readable(id:String,text:String):TextLayoutResult {
        val node=compose.onNode(hasText(text) and hasAnyAncestor(hasTestTag("home-activity-$id")),useUnmergedTree=true)
            .performScrollTo().assertIsDisplayed()
        val layouts=mutableListOf<TextLayoutResult>()
        node.performSemanticsAction(SemanticsActions.GetTextLayoutResult){assertTrue(it(layouts))}
        val layout=layouts.single()
        assertFalse("Clipped text: $id/$window/$scale",layout.hasVisualOverflow)
        repeat(layout.lineCount){assertFalse(layout.isLineEllipsized(it))}
        val bounds=node.getUnclippedBoundsInRoot()
        val density=compose.density
        assertTrue(with(density){(bounds.right-bounds.left).toPx()}+1>=layout.size.width)
        assertTrue(with(density){(bounds.bottom-bounds.top).toPx()}+1>=layout.size.height)
        return layout
    }

    @OptIn(ExperimentalTestApi::class)
    @Test fun allCardsKeepReadableCopyArtworkAndExactSingleActivation() {
        val landscape=window in listOf("short","tabletLandscape")
        compose.activity.requestedOrientation=if(landscape)ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE else ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
        compose.waitUntil(10_000){compose.activity.resources.configuration.orientation==
            if(landscape)Configuration.ORIENTATION_LANDSCAPE else Configuration.ORIENTATION_PORTRAIT}
        val (w,h)=when(window){"phone"->360 to 800;"short"->640 to 320;"tabletPortrait"->800 to 1100;else->1100 to 800}
        val selected=mutableListOf<String>()
        compose.setContent { CompositionLocalProvider(LocalDensity provides Density(1f,scale)) {
            Box(Modifier.size(w.dp,h.dp)) { HomeBrowseScreen("all",de,{}, {selected+=it.homeId()}) }
        } }
        val numberOrder=homeActivity("numberOrder")
        val orderTitle=readable("numberOrder",if(de)numberOrder.titleDe else numberOrder.titleEn)
        captureNativeDisplayReview("cards-${window.lowercase()}-${if(de)"de"else"en"}-${(scale*10).toInt()}-number-order",compose) {
            compose.onNodeWithTag("home-activity-numberOrder").assertIsDisplayed()
        }
        if(de&&window=="phone")assertEquals("Zahlenfolge should fit without breaking the word",1,orderTitle.lineCount)
        val cards=homeActivities()
        cards.forEach { card ->
            val id=card.homeId()
            readable(id,if(de)card.titleDe else card.titleEn)
            readable(id,if(de)card.descriptionDe else card.descriptionEn)
            compose.onNodeWithTag("home-activity-art-$id",useUnmergedTree=true).performScrollTo().assertIsDisplayed()
            val entry=compose.onNodeWithTag("home-activity-$id").performScrollTo()
                .assertHeightIsAtLeast(56.dp).assertWidthIsAtLeast(56.dp)
                .assert(SemanticsMatcher.expectValue(SemanticsProperties.Role,Role.Button)).assertHasClickAction()
            if(id=="numberOrder") {
                InstrumentationRegistry.getInstrumentation().sendKeyDownUpSync(android.view.KeyEvent.KEYCODE_TAB)
                entry.performSemanticsAction(SemanticsActions.RequestFocus){assertTrue(it())}
                entry.assertIsFocused().performKeyInput{pressKey(Key.Enter)}
            } else entry.performClick()
        }
        assertEquals(cards.map{it.homeId()},selected)
        compose.onNodeWithTag("home-activity-mixed").performScrollTo()
        captureNativeDisplayReview("cards-${window.lowercase()}-${if(de)"de"else"en"}-${(scale*10).toInt()}-last-card",compose) {
            compose.onNodeWithTag("home-activity-mixed").assertIsDisplayed()
        }
    }
}
