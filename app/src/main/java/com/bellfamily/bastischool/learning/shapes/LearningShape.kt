package com.bellfamily.bastischool.learning.shapes

import com.bellfamily.bastischool.learning.models.ContentId
import com.bellfamily.bastischool.learning.models.ContentText

/** Canonical shapes shared by pattern extension and spatial copying. */
enum class LearningShape(val id: ContentId, val label: ContentText) {
    CIRCLE(ContentId("shape.circle"), ContentText.plain("Circle", "Kreis")),
    SQUARE(ContentId("shape.square"), ContentText.plain("Square", "Quadrat")),
    TRIANGLE(ContentId("shape.triangle"), ContentText.plain("Triangle", "Dreieck"))
}
