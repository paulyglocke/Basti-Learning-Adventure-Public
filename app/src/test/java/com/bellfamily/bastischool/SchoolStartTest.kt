package com.bellfamily.bastischool

import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.schoolstart.*
import com.bellfamily.bastischool.learning.vocabulary.VocabularyContent
import org.junit.Assert.*
import org.junit.Test

class SchoolStartTest {
    @Test fun allFourWordsUseCanonicalRecordsAndReviewedIndependentBilingualLanguage() {
        assertEquals(listOf("school.bag","school.book","school.pencil","school.paper"),SchoolStartContent.words.map {it.id.value})
        for(word in SchoolStartContent.words) {
            assertSame(VocabularyContent.item(word.id),word.item)
            assertNotNull(word.item.artwork)
            for(lang in ContentLanguage.entries) {
                assertTrue(word.model.display[lang].isNotBlank());assertTrue(word.model.speech[lang].isNotBlank())
                assertTrue(word.together.display[lang].isNotBlank())
                assertFalse(SchoolStartContent.sayPrompt.speech[lang].contains(word.model.speech[lang]))
            }
        }
        assertEquals("Ich nehme ein Blatt Papier mit.",SchoolStartContent.word(ContentId("school.paper")).model.display.de)
    }
    @Test fun flowNeverRequiresSpeakingAndResetsModelsOnWordAndStageChanges() {
        for(word in SchoolStartContent.words) {
            val first=SchoolStartState(word=word.id)
            val say=SchoolStartFlow.reduce(first,SchoolStartFlow.Action.Next)
            assertEquals(SchoolStartStage.SAY,say.stage);assertFalse(say.revealed)
            val shown=SchoolStartFlow.reduce(say,SchoolStartFlow.Action.Reveal);assertTrue(shown.revealed)
            assertEquals(say,SchoolStartFlow.reduce(shown,SchoolStartFlow.Action.Hide))
            for(stage in SchoolStartStage.entries) {
                val changed=SchoolStartFlow.reduce(shown,SchoolStartFlow.Action.Stage(stage))
                assertEquals(stage,changed.stage);assertFalse(changed.revealed)
            }
            for(other in SchoolStartContent.words) assertFalse(SchoolStartFlow.reduce(shown,SchoolStartFlow.Action.Word(other.id)).revealed)
            val together=SchoolStartFlow.reduce(say,SchoolStartFlow.Action.Next)
            assertEquals(SchoolStartStage.TOGETHER,together.stage)
            assertEquals(together,SchoolStartFlow.reduce(shown,SchoolStartFlow.Action.Next))
            assertEquals(first,SchoolStartFlow.reduce(together,SchoolStartFlow.Action.Next))
        }
    }
    @Test fun exactBoundedJourneyRestorationIncludesOptionsAndRejectsInvalidCombinations() {
        for(word in SchoolStartContent.words) for(stage in SchoolStartStage.entries) for(reveal in listOf(false,true)) {
            if(reveal&&stage!=SchoolStartStage.SAY)continue
            val state=SchoolStartState(word=word.id,stage=stage,revealed=reveal)
            val route=ShellNavigation().openSchoolBag().copy(schoolStart=state)
            for(r in listOf(route,route.openOptions())) assertEquals(r,ShellNavigation.restore(r.screen.name,r.optionsOrigin.name,r.mode,null,
                schoolStartVersion=1,schoolStartPack=state.pack,schoolStartWord=word.id.value,schoolStartStage=stage.key,schoolStartRevealed=reveal))
        }
        for(screen in listOf("SCHOOL_START_JOURNEY","OPTIONS")) {
            fun restore(version:Int=1,pack:String="school-bag",word:String="school.bag",stage:String="say",revealed:Boolean=false)=
                ShellNavigation.restore(screen,"SCHOOL_START_JOURNEY",null,null,schoolStartVersion=version,schoolStartPack=pack,
                    schoolStartWord=word,schoolStartStage=stage,schoolStartRevealed=revealed)
            listOf(restore(version=2),restore(pack="future"),restore(word="food.banana"),restore(stage="future"),restore(stage="listen",revealed=true))
                .forEach {assertEquals(ShellNavigation(recoveryFailed=true),it)}
        }
        assertEquals(ShellNavigation(),ShellNavigation.restore(null,null,null,null))
        assertEquals(ShellNavigation().openSchoolStart(),ShellNavigation.restore("SCHOOL_START_HUB",null,null,null))
    }
    @Test fun staleAndDoubleActionsCannotAdvanceAnotherDisplayedStageOrOptions() {
        val route=ShellNavigation().openSchoolBag();val old=route.schoolStart
        val next=route.updateSchoolStart(old,SchoolStartFlow.Action.Next)
        assertEquals(next,next.updateSchoolStart(old,SchoolStartFlow.Action.Next))
        assertEquals(next,next.updateSchoolStart(old,SchoolStartFlow.Action.Reveal))
        assertEquals(next.openOptions(),next.openOptions().updateSchoolStart(next.schoolStart,SchoolStartFlow.Action.Next))
        assertEquals(BackAction.SCHOOL_START_HUB,next.backAction)
        assertEquals(BackAction.NATIVE_HOME,route.openSchoolStart().backAction)
        assertEquals(next,next.openOptions().closeOptions())
    }
}
