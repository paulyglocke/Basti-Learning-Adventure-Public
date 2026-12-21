package com.bellfamily.bastischool.ui.vocabulary

import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.session.*
import com.bellfamily.bastischool.learning.vocabulary.*
import org.junit.Assert.*
import org.junit.Test

class VocabularyArtworkReadinessTest {
    @Test fun findRequiresEveryCandidateButNoUnrelatedPicture() {
        val state=start(VocabularyPhase.FIND)
        val required=state.task.question.choices.toSet()
        assertEquals(required,VocabularyArtworkReadiness.required(VocabularyPhase.FIND,state))
        assertTrue(VocabularyArtworkReadiness.ready(VocabularyPhase.FIND,state,required))
        for(id in required) assertFalse(VocabularyArtworkReadiness.ready(VocabularyPhase.FIND,state,required-id))
        assertFalse(VocabularyArtworkReadiness.ready(VocabularyPhase.FIND,null,required))
    }
    @Test fun namingRequiresTargetButNotTextDistractorPictures() {
        val state=start(VocabularyPhase.NAME)
        val target=setOf(state.task.question.correct)
        assertEquals(target,VocabularyArtworkReadiness.required(VocabularyPhase.NAME,state))
        assertTrue(VocabularyArtworkReadiness.ready(VocabularyPhase.NAME,state,target))
        assertFalse(VocabularyArtworkReadiness.ready(VocabularyPhase.NAME,state,emptySet()))
        assertTrue(VocabularyArtworkReadiness.ready(VocabularyPhase.EXPLORE,null,emptySet()))
    }
    private fun start(phase:VocabularyPhase):SessionState {
        val p=(VocabularyContent.generate(phase,SessionId("pictures"),RoundLength.FIVE,9) as GenerationResult.Generated).plan
        return SessionReducer.start(p,ContentLanguage.ENGLISH,VocabularyContent.repository).state
    }
}
