package com.bellfamily.bastischool.ui.common

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.bellfamily.bastischool.learning.models.ContentLanguage
import com.bellfamily.bastischool.learning.models.ContentText
import com.bellfamily.bastischool.ui.home.homeAsset

/** A passive before/after example, separate from the child's editable construction. */
@Composable
internal fun NativeConstructionExample(language: ContentLanguage, starting: Int, added: Int,
    capacity: Int, dinosaurs: Boolean, explanation: ContentText, modifier: Modifier = Modifier) {
    val german = language == ContentLanguage.GERMAN
    fun t(en: String, de: String) = if (german) de else en
    Surface(modifier.fillMaxWidth(), shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surfaceVariant) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(t("Example", "Beispiel"), Modifier.semantics { heading() }, style = MaterialTheme.typography.titleLarge)
            NativeSupportMessage(explanation.display[language],
                Modifier.fillMaxWidth().testTag("construction-example-copy"))
            listOf(false, true).forEach { after ->
                val count = starting + if (after) added else 0
                val label = if (!after) t("Start", "Am Anfang")
                    else if (added < 0) t("After taking one away", "Nach dem Wegnehmen")
                    else t("After adding", "Nach dem Dazulegen")
                val noun = if (dinosaurs) t(if(count == 1) "dinosaur" else "dinosaurs", "Dinosaurier")
                    else t(if(count == 1) "egg" else "eggs", if(count == 1) "Ei" else "Eier")
                Column(Modifier.fillMaxWidth().testTag(if (after) "construction-example-after" else "construction-example-before")
                    .clearAndSetSemantics { contentDescription = "$label: $count $noun" },
                    verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("$label: $count", style = MaterialTheme.typography.bodyLarge)
                    (0 until capacity).toList().chunked(5).forEach { row ->
                        Row(Modifier.widthIn(max = 400.dp).fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            row.forEach { slot ->
                                val occupied = slot < count
                                Surface(Modifier.weight(1f).aspectRatio(1f),
                                    shape = MaterialTheme.shapes.small, color = Color(0xFFEAF4F0),
                                    border = BorderStroke(1.dp, Color(0xFF568C82))) {
                                    Box(Modifier.fillMaxSize().padding(4.dp), contentAlignment = Alignment.Center) {
                                        if (occupied && dinosaurs) Image(homeAsset("Animals/canonical/dinosaur.png"), null,
                                            Modifier.fillMaxSize())
                                        else if (occupied) Canvas(Modifier.fillMaxSize()) {
                                            val fixed = slot < starting
                                            val color = if (fixed) Color(0xFFAD8046) else Color(0xFF48786E)
                                            val position = Offset(size.width * .18f, size.height * .08f)
                                            val eggSize = Size(size.width * .64f, size.height * .8f)
                                            drawOval(if (fixed) Color(0xFFF4D69A) else Color(0xFFB8DDD0), position, eggSize)
                                            drawOval(color, position, eggSize, style = Stroke(2.dp.toPx()))
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
