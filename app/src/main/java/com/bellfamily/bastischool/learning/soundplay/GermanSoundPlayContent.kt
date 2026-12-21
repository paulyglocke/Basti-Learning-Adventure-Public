package com.bellfamily.bastischool.learning.soundplay

import com.bellfamily.bastischool.learning.models.ContentId
import com.bellfamily.bastischool.learning.models.ContentLanguage
import com.bellfamily.bastischool.learning.vocabulary.VocabularyContent
import com.bellfamily.bastischool.learning.models.VocabularyDefinition

/** Explicit German syllable models; never inferred from spelling at runtime. */
data class GermanSoundWord(
    val vocabularyId: ContentId,
    val german: String,
    val syllables: List<String>
) {
    val vocabulary: VocabularyDefinition get() = VocabularyContent.item(vocabularyId)
    init {
        require(german.isNotBlank() && syllables.isNotEmpty())
        require(syllables.joinToString("").equals(german, ignoreCase = true))
    }
}

object GermanSoundPlayContent {
    val words = listOf(
        GermanSoundWord(ContentId("school.book"), "Buch", listOf("Buch")),
        GermanSoundWord(ContentId("food.apple"), "Apfel", listOf("Ap", "fel")),
        GermanSoundWord(ContentId("food.banana"), "Banane", listOf("Ba", "na", "ne")),
        GermanSoundWord(ContentId("school.pencil"), "Bleistift", listOf("Blei", "stift")),
        GermanSoundWord(ContentId("school.bag"), "Rucksack", listOf("Ruck", "sack")),
        GermanSoundWord(ContentId("clothing.shoe"), "Schuh", listOf("Schuh"))
    )

    fun word(id: ContentId): GermanSoundWord = words.firstOrNull { it.vocabularyId == id }
        ?: throw IllegalArgumentException("Unknown German sound-play word")

    fun title(language: ContentLanguage) = if (language == ContentLanguage.GERMAN) "Wörter klatschen" else "Clap the Word"
    fun instruction(language: ContentLanguage) = if (language == ContentLanguage.GERMAN)
        "Höre das deutsche Wort. Klatscht die Silben gemeinsam." else "Hear the German word. Clap its syllables together."
    fun help(language: ContentLanguage) = if (language == ContentLanguage.GERMAN)
        "Ihr könnt das Wort gemeinsam sagen oder klatschen. Es gibt keine Punkte." else "Say or clap the word together. There are no scores."
    fun soundOff(language: ContentLanguage) = if (language == ContentLanguage.GERMAN)
        "Ton ist ausgeschaltet. Ein Erwachsener kann das Wort sagen und gemeinsam mit dir klatschen." else
        "Sound is off. An adult can say the word and clap it with you."
    fun soundUnavailable(language: ContentLanguage) = if (language == ContentLanguage.GERMAN)
        "Deutsche Sprachausgabe ist auf diesem Gerät nicht verfügbar. Ein Erwachsener kann das Wort sagen und mit dir klatschen." else
        "German speech is unavailable on this device. An adult can say the word and clap it with you."
    fun listen(language: ContentLanguage) = if (language == ContentLanguage.GERMAN) "Wort hören" else "Hear the word"
}
