package com.bellfamily.bastischool.ui.spatialcopy

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.*
import androidx.compose.ui.unit.dp
import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.spatialcopy.*
import com.bellfamily.bastischool.ui.common.*

@Composable
fun SpatialCopyScreen(vm: SpatialCopyViewModel, language: ContentLanguage, onHub: () -> Unit, onHome: () -> Unit,
    modifier: Modifier = Modifier, onPop: (String) -> Unit = {}, onStopSound: () -> Unit = {}) {
    SpatialCopyContent(vm.state, language, vm.busy, vm.saveFailed, vm.audioFailed,
        { expected, action -> onStopSound(); vm.action(expected, action) },
        { onStopSound(); vm.again() }, vm::retrySave, onHub, modifier, onPop, onHome)
}

@Composable
internal fun SpatialCopyContent(state: SpatialCopy.State?, language: ContentLanguage, busy: Boolean, saveFailed: Boolean,
    audioFailed: Boolean, onAction: (SpatialCopy.State, SpatialCopy.Action) -> Unit,
    onAgain: () -> Unit, onRetry: () -> Unit, onHub: () -> Unit, modifier: Modifier = Modifier,
    onPop: (String) -> Unit = {}, onHome: () -> Unit = onHub) {
    val de = language == ContentLanguage.GERMAN
    fun t(en: String, german: String) = if (de) german else en
    val ready = state != null && state.language == language && !busy && !saveFailed
    fun act(action: SpatialCopy.Action) { state?.let { onAction(it, action) } }
    if (state?.completed == true) {
        NativeCompletionScreen(state.id.value, language, SpatialCopy.complete.display[language], ready, "spatial-copy-",
            { act(SpatialCopy.Action.Replay) }, onAgain, onHome, onPop, modifier, saveFailed, onRetry, audioFailed,
            moreActions = {
                NativeActionButton(t("Back to School Start", "Zurück zu Mein Schulstart"), NativeActionRole.NAVIGATION,
                    onHub, Modifier.testTag("spatial-copy-hub"))
            })
        return
    }
    // Both boards remain together, at the same scale. The full page scrolls on short screens.
    key(state?.id, state?.index) {
        Column(modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(12.dp).testTag("spatial-copy-game"),
            verticalArrangement = Arrangement.spacedBy(12.dp)) {
            NativeActivityTitle(SpatialCopy.title.display[language])
            if (state == null) Text(t("Opening your shapes…", "Deine Formen werden geöffnet…")) else {
                NativeQuestionProgress(state.index + 1, state.tasks.size, language)
                Text(SpatialCopy.question.display[language], Modifier.fillMaxWidth().testTag("spatial-copy-prompt"), style = MaterialTheme.typography.titleLarge)
                NativeActionButton(t("Listen again", "Noch einmal hören"), NativeActionRole.SECONDARY,
                    { act(SpatialCopy.Action.Replay) }, Modifier.testTag("spatial-copy-replay"), ready)
                Column(Modifier.widthIn(max = 720.dp).fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    // A shared heading row keeps the grids aligned when one translated label wraps.
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(t("Model", "Vorlage"), Modifier.weight(1f).semantics { heading() }, style = MaterialTheme.typography.titleMedium)
                        Text(t("Your board", "Dein Brett"), Modifier.weight(1f).semantics { heading() }, style = MaterialTheme.typography.titleMedium)
                    }
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        CopyBoard(state.task.target, state, language, source = true, ready = false, onCell = {}, modifier = Modifier.weight(1f))
                        CopyBoard(state.current.board, state, language, source = false, ready = ready && !state.solved,
                            onCell = { act(SpatialCopy.Action.Cell(it)) }, modifier = Modifier.weight(1f))
                    }
                }
                if (!state.solved) {
                    Text(t("Choose a shape, then tap a space on your board.", "Wähle eine Form und tippe auf ein Feld auf deinem Brett."))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        SpatialCopy.shapes.forEach { id ->
                            val label = SpatialCopy.shape(id).label.display[language]
                            Surface(onClick = { act(SpatialCopy.Action.Select(id)) }, enabled = ready,
                                modifier = Modifier.weight(1f).testTag("spatial-copy-select-${id.value.substringAfter('.')}")
                                    .semantics { contentDescription = label; selected = state.selected == id },
                                shape = RoundedCornerShape(12.dp), color = Color(0xFFFFF8EA),
                                border = BorderStroke(if (state.selected == id) 3.dp else 1.dp, Color(0xFF284D62))) {
                                Column(Modifier.padding(8.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                                    ShapePicture(SpatialCopy.shape(id), Modifier.size(48.dp))
                                    Text(label, Modifier.clearAndSetSemantics {})
                                }
                            }
                        }
                    }
                    Text(state.selected?.let { t("Selected: ", "Gewählt: ") + SpatialCopy.shape(it).label.display[language] }
                        ?: t("Choose any shape to begin.", "Wähle eine Form aus."), Modifier.testTag("spatial-copy-selection"))
                    Text(t("The model uses ${state.task.count} shapes. Leave the other spaces empty.",
                        "In der Vorlage liegen ${state.task.count} Formen. Lass die anderen Felder frei."))
                    NativeActionButton(t("Remove selected shape", "Gewählte Form entfernen"), NativeActionRole.SECONDARY,
                        { act(SpatialCopy.Action.Remove) }, Modifier.testTag("spatial-copy-remove"), ready && state.selected != null && state.selected in state.current.board)
                    NativeActionButton(t("Undo last move", "Letzten Schritt rückgängig machen"), NativeActionRole.SECONDARY,
                        { act(SpatialCopy.Action.Undo) }, Modifier.testTag("spatial-copy-undo"), ready && state.undo.isNotEmpty())
                    NativeActionButton(t("Check", "Prüfen"), NativeActionRole.PRIMARY,
                        { act(SpatialCopy.Action.Check) }, Modifier.testTag("spatial-copy-check"), ready && state.canCheck)
                    NativeActionButton(t("Help", "Hilfe"), NativeActionRole.SECONDARY,
                        { act(SpatialCopy.Action.Help) }, Modifier.testTag("spatial-copy-help"), ready)
                }
                if (state.helpShown) NativeSupportMessage(SpatialCopy.hint.display[language], Modifier.testTag("spatial-copy-hint"))
                if (state.solved || state.needsCorrection) NativeSupportMessage(SpatialCopy.feedback(state).display[language], Modifier.testTag("spatial-copy-feedback"))
                if (state.solved) NativeActionButton(t("Next", "Weiter"), NativeActionRole.PRIMARY,
                    { act(SpatialCopy.Action.Next) }, Modifier.testTag("spatial-copy-next"), ready)
                NativeActionButton(t("Try with paper or blocks", "Mit Papier oder Bausteinen ausprobieren"), NativeActionRole.SECONDARY,
                    { act(SpatialCopy.Action.Companion) }, Modifier.testTag("spatial-copy-companion"), ready)
                if (state.companionShown) NativeSupportMessage(SpatialCopy.companion.display[language], Modifier.testTag("spatial-copy-companion-text"))
            }
            if (saveFailed) {
                NativeSupportMessage(t("Your saved board is kept. Please try again.", "Dein gespeichertes Brett bleibt erhalten. Versuche es erneut."))
                NativeActionButton(t("Try again", "Erneut versuchen"), NativeActionRole.SECONDARY, onRetry,
                    Modifier.testTag("spatial-copy-retry"), !busy)
            }
            if (audioFailed) Text(t("Speech is unavailable. You can compare the boards together. Check installed offline voices.",
                "Die Sprachausgabe ist nicht verfügbar. Ihr könnt die Bretter gemeinsam vergleichen. Prüfe installierte Offline-Stimmen."))
            NativeActionButton(t("Back to School Start", "Zurück zu Mein Schulstart"), NativeActionRole.NAVIGATION, onHub,
                Modifier.testTag("spatial-copy-hub"))
        }
    }
}

@Composable
private fun CopyBoard(board: List<ContentId?>, state: SpatialCopy.State, language: ContentLanguage, source: Boolean,
    ready: Boolean, onCell: (Int) -> Unit, modifier: Modifier) {
    val de = language == ContentLanguage.GERMAN
    val prefix = if (source) "source" else "work"
    val title = if (source) { if (de) "Vorlage" else "Model" } else { if (de) "Dein Brett" else "Your board" }
    Column(modifier.testTag("spatial-copy-$prefix"), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        repeat(2) { row ->
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                repeat(2) { col ->
                    val index = row * 2 + col
                    val id = board[index]
                    val label = "$title. ${SpatialCopy.position(index).display[language]}. " +
                        (id?.let { SpatialCopy.shape(it).label.display[language] } ?: if (de) "Leer" else "Empty")
                    val selectedShape = !source && id != null && id == state.selected
                    val cellModifier = Modifier.weight(1f).height(64.dp).testTag("spatial-copy-$prefix-$index")
                    val colour = Color(0xFFFFF8EA)
                    val border = BorderStroke(if (selectedShape) 3.dp else 1.dp, Color(0xFF284D62))
                    val picture: @Composable () -> Unit = {
                        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            if (id != null) ShapePicture(SpatialCopy.shape(id), Modifier.size(48.dp))
                        }
                    }
                    if (source) Surface(modifier = cellModifier.semantics { contentDescription = label }, color = colour,
                        shape = RoundedCornerShape(10.dp), border = border, content = picture)
                    else Surface(onClick = { onCell(index) }, enabled = ready,
                        modifier = cellModifier.semantics { contentDescription = label; selected = selectedShape }, color = colour,
                        shape = RoundedCornerShape(10.dp), border = border, content = picture)
                }
            }
        }
    }
}
