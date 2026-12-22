package com.bellfamily.bastischool.ui.common

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.bellfamily.bastischool.learning.models.ContentLanguage

/** An invitation and a separate listening control, shared by adult-led activities. */
@Composable
fun CompanionCard(prompt: String, language: ContentLanguage, onListen: () -> Unit, modifier: Modifier = Modifier,
    enabled: Boolean = true, promptTag: String = "companion-prompt", listenTag: String = "companion-listen") {
    Column(modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(prompt, Modifier.fillMaxWidth().testTag(promptTag), style = MaterialTheme.typography.titleMedium)
        NativeActionButton(if (language == ContentLanguage.GERMAN) "Noch einmal anhören" else "Listen again",
            NativeActionRole.SECONDARY, onListen, Modifier.testTag(listenTag), enabled)
    }
}
