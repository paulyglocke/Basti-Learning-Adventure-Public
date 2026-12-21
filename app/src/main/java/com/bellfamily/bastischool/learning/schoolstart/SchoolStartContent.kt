package com.bellfamily.bastischool.learning.schoolstart

import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.vocabulary.VocabularyContent

/** Context-specific language references the canonical meanings and artwork. No assessment bank. */
object SchoolStartContent {
    const val PACK = "school-bag"
    val title = ContentText.plain("Getting Ready for School", "Mein Schulstart")
    val bagTitle = ContentText.plain("My school bag", "Mein Rucksack")
    data class Word(val id: ContentId, val model: ContentText, val together: ContentText) {
        val item get() = VocabularyContent.item(id)
    }
    val words: List<Word> = java.util.Collections.unmodifiableList(listOf(
        Word(ContentId("school.bag"), ContentText.plain("This is my backpack.", "Das ist mein Rucksack."),
            ContentText.plain("Find a backpack together. Try opening and closing it. You can ask for help.",
                "Sucht gemeinsam einen Rucksack. Versuche, ihn zu öffnen und zu schließen. Du kannst um Hilfe bitten.")),
        Word(ContentId("school.book"), ContentText.plain("I take a book with me.", "Ich nehme ein Buch mit."),
            ContentText.plain("Find a book together. Try putting it into a backpack. Tell each other what you are taking.",
                "Sucht gemeinsam ein Buch. Versuche, es in einen Rucksack zu legen. Erzählt euch, was ihr mitnehmt.")),
        Word(ContentId("school.pencil"), ContentText.plain("I take a pencil with me.", "Ich nehme einen Bleistift mit."),
            ContentText.plain("Find a pencil together. Try putting it in a pencil case. You can ask for help.",
                "Sucht gemeinsam einen Bleistift. Versuche, ihn in ein Mäppchen zu legen. Du kannst um Hilfe bitten.")),
        Word(ContentId("school.paper"), ContentText.plain("I take a sheet of paper with me.", "Ich nehme ein Blatt Papier mit."),
            ContentText.plain("Find a sheet of paper together. Draw something you would like to take to school and talk about it.",
                "Sucht gemeinsam ein Blatt Papier. Male etwas, das du zur Schule mitnehmen möchtest, und erzähle davon."))
    ))
    fun word(id: ContentId) = words.single { it.id == id }
    val sayPrompt = ContentText.plain("What would you like to take with you? Try saying a sentence. You can show the words or move on whenever you like.",
        "Was möchtest du mitnehmen? Versuche, einen Satz zu sagen. Du kannst dir die Wörter zeigen lassen oder einfach weitergehen.")
    fun instruction(state: SchoolStartState): ContentText = when(state.stage) {
        SchoolStartStage.LISTEN -> word(state.word).item.text
        SchoolStartStage.SAY -> sayPrompt
        SchoolStartStage.TOGETHER -> word(state.word).together
    }
}
