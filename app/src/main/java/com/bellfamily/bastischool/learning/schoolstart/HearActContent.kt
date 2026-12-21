package com.bellfamily.bastischool.learning.schoolstart

import com.bellfamily.bastischool.learning.models.ContentId
import com.bellfamily.bastischool.learning.models.ContentText
import com.bellfamily.bastischool.learning.schoolskills.SchoolActionsContent

/** Unscored real-world companion prompts grounded in existing classroom directions. */
object HearActContent {
    data class Companion(val action: SchoolActionsContent.Action, val adultPrompt: ContentText)

    val companions = listOf(
        Companion(action("book_desk"), ContentText.plain(
            "With a grown-up, find a book and a desk. Try putting the book on the desk together.",
            "Sucht gemeinsam mit einem Erwachsenen ein Buch und einen Tisch. Legt das Buch zusammen auf den Tisch.")),
        Companion(action("pencil_cup"), ContentText.plain(
            "With a grown-up, find a pencil and a cup. Try putting the pencil in the cup together.",
            "Sucht gemeinsam mit einem Erwachsenen einen Bleistift und einen Becher. Steckt den Bleistift zusammen in den Becher.")),
        Companion(action("paper_teacher"), ContentText.plain(
            "With a grown-up, find a sheet of paper. You can hand it to the grown-up together.",
            "Sucht gemeinsam mit einem Erwachsenen ein Blatt Papier. Du kannst es dem Erwachsenen zusammen geben.")),
        Companion(action("bag_under_table"), ContentText.plain(
            "With a grown-up, find a bag and a table. Try putting the bag under the table together.",
            "Sucht gemeinsam mit einem Erwachsenen eine Tasche und einen Tisch. Legt die Tasche zusammen unter den Tisch.")),
        Companion(action("book_shelf"), ContentText.plain(
            "With a grown-up, find a book and a shelf. Try putting the book on the shelf together.",
            "Sucht gemeinsam mit einem Erwachsenen ein Buch und ein Regal. Stellt das Buch zusammen ins Regal."))
    )

    val ids: List<ContentId> = companions.map { it.action.id }
    fun companion(id: ContentId): Companion = companions.single { it.action.id == id }

    private fun action(key: String) = SchoolActionsContent.action(ContentId("school_action.$key"))
}
