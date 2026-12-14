package com.bellfamily.bastischool.ui.options

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.bellfamily.bastischool.ui.common.*
import com.bellfamily.bastischool.ui.design.*

/** Presentation only. The existing shell owns preferences, synchronization, reset and Back. */
@Composable
internal fun NativeOptions(language: String, audioMode: String, round: Int, numberMax: Int,
    padding: PaddingValues, audioStatus: String, largerSupportText: Boolean,
    onLargerSupportText: (Boolean) -> Unit, onLanguage: (String) -> Unit,
    onAudioMode: (String) -> Unit, onRound: (Int) -> Unit, onNumberMax: (Int) -> Unit,
    onResetTutorials: () -> Unit) {
    fun t(en: String, de: String) = if (language == "de") de else en
    BastiDesignTheme {
        Surface(Modifier.fillMaxSize().padding(padding), color = BastiPalette.background) {
            Column(Modifier.fillMaxSize().testTag("options-screen").verticalScroll(rememberScrollState())
                .padding(BastiSpacing.medium), verticalArrangement = Arrangement.spacedBy(BastiSpacing.medium),
                horizontalAlignment = Alignment.CenterHorizontally) {
                Column(Modifier.widthIn(max = 760.dp).fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(BastiSpacing.medium)) {
                    BastiSectionHeading(t("Options", "Optionen"))
                    Text(t("Changes save automatically. Use Back to return.",
                        "Änderungen werden automatisch gespeichert. Mit Zurück kommst du wieder zurück."),
                        Modifier.fillMaxWidth(), style = BastiTypography.parentInformation)
                    OptionsSection(t("Language", "Sprache"), "language") {
                        Column(Modifier.selectableGroup(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            // Preserve the established bilingual labels used throughout the existing routes.
                            OptionsChoice("🇬🇧 English", language == "en", { onLanguage("en") }, "options-language-en")
                            OptionsChoice("🇩🇪 Deutsch", language == "de", { onLanguage("de") }, "options-language-de")
                        }
                    }
                    OptionsSection(t("Audio guidance", "Audio-Hilfe"), "audio") {
                        if (audioStatus != "ready") Text(t(
                            "Speech: Check installed offline English and German voices in device settings. Restart the app after changes.",
                            "Sprachausgabe: Bitte installierte Offline-Stimmen für Englisch und Deutsch in den Geräte-Einstellungen prüfen. Nach Änderungen die App neu starten."),
                            Modifier.fillMaxWidth().testTag("options-voice-guidance"), style = BastiTypography.parentInformation)
                        Column(Modifier.selectableGroup(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("all" to t("Read everything", "Alles vorlesen"),
                                "questions" to t("Questions and instructions only", "Nur Fragen und Anweisungen"),
                                "off" to t("Sound off", "Ton aus")).forEach { (mode, label) ->
                                OptionsChoice(label, audioMode == mode, { onAudioMode(mode) }, "options-audio-$mode")
                            }
                        }
                    }
                    OptionsSection(t("Reading support", "Lesehilfe"), "support") {
                        SupportTextSetting(language, largerSupportText, onLargerSupportText)
                    }
                    OptionsSection(t("Questions per round", "Fragen pro Runde"), "round") {
                        Row(Modifier.fillMaxWidth().selectableGroup(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf(5, 10).forEach { count ->
                                OptionsChoice(count.toString(), round == count, { onRound(count) },
                                    "options-round-$count", Modifier.weight(1f))
                            }
                        }
                        Text(t("Some activities have their own fixed length.", "Einige Aktivitäten haben eine eigene feste Länge."),
                            Modifier.fillMaxWidth(), style = BastiTypography.parentInformation)
                    }
                    OptionsSection(t("Number level", "Zahlen-Level"), "numbers") {
                        Column(Modifier.selectableGroup(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf(10, 20, 50, 100).forEach { max ->
                                OptionsChoice(max.toString(), numberMax == max, { onNumberMax(max) }, "options-number-$max")
                            }
                        }
                        Text(t("Current maximum: $numberMax", "Aktuelles Maximum: $numberMax"), Modifier.fillMaxWidth(), style = BastiTypography.answer)
                        Text(t("Applies to Numbers and number questions in Mixed Adventure. Other activities use their own number ranges.",
                            "Gilt für Zahlen und Zahlenfragen im Gemischten Abenteuer. Andere Aktivitäten haben eigene Zahlenbereiche."),
                            Modifier.fillMaxWidth(), style = BastiTypography.parentInformation)
                    }
                    OptionsSection(t("Activity introductions", "Einführungen"), "introductions") {
                        Text(t("Offer introductions again in activities that support them. This does not start speech here or erase saved work.",
                            "Einführungen in den entsprechenden Aktivitäten wieder anbieten. Hier startet keine Sprachausgabe. Gespeicherte Aufgaben bleiben erhalten."),
                            Modifier.fillMaxWidth(), style = BastiTypography.parentInformation)
                        NativeActionButton(t("Reset activity introductions", "Einführungen zurücksetzen"), NativeActionRole.SECONDARY,
                            onResetTutorials, Modifier.fillMaxWidth().testTag("options-reset-introductions"))
                    }
                }
            }
        }
    }
}

@Composable
private fun OptionsSection(title: String, tag: String, content: @Composable ColumnScope.() -> Unit) {
    Surface(Modifier.fillMaxWidth().testTag("options-section-$tag"), shape = BastiShapes.card,
        color = BastiPalette.surface, border = BorderStroke(1.dp, BastiPalette.outline)) {
        Column(Modifier.padding(BastiSpacing.medium), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(title, Modifier.fillMaxWidth().semantics { heading() }, style = BastiTypography.answer)
            content()
        }
    }
}

@Composable
private fun OptionsChoice(label: String, selected: Boolean, onSelect: () -> Unit, tag: String,
    modifier: Modifier = Modifier) {
    Surface(modifier.fillMaxWidth().heightIn(min = BastiSpacing.minimumTarget).testTag(tag)
        .selectable(selected, role = Role.RadioButton, onClick = onSelect),
        shape = BastiShapes.control,
        color = if (selected) BastiPalette.secondaryContainer else BastiPalette.surface,
        border = BorderStroke(if (selected) 2.dp else 1.dp, if (selected) BastiPalette.primary else BastiPalette.outline)) {
        Row(Modifier.padding(horizontal = 12.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            RadioButton(selected, onClick = null)
            Text(label, Modifier.weight(1f), style = BastiTypography.action)
        }
    }
}
