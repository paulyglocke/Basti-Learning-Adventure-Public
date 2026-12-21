package com.bellfamily.bastischool.ui.soundplay

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.bellfamily.bastischool.learning.models.ContentLanguage
import com.bellfamily.bastischool.learning.models.ContentId
import com.bellfamily.bastischool.learning.soundplay.GermanSoundPlayContent
import com.bellfamily.bastischool.ui.common.*

@Composable
fun GermanSoundPlayScreen(
    selected: ContentId,
    language: ContentLanguage,
    soundOn: Boolean,
    audioFailed: Boolean,
    onSelect: (ContentId) -> Unit,
    onListen: (ContentId) -> Unit,
    onHub: () -> Unit,
    modifier: Modifier = Modifier
) {
    val word = GermanSoundPlayContent.word(selected)
    val de = language == ContentLanguage.GERMAN
    Column(modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)
        .testTag("german-sound-play"), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        NativeActivityTitle(GermanSoundPlayContent.title(language))
        Text(GermanSoundPlayContent.instruction(language), style = MaterialTheme.typography.bodyLarge)
        word.vocabulary.artwork?.let { art ->
            BundledArtwork(art, Modifier.fillMaxWidth().height(170.dp)
                .semantics { contentDescription = "${word.german}, ${word.vocabulary.text.display.en}" })
        }
        Text(word.german, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold,
            modifier = Modifier.testTag("sound-play-word"))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
            word.syllables.forEachIndexed { index, syllable ->
                Surface(color = MaterialTheme.colorScheme.secondaryContainer, shape = MaterialTheme.shapes.medium) {
                    Text(syllable, modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                        style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
                }
                if (index < word.syllables.lastIndex) Text("·", style = MaterialTheme.typography.titleLarge)
            }
        }
        Text(GermanSoundPlayContent.help(language), style = MaterialTheme.typography.bodyMedium)
        when {
            !soundOn -> Text(GermanSoundPlayContent.soundOff(language), modifier = Modifier.testTag("sound-play-offline-help"))
            audioFailed -> Text(GermanSoundPlayContent.soundUnavailable(language), modifier = Modifier.testTag("sound-play-audio-help"))
        }
        NativeActionButton(GermanSoundPlayContent.listen(language), NativeActionRole.PRIMARY,
            { onListen(selected) }, Modifier.testTag("sound-play-listen"), enabled = soundOn)
        Text(if (de) "Wähle ein anderes Wort zum Entdecken." else "Choose another word to explore.",
            style = MaterialTheme.typography.titleMedium)
        GermanSoundPlayContent.words.forEach { option ->
            val label = "${option.german} · ${option.vocabulary.text.display.en}"
            NativeActionButton(label, if (option.vocabularyId == selected) NativeActionRole.SECONDARY else NativeActionRole.NAVIGATION,
                { onSelect(option.vocabularyId) }, Modifier.testTag("sound-word-${option.vocabularyId.value}"))
        }
        NativeActionButton(if (de) "Zurück zur Schulvorbereitung" else "Back to school start",
            NativeActionRole.NAVIGATION, onHub, Modifier.testTag("sound-play-hub"))
    }
}
