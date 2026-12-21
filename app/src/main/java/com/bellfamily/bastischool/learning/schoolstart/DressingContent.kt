package com.bellfamily.bastischool.learning.schoolstart

import com.bellfamily.bastischool.learning.models.ContentId
import com.bellfamily.bastischool.learning.models.ContentText
import com.bellfamily.bastischool.learning.models.VocabularyDefinition
import com.bellfamily.bastischool.learning.vocabulary.VocabularyContent

/** Adult-led, unscored dressing vocabulary. Shoe keeps its existing everyday ID/category. */
object DressingContent {
    val words = listOf(
        ContentId("clothing.sock"), ContentId("clothing.coat"), ContentId("clothing.hat"),
        ContentId("clothing.glove"), ContentId("clothing.shoe")
    )
    fun word(id: ContentId): VocabularyDefinition {
        require(id in words)
        return VocabularyContent.item(id)
    }
    fun sentence(id: ContentId): ContentText = if (id == ContentId("clothing.shoe"))
        ContentText.plain("I put on the shoe.", "Ich ziehe den Schuh an.") else word(id).example
}
