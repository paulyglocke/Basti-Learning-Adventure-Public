package com.bellfamily.bastischool.ui.schoolstart

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.bellfamily.bastischool.learning.models.ContentId
import com.bellfamily.bastischool.learning.models.ContentLanguage
import com.bellfamily.bastischool.learning.schoolstart.HearActContent
import com.bellfamily.bastischool.ui.common.*

@Composable
fun HearActScreen(
    selected: ContentId,
    language: ContentLanguage,
    soundOn: Boolean,
    audioFailed: Boolean,
    onSelect: (ContentId) -> Unit,
    onListen: (ContentId) -> Unit,
    onHub: () -> Unit,
    modifier: Modifier = Modifier
) {
    val companion = HearActContent.companion(selected)
    val de = language == ContentLanguage.GERMAN
    var showModel by remember(selected) { mutableStateOf(false) }
    Column(modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)
        .testTag("hear-act"), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        NativeActivityTitle(if (de) "Hören und gemeinsam ausprobieren" else "Hear and try together")
        Text(if (de) "Höre eine Anweisung. Probiere sie mit einem Erwachsenen und echten Dingen aus. Es gibt keine Punkte."
            else "Hear a direction. Try it with an adult and real things. There are no scores.",
            style = MaterialTheme.typography.bodyLarge)
        Text(companion.action.instruction.display[language], style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.testTag("hear-act-instruction"))
        NativeActionButton(if (de) "Nochmal hören" else "Replay direction", NativeActionRole.PRIMARY,
            { onListen(selected) }, Modifier.testTag("hear-act-replay"), enabled = soundOn)
        if (!soundOn) Text(if (de) "Ton ist ausgeschaltet. Lies die Anweisung gemeinsam vor."
            else "Sound is off. Read the direction together.", modifier = Modifier.testTag("hear-act-sound-off"))
        else if (audioFailed) Text(if (de) "Sprachausgabe nicht verfügbar. Lest die Anweisung gemeinsam vor."
            else "Speech is unavailable. Read the direction together.", modifier = Modifier.testTag("hear-act-audio-unavailable"))

        NativeActionButton(if (showModel) {
            if (de) "Bildmodell ausblenden" else "Hide picture model"
        } else {
            if (de) "Bildmodell zeigen" else "Show picture model"
        }, NativeActionRole.SECONDARY, { showModel = !showModel },
            Modifier.testTag("hear-act-model-toggle"))
        if (showModel) BundledArtwork(companion.action.illustrationAsset,
            Modifier.fillMaxWidth().height(220.dp).testTag("hear-act-picture-model"))

        Text(if (de) "Mit einem Erwachsenen ausprobieren" else "Try together with an adult",
            style = MaterialTheme.typography.titleLarge)
        Text(companion.adultPrompt.display[language], style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.testTag("hear-act-adult-prompt"))
        Text(if (de) "Ihr entscheidet, ob und wie ihr es ausprobiert. Die App prüft keine Bewegung."
            else "You choose whether and how to try it. The app does not check the action.",
            style = MaterialTheme.typography.bodyMedium)
        Text(if (de) "Wähle eine andere Anweisung." else "Choose another direction.",
            style = MaterialTheme.typography.titleMedium)
        HearActContent.companions.forEach { option ->
            NativeActionButton(option.action.label.display[language],
                if (option.action.id == selected) NativeActionRole.SECONDARY else NativeActionRole.NAVIGATION,
                { onSelect(option.action.id) }, Modifier.testTag("hear-act-choice-${option.action.id.value}"))
        }
        NativeActionButton(if (de) "Zurück zur Schulvorbereitung" else "Back to school start",
            NativeActionRole.NAVIGATION, onHub, Modifier.testTag("hear-act-hub"))
    }
}
