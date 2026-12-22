package com.bellfamily.bastischool.ui.schoolstart

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.*
import androidx.compose.ui.unit.dp
import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.schoolstart.*
import com.bellfamily.bastischool.ui.common.*

@Composable
fun SchoolStartJourneyScreen(state: SchoolStartState, language: ContentLanguage, images: Map<ContentId, ImageBitmap>,
    artworkBusy: Boolean, artworkFailed: Boolean, audioFailed: Boolean,
    onAction: (SchoolStartFlow.Action) -> Unit, onInstruction: () -> Unit, onModel: () -> Unit,
    onRetry: () -> Unit, onHub: () -> Unit, modifier: Modifier = Modifier) {
    fun t(en: String, de: String) = if(language==ContentLanguage.GERMAN) de else en
    val word=SchoolStartContent.word(state.word)
    val picture=images[state.word]
    val ready=picture!=null
    Column(modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp).testTag("school-start-journey"),
        verticalArrangement=Arrangement.spacedBy(12.dp)) {
        NativeActivityTitle(SchoolStartContent.bagTitle.display[language])
        NativeChoiceRows(SchoolStartStage.entries) {stage ->
            NativeActionButton(stage.title.display[language], NativeActionRole.SECONDARY, {onAction(SchoolStartFlow.Action.Stage(stage))},
                Modifier.weight(1f).testTag("school-start-stage-${stage.key}").semantics {selected=state.stage==stage})
        }
        Text(state.stage.title.display[language], style=MaterialTheme.typography.titleLarge, modifier=Modifier.testTag("school-start-stage-title"))
        Surface(Modifier.fillMaxWidth(), color=MaterialTheme.colorScheme.surfaceVariant, shape=MaterialTheme.shapes.medium) {
            Box(Modifier.fillMaxWidth().height(180.dp).padding(12.dp).testTag("school-start-picture").clearAndSetSemantics {
                contentDescription=word.item.text.display[language]
            }) {
                if(picture!=null) Image(picture, null, Modifier.fillMaxSize().testTag("school-start-art-${state.word.value}"), contentScale=ContentScale.Fit)
                else Text(t("Picture unavailable", "Bild nicht verfügbar"))
            }
        }
        if(!ready) {
            Text(if(artworkBusy) t("Opening pictures…", "Bilder werden geöffnet…")
                else t("This picture could not be opened. Please try again.", "Dieses Bild konnte nicht geöffnet werden. Versuche es erneut."),
                Modifier.testTag("school-start-artwork-status"))
            if(artworkFailed || !artworkBusy) NativeActionButton(t("Try pictures again", "Bilder erneut laden"), NativeActionRole.SECONDARY,
                onRetry, Modifier.testTag("school-start-artwork-retry"), !artworkBusy)
        }
        if(audioFailed) NativeSupportMessage(t("Speech is unavailable. You can keep exploring. Check installed offline voices.",
            "Die Sprachausgabe ist nicht verfügbar. Du kannst weiter entdecken. Prüfe installierte Offline-Stimmen."))
        if(state.stage==SchoolStartStage.TOGETHER) CompanionCard(SchoolStartContent.instruction(state).display[language], language,
            {if(ready)onInstruction()}, enabled=ready, promptTag="school-start-prompt", listenTag="school-start-listen")
        else {
            Text(SchoolStartContent.instruction(state).display[language], Modifier.fillMaxWidth().testTag("school-start-prompt"), style=MaterialTheme.typography.titleMedium)
            NativeActionButton(t("Listen again", "Noch einmal anhören"), NativeActionRole.SECONDARY, {if(ready)onInstruction()},
                Modifier.testTag("school-start-listen"), ready)
        }
        if(state.stage==SchoolStartStage.LISTEN || state.stage==SchoolStartStage.SAY && state.revealed) {
            NativeSupportMessage(word.model.display[language], Modifier.fillMaxWidth().testTag("school-start-model"))
            NativeActionButton(t("Hear the sentence", "Satz anhören"), NativeActionRole.SECONDARY, {if(ready)onModel()},
                Modifier.testTag("school-start-model-listen"), ready)
        }
        if(state.stage==SchoolStartStage.SAY) {
            NativeActionButton(if(state.revealed)t("Try without the words", "Ohne Wörter versuchen") else t("Show the words", "Wörter zeigen"),
                NativeActionRole.SECONDARY, {if(ready)onAction(if(state.revealed)SchoolStartFlow.Action.Hide else SchoolStartFlow.Action.Reveal)},
                Modifier.testTag(if(state.revealed)"school-start-hide" else "school-start-reveal"), ready)
        }
        if(state.stage!=SchoolStartStage.TOGETHER) NativeActionButton(
            if(state.stage==SchoolStartStage.LISTEN)SchoolStartStage.SAY.title.display[language] else SchoolStartStage.TOGETHER.title.display[language],
            NativeActionRole.PRIMARY, {onAction(SchoolStartFlow.Action.Next)}, Modifier.testTag("school-start-next"))
        Text(t("Choose an object", "Wähle einen Gegenstand"), style=MaterialTheme.typography.titleMedium)
        NativeChoiceRows(SchoolStartContent.words) {option ->
            NativeActionButton(option.item.text.display[language], NativeActionRole.SECONDARY, {onAction(SchoolStartFlow.Action.Word(option.id))},
                Modifier.weight(1f).testTag("school-start-word-${option.id.value}").semantics {selected=option.id==state.word})
        }
        if(state.stage==SchoolStartStage.TOGETHER) NativeSupportMessage(t("Try this away from the screen with a grown-up. You can come back another time.",
            "Probiere das mit einem Erwachsenen ohne Bildschirm aus. Du kannst ein anderes Mal zurückkommen."))
        NativeActionButton(if(state.stage==SchoolStartStage.TOGETHER)t("Finish for now", "Für heute fertig") else t("Back to School Start", "Zurück zu Mein Schulstart"),
            NativeActionRole.NAVIGATION, onHub, Modifier.testTag("school-start-hub-back"))
    }
}
