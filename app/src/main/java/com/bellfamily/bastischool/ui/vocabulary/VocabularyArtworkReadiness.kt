package com.bellfamily.bastischool.ui.vocabulary

import com.bellfamily.bastischool.learning.models.ContentId
import com.bellfamily.bastischool.learning.session.*
import com.bellfamily.bastischool.learning.vocabulary.VocabularyPhase

/** Essential pictures for the displayed assessment, shared by presentation and owner. */
internal object VocabularyArtworkReadiness {
    fun required(phase: VocabularyPhase, state: SessionState?): Set<ContentId> {
        if(state == null || state.phase == SessionPhase.COMPLETED) return emptySet()
        return when(phase) {
            VocabularyPhase.EXPLORE -> emptySet()
            VocabularyPhase.FIND -> state.task.question.choices.toSet()
            VocabularyPhase.NAME -> setOf(state.task.question.correct)
        }
    }
    fun ready(phase: VocabularyPhase, state: SessionState?, loaded: Set<ContentId>) =
        (phase == VocabularyPhase.EXPLORE || state != null) && loaded.containsAll(required(phase, state))
}
