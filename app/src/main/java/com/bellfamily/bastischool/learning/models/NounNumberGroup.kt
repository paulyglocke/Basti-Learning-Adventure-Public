package com.bellfamily.bastischool.learning.models

/** Count phrase with an explicit reference to a canonical everyday vocabulary item. */
data class NounNumberGroup(override val id: ContentId, val vocabulary: ContentId, val count: Int,
    override val text: ContentText) : ContentDefinition {
    init { require(count in 1..3); require(id.value.startsWith("noun_number.")) }
}
