package com.bellfamily.bastischool

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import com.bellfamily.bastischool.learning.models.ContentId
import com.bellfamily.bastischool.learning.models.ContentLanguage
import com.bellfamily.bastischool.learning.schoolstart.DressingContent
import com.bellfamily.bastischool.ui.common.LocalLargerSupportText
import com.bellfamily.bastischool.ui.dressing.DressingScreen
import com.bellfamily.bastischool.ui.testing.LayoutTestActivity
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized

@RunWith(Parameterized::class)
class DressingScreenTest(private val de: Boolean, private val short: Boolean) {
    @get:Rule val compose = createAndroidComposeRule<LayoutTestActivity>()
    companion object {
        @JvmStatic @Parameterized.Parameters(name = "de={0}-short={1}")
        fun cases() = listOf(arrayOf(false, false), arrayOf(true, false), arrayOf(false, true), arrayOf(true, true))
    }

    @Test fun allFiveWordsStaySelectableAndPlaybackIsManual() {
        val language = if (de) ContentLanguage.GERMAN else ContentLanguage.ENGLISH
        var selected by mutableStateOf(DressingContent.words.first())
        var soundOn by mutableStateOf(true)
        var heard = 0
        compose.setContent {
            CompositionLocalProvider(LocalDensity provides Density(1f, if (de) 2f else 1f),
                LocalLargerSupportText provides de) {
                MaterialTheme {
                    Box(Modifier.size(if (short) 640.dp else 360.dp, if (short) 320.dp else 800.dp)) {
                        DressingScreen(selected, language, soundOn, false,
                            onSelect = { selected = it }, onListen = { heard++ }, onHub = {})
                    }
                }
            }
        }
        compose.onNodeWithTag("school-dressing").assertExists()
        for (id in DressingContent.words) {
            val item = DressingContent.word(id)
            compose.onNodeWithTag("dressing-choice-${id.value}").performScrollTo().assertIsDisplayed().performClick()
            assertEquals(id, selected)
            compose.onNodeWithText(item.text.display[language]).assertExists()
            compose.onNodeWithText(DressingContent.sentence(id).display[language]).assertExists()
            compose.onNodeWithTag("dressing-listen").performScrollTo().performClick()
        }
        assertEquals(DressingContent.words.size, heard)
        compose.onNodeWithTag("dressing-hub").performScrollTo().assertIsDisplayed()
        compose.runOnIdle { soundOn = false }
        compose.onNodeWithTag("dressing-sound-off").assertExists()
        compose.onNodeWithTag("dressing-listen").assertIsNotEnabled()
    }
}
