package com.bellfamily.bastischool.ui.dressing

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.bellfamily.bastischool.learning.models.ContentId
import com.bellfamily.bastischool.learning.models.ContentLanguage
import com.bellfamily.bastischool.learning.schoolstart.DressingContent
import com.bellfamily.bastischool.ui.common.*

@Composable
fun DressingScreen(
    selected: ContentId,
    language: ContentLanguage,
    soundOn: Boolean,
    audioFailed: Boolean,
    onSelect: (ContentId) -> Unit,
    onListen: (ContentId) -> Unit,
    onHub: () -> Unit,
    modifier: Modifier = Modifier
) {
    val item = DressingContent.word(selected)
    val sentence = DressingContent.sentence(selected)
    val de = language == ContentLanguage.GERMAN
    Column(modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)
        .testTag("school-dressing"), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        NativeActivityTitle(if (de) "Anziehen und Kleidung" else "Getting dressed")
        Text(if (de) "Entdeckt Kleidungsstücke. Ihr könnt die Wörter zusammen sagen oder die Sachen gemeinsam anziehen."
            else "Explore clothing words. Say them together or try the clothes with an adult.",
            style = MaterialTheme.typography.bodyLarge)
        item.artwork?.let { art ->
            BundledArtwork(art, Modifier.fillMaxWidth().height(220.dp)
                .semantics { contentDescription = "${item.text.display[language]}, ${sentence.display[language]}" })
        }
        Text(item.text.display[language], style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold, modifier = Modifier.testTag("dressing-word"))
        Text(sentence.display[language], style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.testTag("dressing-sentence"))
        NativeActionButton(if (de) "Satz hören" else "Hear the sentence", NativeActionRole.PRIMARY,
            { onListen(selected) }, Modifier.testTag("dressing-listen"), enabled = soundOn)
        if (!soundOn) Text(if (de) "Ton ist ausgeschaltet. Ihr könnt den Satz gemeinsam lesen oder sagen."
            else "Sound is off. You can read or say the sentence together.", modifier = Modifier.testTag("dressing-sound-off"))
        else if (audioFailed) Text(if (de) "Die Sprachausgabe ist gerade nicht verfügbar. Ihr könnt den Satz gemeinsam sagen."
            else "Speech is unavailable right now. You can say the sentence together.", modifier = Modifier.testTag("dressing-audio-unavailable"))
        Text(if (de) "Ihr entscheidet, was ihr ausprobieren möchtet. Es gibt keine Punkte."
            else "You choose what to try. There are no scores.", style = MaterialTheme.typography.bodyMedium)
        Text(if (de) "Wähle ein Kleidungsstück." else "Choose a clothing item.", style = MaterialTheme.typography.titleMedium)
        DressingContent.words.forEach { id ->
            val choice = DressingContent.word(id)
            NativeActionButton(choice.text.display[language],
                if (id == selected) NativeActionRole.SECONDARY else NativeActionRole.NAVIGATION,
                { onSelect(id) }, Modifier.testTag("dressing-choice-${id.value}"))
        }
        NativeActionButton(if (de) "Zurück zur Schulvorbereitung" else "Back to school start",
            NativeActionRole.NAVIGATION, onHub, Modifier.testTag("dressing-hub"))
    }
}
