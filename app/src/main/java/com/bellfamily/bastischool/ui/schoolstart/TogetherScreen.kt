package com.bellfamily.bastischool.ui.schoolstart

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.*
import androidx.compose.ui.unit.dp
import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.schoolstart.*
import com.bellfamily.bastischool.ui.common.*

@Composable
fun TogetherScreen(state: TogetherState, language: ContentLanguage, soundOn: Boolean, audioFailed: Boolean,
    onAction: (TogetherFlow.Action) -> Unit, onListen: (TogetherAudio.Part) -> Unit, onHub: () -> Unit,
    modifier: Modifier = Modifier) {
    val de = language == ContentLanguage.GERMAN
    fun t(en: String, german: String) = if (de) german else en
    val card = TogetherContent.card(state.card)
    key(state.card, state.paused) {
        Column(modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp).testTag("school-together"),
            verticalArrangement = Arrangement.spacedBy(12.dp)) {
            NativeActivityTitle(if (state.paused) t("Time for a break", "Zeit für eine Pause") else TogetherContent.title.display[language])
            if (state.paused) {
                CompanionCard(TogetherContent.pause.display[language], language, { onListen(TogetherAudio.Part.INVITATION) },
                    enabled = soundOn, promptTag = "together-pause-prompt", listenTag = "together-listen")
                NativeActionButton(t("Back to the same idea", "Zurück zur gleichen Idee"), NativeActionRole.PRIMARY,
                    { onAction(TogetherFlow.Action.Resume) }, Modifier.testTag("together-resume"))
            } else {
                Text(t("Choose an idea with a grown-up. You can point, talk, watch or skip. Finish whenever you choose.",
                    "Wähle mit einem Erwachsenen eine Idee. Du kannst zeigen, sprechen, zuschauen oder aussetzen. Höre auf, wann du möchtest."),
                    Modifier.fillMaxWidth().testTag("together-introduction"))
                Text(card.title.display[language], Modifier.fillMaxWidth().testTag("together-card-title").semantics { heading() },
                    style = MaterialTheme.typography.headlineSmall)
                BundledArtwork(card.artwork, Modifier.fillMaxWidth().height(160.dp).testTag("together-picture")
                    .semantics { contentDescription = card.pictureLabel.display[language] })
                CompanionCard(card.invitation.display[language], language, { onListen(TogetherAudio.Part.INVITATION) },
                    enabled = soundOn, promptTag = "together-prompt", listenTag = "together-listen")
                NativeActionButton(t("Choose a quiet break", "Eine ruhige Pause wählen"), NativeActionRole.SECONDARY,
                    { onAction(TogetherFlow.Action.Pause) }, Modifier.testTag("together-pause"))
                Text(t("A grown-up can model one possible response. Another answer or a gesture is welcome.",
                    "Ein Erwachsener kann eine mögliche Antwort vormachen. Eine andere Antwort oder eine Geste ist willkommen."),
                    Modifier.fillMaxWidth())
                NativeActionButton(if (state.modelRevealed) t("Hide the example", "Beispiel ausblenden") else t("Show an example", "Ein Beispiel zeigen"),
                    NativeActionRole.SECONDARY, { onAction(if (state.modelRevealed) TogetherFlow.Action.Hide else TogetherFlow.Action.Reveal) },
                    Modifier.testTag("together-model-toggle"))
                if (state.modelRevealed) {
                    NativeSupportMessage(card.model.display[language], Modifier.testTag("together-model"))
                    NativeActionButton(t("Hear the example", "Beispiel anhören"), NativeActionRole.SECONDARY,
                        { onListen(TogetherAudio.Part.MODEL) }, Modifier.testTag("together-model-listen"), soundOn)
                }
                Text(t("Helpful words to try together", "Hilfreiche Worte gemeinsam ausprobieren"),
                    Modifier.fillMaxWidth().semantics { heading() }, style = MaterialTheme.typography.titleMedium)
                NativeSupportMessage(TogetherContent.phrase(state.phrase).text.display[language], Modifier.testTag("together-phrase"))
                NativeActionButton(t("Hear these words", "Diese Worte anhören"), NativeActionRole.SECONDARY,
                    { onListen(TogetherAudio.Part.PHRASE) }, Modifier.testTag("together-phrase-listen"), soundOn)
                Text(t("Try asking, then swap roles. The grown-up can respond in a helpful way. You can choose different words.",
                    "Fragt euch etwas und tauscht die Rollen. Der Erwachsene kann hilfreich antworten. Ihr könnt andere Worte wählen."), Modifier.fillMaxWidth())
                TogetherContent.phrases.forEach { phrase ->
                    NativeActionButton(phrase.text.display[language], NativeActionRole.SECONDARY,
                        { onAction(TogetherFlow.Action.Phrase(phrase.id)) },
                        Modifier.testTag("together-phrase-${phrase.id.value}").semantics { selected = state.phrase == phrase.id })
                }
                NativeActionButton(t("Next idea", "Nächste Idee"), NativeActionRole.PRIMARY,
                    { onAction(TogetherFlow.Action.Next) }, Modifier.testTag("together-next"))
                Text(t("Choose an idea", "Wähle eine Idee"), Modifier.semantics { heading() }, style = MaterialTheme.typography.titleMedium)
                TogetherContent.cards.forEach { option ->
                    NativeActionButton(option.title.display[language], NativeActionRole.SECONDARY,
                        { onAction(TogetherFlow.Action.Card(option.key)) },
                        Modifier.testTag("together-card-${option.key}").semantics { selected = state.card == option.key })
                }
            }
            if (!soundOn) NativeSupportMessage(t("Sound is off. You can read and try this together.",
                "Ton ist ausgeschaltet. Ihr könnt gemeinsam lesen und ausprobieren."), Modifier.testTag("together-sound-off"))
            else if (audioFailed) NativeSupportMessage(t("Speech is unavailable. You can read this together or choose another idea.",
                "Die Sprachausgabe ist nicht verfügbar. Ihr könnt gemeinsam lesen oder eine andere Idee wählen."), Modifier.testTag("together-audio-unavailable"))
            NativeActionButton(t("Finish for now", "Für heute fertig"), NativeActionRole.NAVIGATION,
                onHub, Modifier.testTag("together-hub"))
        }
    }
}
