package com.bellfamily.bastischool.ui.schoolstart

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.schoolstart.SchoolStartContent
import com.bellfamily.bastischool.ui.common.*

@Composable
fun SchoolStartHubScreen(language: ContentLanguage, onBag: () -> Unit, onHome: () -> Unit, onSoundPlay: () -> Unit = {}, onDressing: () -> Unit = {}, onHearAct: () -> Unit = {}, onSpatialCopy: () -> Unit = {}, onTogether: () -> Unit = {}, modifier: Modifier = Modifier) {
    val de=language==ContentLanguage.GERMAN
    Column(modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp).testTag("school-start-hub"),
        verticalArrangement=Arrangement.spacedBy(16.dp)) {
        NativeActivityTitle(SchoolStartContent.title.display[language])
        Text(if(de) "Entdecken, sprechen und gemeinsam ausprobieren." else "Explore, talk and try things together.")
        BundledArtwork(requireNotNull(SchoolStartContent.words.first().item.artwork), Modifier.fillMaxWidth().height(180.dp))
        NativeActionButton(SchoolStartContent.bagTitle.display[language], NativeActionRole.PRIMARY, onBag,
            Modifier.testTag("school-start-bag"))
        NativeActionButton(if(de) "Deutsche Silben entdecken" else "Explore German word sounds", NativeActionRole.SECONDARY, onSoundPlay,
            Modifier.testTag("school-start-sound-play"))
        NativeActionButton(if(de) "Anziehen und Kleidung" else "Getting dressed", NativeActionRole.SECONDARY, onDressing,
            Modifier.testTag("school-start-dressing"))
        NativeActionButton(if(de) "Hören und gemeinsam ausprobieren" else "Hear and try together", NativeActionRole.SECONDARY, onHearAct,
            Modifier.testTag("school-start-hear-act"))
        NativeActionButton(if(de) "Formen nachlegen" else "Copy the shapes", NativeActionRole.SECONDARY, onSpatialCopy,
            Modifier.testTag("school-start-spatial-copy"))
        NativeActionButton(if(de) "Gemeinsam ausprobieren" else "Try together", NativeActionRole.SECONDARY, onTogether,
            Modifier.testTag("school-start-together"))
        NativeActionButton(if(de) "Zurück zum Start" else "Back home", NativeActionRole.NAVIGATION, onHome,
            Modifier.testTag("school-start-home"))
    }
}
