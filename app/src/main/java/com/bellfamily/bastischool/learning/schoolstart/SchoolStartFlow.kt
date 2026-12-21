package com.bellfamily.bastischool.learning.schoolstart

import com.bellfamily.bastischool.learning.models.*

enum class SchoolStartStage(val key: String, val title: ContentText) {
    LISTEN("listen", ContentText.plain("Listen", "Anhören")),
    SAY("say", ContentText.plain("Try saying", "Selbst sagen")),
    TOGETHER("together", ContentText.plain("Do together", "Gemeinsam machen"))
}

/** Bounded unscored state saved only in the Android task Bundle. */
data class SchoolStartState(val pack: String = SchoolStartContent.PACK,
    val word: ContentId = ContentId("school.bag"), val stage: SchoolStartStage = SchoolStartStage.LISTEN,
    val revealed: Boolean = false) {
    init {
        require(pack == SchoolStartContent.PACK)
        require(SchoolStartContent.words.any { it.id == word })
        require(!revealed || stage == SchoolStartStage.SAY)
    }
}

object SchoolStartFlow {
    const val VERSION = 1
    sealed interface Action {
        data class Word(val id: ContentId) : Action
        data class Stage(val stage: SchoolStartStage) : Action
        data object Reveal : Action
        data object Hide : Action
        data object Next : Action
    }
    fun reduce(state: SchoolStartState, action: Action): SchoolStartState = when(action) {
        is Action.Word -> state.copy(word=action.id, revealed=false)
        is Action.Stage -> state.copy(stage=action.stage, revealed=false)
        Action.Reveal -> if(state.stage == SchoolStartStage.SAY) state.copy(revealed=true) else state
        Action.Hide -> state.copy(revealed=false)
        Action.Next -> state.copy(stage=when(state.stage) {
            SchoolStartStage.LISTEN -> SchoolStartStage.SAY
            SchoolStartStage.SAY -> SchoolStartStage.TOGETHER
            SchoolStartStage.TOGETHER -> SchoolStartStage.LISTEN
        }, revealed=false)
    }
    fun restore(version: Int, pack: String?, word: String?, stage: String?, revealed: Boolean): SchoolStartState? {
        if(version != VERSION || pack != SchoolStartContent.PACK ||
            SchoolStartContent.words.none { it.id.value == word }) return null
        val mode = SchoolStartStage.entries.singleOrNull { it.key == stage } ?: return null
        if(revealed && mode != SchoolStartStage.SAY) return null
        return SchoolStartState(pack, ContentId(requireNotNull(word)), mode, revealed)
    }
}
