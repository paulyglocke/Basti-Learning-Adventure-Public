package com.bellfamily.bastischool.ui.common

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.unit.dp
import com.bellfamily.bastischool.learning.shapes.LearningShape

/** Passive picture. The containing control supplies its position and shape label. */
@Composable
fun ShapePicture(shape: LearningShape, modifier: Modifier = Modifier) {
    Canvas(modifier.clearAndSetSemantics {}) {
        val side = minOf(size.width, size.height) * .72f
        val left = (size.width - side) / 2
        val top = (size.height - side) / 2
        val fill = Color(0xFF5E9AB4)
        val ink = Color(0xFF284D62)
        val stroke = Stroke(2.dp.toPx())
        when (shape) {
            LearningShape.CIRCLE -> {
                drawCircle(fill, side / 2, center)
                drawCircle(ink, side / 2, center, style = stroke)
            }
            LearningShape.SQUARE -> {
                drawRect(fill, Offset(left, top), Size(side, side))
                drawRect(ink, Offset(left, top), Size(side, side), style = stroke)
            }
            LearningShape.TRIANGLE -> {
                val path = Path().apply {
                    moveTo(size.width / 2, top); lineTo(left + side, top + side)
                    lineTo(left, top + side); close()
                }
                drawPath(path, fill); drawPath(path, ink, style = stroke)
            }
        }
    }
}
