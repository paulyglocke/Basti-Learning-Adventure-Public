package com.bellfamily.bastischool.ui.grammar

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.*
import androidx.compose.ui.unit.dp
import com.bellfamily.bastischool.learning.grammar.*
import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.session.*
import com.bellfamily.bastischool.ui.common.*

@Composable
fun NounNumberScreen(state: SessionState?, language: ContentLanguage, practice: Boolean,
    vocabulary: ContentId, pluralCount: Int, busy: Boolean, saveFailed: Boolean, audioFailed: Boolean,
    onWord: (ContentId) -> Unit, onCount: (Int) -> Unit, onPhrase: (ContentId) -> Unit,
    onContrast: () -> Unit, onIntroduction: () -> Unit, onPractice: () -> Unit, onLearn: () -> Unit,
    onAction: (SessionAction) -> Unit, onReplay: () -> Unit, onAgain: () -> Unit, onRetry: () -> Unit,
    onHome: () -> Unit, images: Map<ContentId, ImageBitmap>, artworkFailed: Boolean, artworkBusy: Boolean,
    onRetryArtwork: () -> Unit, modifier: Modifier = Modifier, onPop: (String) -> Unit = {}, onSay: () -> Unit = {},
    onExample: () -> Unit = {}) {
    fun t(en: String, de: String) = if(language == ContentLanguage.GERMAN) de else en
    val picturesReady = images.size == NounNumberContent.words.size
    val ready = !busy && !saveFailed && (picturesReady || state?.phase == SessionPhase.COMPLETED) && (!practice || state?.language == language)
    if(practice && state?.phase == SessionPhase.COMPLETED) {
        NativeCompletionScreen(state.plan.id.value, language, state.plan.completionText.display[language], ready,
            "noun-number-", onReplay, onAgain, onHome, onPop, modifier, saveFailed, onRetry, audioFailed) {
            NativeActionButton(t("Learn one and many", "Einzahl und Mehrzahl kennenlernen"), NativeActionRole.NAVIGATION,
                onLearn, Modifier.testTag("noun-number-learn"), ready)
        }
        return
    }
    Column(modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp).testTag("noun-number-screen"),
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        NativeActivityTitle(NounNumberContent.title.display[language])
        if(!picturesReady) {
            Text(if(artworkFailed) t("Some pictures could not be opened. Please try again.", "Einige Bilder konnten nicht geöffnet werden. Versuche es erneut.")
                else t("Opening pictures…", "Bilder werden geöffnet…"), Modifier.testTag("noun-number-artwork-status"))
            if(artworkFailed) NativeActionButton(t("Try pictures again", "Bilder erneut laden"), NativeActionRole.SECONDARY, onRetryArtwork,
                Modifier.testTag("noun-number-artwork-retry"), !artworkBusy)
        }
        if(saveFailed) {
            NativeSupportMessage(t("Your saved practice is kept. Please try again.", "Deine gespeicherte Übung bleibt erhalten. Versuche es erneut."))
            NativeActionButton(t("Try again", "Erneut versuchen"), NativeActionRole.SECONDARY, onRetry,
                Modifier.testTag("noun-number-retry-save"), !busy)
        }
        if(audioFailed) Text(t("Speech is unavailable. You can keep practising. Check installed offline voices.",
            "Die Sprachausgabe ist nicht verfügbar. Du kannst weiterüben. Prüfe installierte Offline-Stimmen."))
        if(!practice) {
            Text(t("One is singular. More than one is plural. Tap the pictures to hear the words, then try saying them.",
                "Eins ist Einzahl. Mehrere sind Mehrzahl. Tippe auf die Bilder, höre die Wörter und versuche, sie zu sagen."),
                Modifier.fillMaxWidth().testTag("noun-number-intro"), style = MaterialTheme.typography.bodyLarge)
            NativeActionButton(t("Listen to the explanation", "Erklärung anhören"), NativeActionRole.SECONDARY,
                onIntroduction, Modifier.testTag("noun-number-explanation"), ready)
            NativeChoiceRows(listOf(2, 3)) { count ->
                NativeActionButton(t("Show $count", "$count zeigen"), NativeActionRole.SECONDARY, { onCount(count) },
                    Modifier.weight(1f).testTag("noun-number-count-$count").semantics { selected = pluralCount == count }, ready)
            }
            val word = NounNumberContent.word(vocabulary)
            NativeChoiceRows(listOf(1, pluralCount)) { count ->
                val group = word.group(count)
                Card(onClick = { onPhrase(group.id) }, enabled = ready,
                    modifier = Modifier.weight(1f).testTag("noun-number-model-$count").semantics { contentDescription = group.text.display[language] }) {
                    Column(Modifier.fillMaxWidth().padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(if(count == 1) t("Singular", "Einzahl") else t("Plural", "Mehrzahl"), style = MaterialTheme.typography.titleMedium)
                        NounNumberPicture(group, images[group.vocabulary])
                        Text(group.text.display[language], Modifier.fillMaxWidth().testTag("noun-number-phrase-$count"), style = MaterialTheme.typography.headlineSmall)
                    }
                }
            }
            NativeActionButton(t("Listen to both", "Beides anhören"), NativeActionRole.SECONDARY, onContrast,
                Modifier.testTag("noun-number-contrast"), ready)
            Text(word.item.example.display[language], Modifier.fillMaxWidth().testTag("noun-number-example-copy"),
                style = MaterialTheme.typography.bodyLarge)
            NativeActionButton(t("Listen to the sentence", "Satz anhören"), NativeActionRole.SECONDARY, onExample,
                Modifier.testTag("noun-number-example"), ready)
            NativeActionButton(t("Practise", "Üben"), NativeActionRole.PRIMARY, onPractice,
                Modifier.testTag("noun-number-practise"), ready)
            NativeActionButton(t("Say it first", "Erst selbst sagen"), NativeActionRole.SECONDARY, onSay,
                Modifier.testTag("noun-number-say"), ready)
            Text(t("Choose an object", "Wähle einen Gegenstand"), style = MaterialTheme.typography.titleMedium)
            NativeChoiceRows(NounNumberContent.words) { word ->
                NativeActionButton(word.item.text.display[language], NativeActionRole.SECONDARY, { onWord(word.vocabulary) },
                    Modifier.weight(1f).testTag("noun-number-word-${word.vocabulary.value}").semantics { selected = vocabulary == word.vocabulary }, ready)
            }
        } else if(state == null) Text(t("Opening your practice…", "Deine Übung wird geöffnet…"))
        else {
            NativeQuestionProgress(state.index + 1, state.plan.tasks.size, language)
            Text(state.task.question.instruction.display[language], Modifier.fillMaxWidth().testTag("noun-number-question"), style = MaterialTheme.typography.titleLarge)
            NativeActionButton(t("Listen again", "Noch einmal hören"), NativeActionRole.SECONDARY, onReplay,
                Modifier.testTag("noun-number-replay"), ready)
            if(state.current.support.hint) NativeSupportMessage(state.task.question.hint!!.display[language],
                Modifier.fillMaxWidth().testTag("noun-number-hint-copy"))
            NativeChoiceRows(state.task.question.choices) { id ->
                val group = NounNumberContent.group(id)
                Card(onClick = { state.nextAttempt?.let { onAction(SessionAction.Answer(it, id)) } },
                    enabled = ready && state.current.answer == AnswerState.UNANSWERED && state.nextAttempt != null,
                    modifier = Modifier.weight(1f).heightIn(min = 120.dp).testTag("noun-number-answer-${id.value}")
                        .semantics { contentDescription = group.text.display[language] }) {
                    Column(Modifier.fillMaxWidth().padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        NounNumberPicture(group, images[group.vocabulary])
                        if(state.current.support.hint || state.current.locked) Text(group.text.display[language], Modifier.fillMaxWidth(), style = MaterialTheme.typography.titleMedium)
                    }
                }
            }
            if(state.hintAvailable) NativeActionButton(t("Show me how", "Zeig mir, wie es geht"), NativeActionRole.SECONDARY,
                { onAction(SessionAction.Hint(state.task.id)) }, Modifier.testTag("noun-number-help"), ready)
            if(state.current.answer != AnswerState.UNANSWERED) {
                NativeSupportMessage((if(state.current.answer == AnswerState.CORRECT) state.task.question.correctFeedback else state.task.question.wrongFeedback).display[language],
                    Modifier.fillMaxWidth().testTag("noun-number-feedback"))
                if(state.current.answer == AnswerState.RETRY_AVAILABLE) NativeActionButton(t("Try again", "Noch einmal versuchen"), NativeActionRole.PRIMARY,
                    { onAction(SessionAction.Retry(AttemptId(state.task.id, state.current.attempts))) }, Modifier.testTag("noun-number-retry"), ready)
                else NativeActionButton(t("Next", "Weiter"), NativeActionRole.PRIMARY, { onAction(SessionAction.Next(state.task.id)) },
                    Modifier.testTag("noun-number-next"), ready)
            }
            NativeActionButton(t("Learn one and many", "Einzahl und Mehrzahl kennenlernen"), NativeActionRole.NAVIGATION,
                onLearn, Modifier.testTag("noun-number-learn"), ready)
        }
        NativeActionButton(t("Back home", "Zurück zum Start"), NativeActionRole.NAVIGATION, onHome,
            Modifier.testTag("noun-number-home"), !busy)
    }
}

/** All objects have equal size. Separate cells preserve exact count and whole silhouettes. */
@Composable
internal fun NounNumberPicture(group: NounNumberGroup, image: ImageBitmap?) {
    Row(Modifier.fillMaxWidth().height(100.dp).clearAndSetSemantics {},
        horizontalArrangement = Arrangement.spacedBy(4.dp), verticalAlignment = Alignment.CenterVertically) {
        repeat(3) { index ->
            Box(Modifier.weight(1f).height(100.dp)) {
                if(index < group.count && image != null) Image(image, null, Modifier.fillMaxSize())
            }
        }
    }
}
