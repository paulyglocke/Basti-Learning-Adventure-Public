package com.bellfamily.bastischool.ui.grammar

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.*
import androidx.compose.ui.unit.dp
import com.bellfamily.bastischool.learning.grammar.*
import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.ui.common.*

@Composable
fun NounSayScreen(state: NounSayState, language: ContentLanguage, images: Map<ContentId, ImageBitmap>,
    busy: Boolean, saveFailed: Boolean, audioFailed: Boolean, artworkFailed: Boolean, artworkBusy: Boolean,
    onAction: (NounSay.Action) -> Unit, onQuestion: () -> Unit, onModel: () -> Unit,
    onRetry: () -> Unit, onRetryArtwork: () -> Unit, onLearn: () -> Unit, onHome: () -> Unit,
    modifier: Modifier = Modifier) {
    fun t(en: String, de: String) = if(language == ContentLanguage.GERMAN) de else en
    val picturesReady = NounNumberContent.words.all { it.vocabulary in images }
    val ready = !busy && !saveFailed && picturesReady
    Column(modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp).testTag("noun-say-screen"),
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        NativeActivityTitle(NounSay.title.display[language])
        if(saveFailed) {
            NativeSupportMessage(t("Your saved practice is kept. Please try again.", "Deine gespeicherte Übung bleibt erhalten. Versuche es erneut."))
            NativeActionButton(t("Try again", "Erneut versuchen"), NativeActionRole.SECONDARY, onRetry,
                Modifier.testTag("noun-say-retry-save"), !busy)
        }
        if(!picturesReady) {
            Text(if(artworkFailed) t("Some pictures could not be opened. Please try again.", "Einige Bilder konnten nicht geöffnet werden. Versuche es erneut.")
                else t("Opening pictures…", "Bilder werden geöffnet…"), Modifier.testTag("noun-say-artwork-status"))
            if(artworkFailed) NativeActionButton(t("Try pictures again", "Bilder erneut laden"), NativeActionRole.SECONDARY, onRetryArtwork,
                Modifier.testTag("noun-say-artwork-retry"), !artworkBusy)
        }
        if(audioFailed) Text(t("Speech is unavailable. You can keep practising. Check installed offline voices.",
            "Die Sprachausgabe ist nicht verfügbar. Du kannst weiterüben. Prüfe installierte Offline-Stimmen."))
        Text(NounSay.question.display[language], Modifier.fillMaxWidth().testTag("noun-say-question"), style = MaterialTheme.typography.titleLarge)
        NativeActionButton(t("Hear the question", "Frage anhören"), NativeActionRole.SECONDARY, onQuestion,
            Modifier.testTag("noun-say-question-replay"), ready)
        Text(if(state.phase == NounSayPhase.ONE) t("First, one object", "Zuerst ein Gegenstand") else t("Now, more than one", "Jetzt mehrere"),
            Modifier.testTag("noun-say-phase"), style = MaterialTheme.typography.titleMedium)
        Surface(Modifier.fillMaxWidth().testTag("noun-say-picture").clearAndSetSemantics {
            contentDescription = if(state.revealed) state.group.text.display[language] else state.pictureDescription.display[language]
        }, color = MaterialTheme.colorScheme.surfaceVariant, shape = MaterialTheme.shapes.medium) {
            Box(Modifier.padding(12.dp)) { NounNumberPicture(state.group, images[state.vocabulary]) }
        }
        if(state.revealed) {
            NativeSupportMessage(state.group.text.display[language], Modifier.fillMaxWidth().testTag("noun-say-model"))
            NativeActionButton(t("Hear the example", "Beispiel anhören"), NativeActionRole.SECONDARY, onModel,
                Modifier.testTag("noun-say-model-listen"), ready)
            NativeActionButton(t("Try without the words", "Ohne Wörter versuchen"), NativeActionRole.SECONDARY,
                { onAction(NounSay.Action.Hide) }, Modifier.testTag("noun-say-hide"), ready)
        } else NativeActionButton(t("Show the words", "Wörter zeigen"), NativeActionRole.SECONDARY,
            { onAction(NounSay.Action.Reveal) }, Modifier.testTag("noun-say-reveal"), ready)
        NativeActionButton(if(state.phase == NounSayPhase.ONE) t("Now show more", "Jetzt mehrere zeigen") else t("Next object", "Nächster Gegenstand"),
            NativeActionRole.PRIMARY, { onAction(NounSay.Action.Next) }, Modifier.testTag("noun-say-next"), ready)
        Text(t("Choose an object", "Wähle einen Gegenstand"), style = MaterialTheme.typography.titleMedium)
        NativeChoiceRows(NounNumberContent.words) { word ->
            NativeActionButton(word.item.text.display[language], NativeActionRole.SECONDARY, { onAction(NounSay.Action.Word(word.vocabulary)) },
                Modifier.weight(1f).testTag("noun-say-word-${word.vocabulary.value}").semantics { selected = word.vocabulary == state.vocabulary }, ready)
        }
        NativeChoiceRows(listOf(2, 3)) { count ->
            NativeActionButton(t("Use $count for the group", "$count für die Gruppe"), NativeActionRole.SECONDARY, { onAction(NounSay.Action.Count(count)) },
                Modifier.weight(1f).testTag("noun-say-count-$count").semantics { selected = count == state.pluralCount }, ready)
        }
        NativeActionButton(t("Back to learning", "Zurück zum Kennenlernen"), NativeActionRole.NAVIGATION, onLearn,
            Modifier.testTag("noun-say-learn"), !busy)
        NativeActionButton(t("Back home", "Zurück zum Start"), NativeActionRole.NAVIGATION, onHome,
            Modifier.testTag("noun-say-home"), !busy)
    }
}
