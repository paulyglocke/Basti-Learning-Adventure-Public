package com.bellfamily.bastischool.learning.grammar

import com.bellfamily.bastischool.learning.models.*

enum class NounSayPhase(val key: String) { ONE("one"), MANY("many") }

/** Unscored browsing state, saved by the shell Bundle. Revealing a model is never an answer. */
data class NounSayState(val vocabulary: ContentId = ContentId("food.banana"), val pluralCount: Int = 2,
    val phase: NounSayPhase = NounSayPhase.ONE, val revealed: Boolean = false) {
    init { require(NounNumberContent.words.any { it.vocabulary == vocabulary }); require(pluralCount in 2..3) }
    val group get() = NounNumberContent.word(vocabulary).group(if(phase == NounSayPhase.ONE) 1 else pluralCount)
    val pictureDescription: ContentText get() {
        val name = NounNumberContent.word(vocabulary).item.text
        return ContentText.plain("Picture group. Number of objects: ${group.count}. Object: ${name.display.en}.",
            "Bildergruppe. Anzahl: ${group.count}. Gegenstand: ${name.display.de}.")
    }
}

object NounSay {
    val title = ContentText.plain("Say it first", "Erst selbst sagen")
    val question = ContentText.plain(
        "What do you see? Try saying how many and what they are. You can show the words when you want.",
        "Was siehst du? Versuche, es zu sagen. Du kannst dir die Wörter zeigen lassen.")
    sealed interface Action {
        data object Reveal : Action
        data object Hide : Action
        data object Next : Action
        data class Word(val vocabulary: ContentId) : Action
        data class Count(val count: Int) : Action
    }
    fun reduce(state: NounSayState, action: Action): NounSayState = when(action) {
        Action.Reveal -> state.copy(revealed = true)
        Action.Hide -> state.copy(revealed = false)
        Action.Next -> if(state.phase == NounSayPhase.ONE) state.copy(phase = NounSayPhase.MANY, revealed = false)
            else {
                val words = NounNumberContent.words
                val index = words.indexOfFirst { it.vocabulary == state.vocabulary }
                state.copy(vocabulary = words[(index + 1) % words.size].vocabulary, phase = NounSayPhase.ONE, revealed = false)
            }
        is Action.Word -> NounSayState(action.vocabulary, state.pluralCount)
        is Action.Count -> NounSayState(state.vocabulary, action.count)
    }
}
