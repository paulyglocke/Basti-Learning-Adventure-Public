package com.bellfamily.bastischool.learning.schoolstart

import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.schoolskills.SchoolActionsContent
import com.bellfamily.bastischool.learning.schoolskills.SchoolSkillsContent
import com.bellfamily.bastischool.learning.verbs.VerbContent

/** Small adult-led invitations. No observed performance or assessment meaning. */
object TogetherContent {
    val title = ContentText.plain("Try together", "Gemeinsam ausprobieren")
    data class Card(val key: String, val title: ContentText, val artwork: String, val pictureLabel: ContentText,
        val invitation: ContentText, val model: ContentText, val phrase: ContentId)
    private val bird = VerbContent.animals.getValue("parrot")
    private val sock = DressingContent.word(ContentId("clothing.sock"))
    private val bag = SchoolStartContent.word(ContentId("school.bag"))
    private val book = SchoolStartContent.word(ContentId("school.book"))
    private val tidy = SchoolActionsContent.action(ContentId("school_action.book_shelf"))
    val cards = listOf(
        Card("move", ContentText.plain("Move your way", "Bewegen, wie du magst"), bird.artwork, bird.label,
            ContentText.plain("With a grown-up, pretend your arms are wings. Choose a gentle movement that feels comfortable, sitting or standing. Take turns showing a movement. You can change it or stop whenever you like.",
                "Stellt euch mit einem Erwachsenen vor, eure Arme wären Flügel. Wählt eine sanfte Bewegung, die sich angenehm anfühlt, im Sitzen oder Stehen. Zeigt euch abwechselnd eine Bewegung. Ihr könnt sie ändern oder jederzeit aufhören."),
            ContentText.plain("I am moving slowly. You can choose your own movement.", "Ich bewege mich langsam. Du kannst deine eigene Bewegung wählen."), ContentId("school_phrase.repeat")),
        Card("dress", ContentText.plain("Try getting dressed", "Anziehen ausprobieren"), requireNotNull(sock.artwork), sock.text,
            ContentText.plain("Find a sock together. A grown-up can show one part, such as opening the top. Choose what you would like to try and ask for help whenever you want. There is no need to finish getting dressed.",
                "Sucht gemeinsam eine Socke. Ein Erwachsener kann einen Schritt zeigen, zum Beispiel die Öffnung auseinanderziehen. Wähle, was du ausprobieren möchtest, und bitte um Hilfe, wann du möchtest. Du musst dich nicht fertig anziehen."),
            DressingContent.sentence(sock.id), ContentId("school_phrase.help")),
        Card("pack", ContentText.plain("Pack something together", "Gemeinsam etwas einpacken"), requireNotNull(bag.item.artwork), bag.item.text,
            book.together, book.model, ContentId("school_phrase.understand")),
        Card("tidy", ContentText.plain("Find a place for a book", "Einen Platz für ein Buch finden"), tidy.illustrationAsset, tidy.label,
            ContentText.plain("Choose one book with a grown-up. Decide together where it belongs. You can ask where to put it, carry it together, or choose another way to help. The grown-up can show the first step.",
                "Wählt mit einem Erwachsenen ein Buch aus. Entscheidet gemeinsam, wohin es gehört. Du kannst fragen, wohin du es legen sollst, es gemeinsam tragen oder anders helfen. Der Erwachsene kann den ersten Schritt zeigen."),
            tidy.instruction, ContentId("school_phrase.where")),
        Card("turns", ContentText.plain("My turn, your turn", "Ich bin dran, du bist dran"), requireNotNull(book.item.artwork), book.item.text,
            ContentText.plain("Choose a book together. Take turns choosing a page and saying or showing something about it. A grown-up can model waiting and listening. You can point, speak, pass your turn, or ask for a break. Different ideas are welcome.",
                "Wählt gemeinsam ein Buch aus. Sucht abwechselnd eine Seite aus und erzählt oder zeigt etwas dazu. Ein Erwachsener kann Warten und Zuhören vormachen. Du kannst zeigen, sprechen, aussetzen oder um eine Pause bitten. Verschiedene Ideen sind willkommen."),
            ContentText.plain("It is your turn. You can choose a page or pass.", "Du bist dran. Du kannst eine Seite wählen oder aussetzen."), ContentId("school_phrase.break"))
    )
    val phrases get() = SchoolSkillsContent.phrases
    fun card(key: String) = cards.single { it.key == key }
    fun phrase(id: ContentId) = SchoolSkillsContent.phrase(id)
    val pause = ContentText.plain("Choose a quiet break with a grown-up. You can rest, look around, or do something else. Come back to the same idea whenever you choose, or finish for now. There is no timer.",
        "Wähle mit einem Erwachsenen eine ruhige Pause. Du kannst dich ausruhen, umschauen oder etwas anderes machen. Komm zu derselben Idee zurück, wann du möchtest, oder höre für heute auf. Es gibt keinen Zeitmesser.")
}

/** Android saved-task browsing only. No journal, score, completion or observation. */
data class TogetherState(val card: String = "move", val phrase: ContentId = TogetherContent.card(card).phrase,
    val modelRevealed: Boolean = false, val paused: Boolean = false) {
    init {
        require(TogetherContent.cards.any { it.key == card })
        require(TogetherContent.phrases.any { it.id == phrase })
    }
}

object TogetherFlow {
    const val VERSION = 1
    sealed interface Action {
        data class Card(val key: String): Action
        data class Phrase(val id: ContentId): Action
        data object Reveal: Action
        data object Hide: Action
        data object Pause: Action
        data object Resume: Action
        data object Next: Action
    }
    fun reduce(s: TogetherState, a: Action): TogetherState {
        if (s.paused) return if (a == Action.Resume) s.copy(paused = false) else s
        return when (a) {
            is Action.Card -> if (a.key == s.card || TogetherContent.cards.none { it.key == a.key }) s else TogetherState(a.key)
            is Action.Phrase -> if (TogetherContent.phrases.none { it.id == a.id } || s.phrase == a.id) s else s.copy(phrase = a.id)
            Action.Reveal -> if (s.modelRevealed) s else s.copy(modelRevealed = true)
            Action.Hide -> if (!s.modelRevealed) s else s.copy(modelRevealed = false)
            Action.Pause -> s.copy(paused = true)
            Action.Resume -> s
            Action.Next -> TogetherState(TogetherContent.cards[(TogetherContent.cards.indexOfFirst { it.key == s.card } + 1) % TogetherContent.cards.size].key)
        }
    }
    fun restore(version: Int, card: String?, phrase: String?, revealed: Boolean, paused: Boolean): TogetherState? {
        if (version != VERSION || TogetherContent.cards.none { it.key == card } || TogetherContent.phrases.none { it.id.value == phrase }) return null
        return TogetherState(requireNotNull(card), ContentId(requireNotNull(phrase)), revealed, paused)
    }
}
