package com.bellfamily.bastischool

import android.content.pm.ActivityInfo
import android.content.res.Configuration
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.unit.*
import com.bellfamily.bastischool.ui.home.*
import com.bellfamily.bastischool.ui.testing.LayoutTestActivity
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized

@RunWith(Parameterized::class)
class HomeMathsBrowseTest(private val de:Boolean,private val scale:Float,private val window:String) {
    @get:Rule val compose=createAndroidComposeRule<LayoutTestActivity>()
    companion object {
        @JvmStatic @Parameterized.Parameters(name="{2}-de={0}-font={1}")
        fun cases()=listOf(arrayOf<Any>(false,1f,"phone"),arrayOf<Any>(true,2f,"phone"),
            arrayOf<Any>(true,1.5f,"short"),arrayOf<Any>(true,2f,"tablet"))
    }
    private fun readable(tag:String) {
        val node=compose.onNodeWithTag(tag,useUnmergedTree=true).performScrollTo().assertIsDisplayed()
        val layouts=mutableListOf<TextLayoutResult>()
        node.performSemanticsAction(SemanticsActions.GetTextLayoutResult){assertTrue(it(layouts))}
        val result=layouts.single()
        assertFalse("$tag at $window/$scale",result.hasVisualOverflow)
        repeat(result.lineCount){assertFalse(result.isLineEllipsized(it))}
        val bounds=node.fetchSemanticsNode().boundsInRoot
        assertTrue(bounds.width+1>=result.size.width)
        assertTrue(bounds.height+1>=result.size.height)
    }
    @Test fun allTwentyChoicesStayReachableUnderReadableBilingualSections() {
        val landscape=window!="phone"
        compose.activity.requestedOrientation=if(landscape)ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE else ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
        compose.waitUntil(10_000){compose.activity.resources.configuration.orientation==
            if(landscape)Configuration.ORIENTATION_LANDSCAPE else Configuration.ORIENTATION_PORTRAIT}
        val (w,h)=when(window){"phone"->360 to 800;"short"->640 to 320;else->1100 to 800}
        var page by mutableStateOf("category:MATHS")
        val selected=mutableListOf<String>()
        compose.setContent { CompositionLocalProvider(LocalDensity provides Density(1f,scale)) {
            Box(Modifier.size(w.dp,h.dp)) { HomeBrowseScreen(page,de,{page=it},{selected+=it.homeId()}) }
        } }
        compose.onAllNodes(hasTestTag("home-activity-count") or hasTestTag("home-activity-math")).assertCountEquals(2)
        HomeMathsSection.entries.forEach { section ->
            val title="home-maths-title-${section.name}"
            readable(title)
            compose.onNodeWithTag(title).assertTextEquals(section.label(de))
                .assert(SemanticsMatcher.expectValue(SemanticsProperties.Heading,Unit))
            readable("home-maths-description-${section.name}")
            compose.onNodeWithTag(title).performScrollTo()
            captureNativeDisplayReview("maths-layout-$window-${if(de)"de"else"en"}-${(scale*10).toInt()}-${section.name.lowercase()}",compose) {
                compose.onNodeWithTag(title).assertIsDisplayed()
            }
            section.activityIds.forEach { id ->
                val card=homeActivity(id)
                compose.onNodeWithText(if(de)card.titleDe else card.titleEn).performScrollTo().assertIsDisplayed()
                compose.onNodeWithTag("home-activity-$id").performScrollTo()
                    .assertHeightIsAtLeast(56.dp).assertWidthIsAtLeast(56.dp).assertHasClickAction().performClick()
            }
        }
        assertEquals(20,selected.distinct().size)
        assertEquals(HomeCategory.MATHS.activityIds.toSet(),selected.toSet())
        compose.runOnIdle{page="all"}
        HomeMathsSection.entries.forEach { compose.onNodeWithTag("home-maths-title-${it.name}").assertDoesNotExist() }
        compose.onNodeWithTag("home-activity-mixed").performScrollTo().assertIsDisplayed()
        compose.onAllNodes(hasClickAction() and hasAnyAncestor(hasTestTag("home-scroll"))).assertCountEquals(36)
    }
}
