package com.bellfamily.bastischool

import android.app.Application
import androidx.lifecycle.ViewModelStore
import androidx.test.platform.app.InstrumentationRegistry
import com.bellfamily.bastischool.audio.*
import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.schoolstart.*
import com.bellfamily.bastischool.ui.schoolstart.SchoolStartViewModel
import org.junit.Assert.*
import org.junit.Test

class SchoolStartOwnerTest {
    private class Engine: SpeechEngine {
        override val readiness=EngineReadiness.READY
        override var onReadinessChanged:((EngineReadiness)->Unit)?=null
        val spoken=mutableListOf<EngineSpeechRequest>()
        var closed=false;var stops=0
        var pending:((EngineResult)->Unit)?=null
        override fun speak(request:EngineSpeechRequest,result:(EngineResult)->Unit) {spoken+=request;pending=result}
        override fun stop() {stops++}
        override fun close() {closed=true}
    }
    @Test fun coldExplicitEntrySpeaksWithoutWaitingForPicturesButRestorationDoesNotReplay() {
        val i=InstrumentationRegistry.getInstrumentation();val app=i.targetContext.applicationContext as Application
        val store=ViewModelStore();val engine=Engine()
        i.runOnMainSync {
            val vm=SchoolStartViewModel(app){engine};store.put("cold",vm)
            try {
                val state=SchoolStartState(stage=SchoolStartStage.SAY)
                vm.configure("de","questions");vm.show(true,state)
                assertTrue(vm.images.isEmpty()) // main-thread publication cannot run inside this block
                vm.instruction(state,automatic=true)
                assertEquals(SchoolStartContent.sayPrompt.speech.de,engine.spoken.single().text)
                vm.show(false,null);vm.show(true,state)
                assertEquals(1,engine.spoken.size)
            } finally {store.clear()}
        }
    }
    @Test fun hiddenModelsStaySilentOffIsLazyAndRestoringOrChangingLanguageCancelsWithoutNarration() {
        val i=InstrumentationRegistry.getInstrumentation();val app=i.targetContext.applicationContext as Application
        fun main(block:()->Unit)=i.runOnMainSync(block)
        fun files()=app.noBackupFilesDir.walkTopDown().filter {it.isFile}.associate {it.relativeTo(app.noBackupFilesDir).path to it.readBytes().toList()}
        val before=files()
        for(language in ContentLanguage.entries) for(mode in listOf("all","questions","off")) {
            val store=ViewModelStore();val engine=Engine();var created=0
            lateinit var vm:SchoolStartViewModel
            try {
                main {vm=SchoolStartViewModel(app){created++;engine};store.put("school",vm)
                    vm.configure(if(language==ContentLanguage.GERMAN)"de"else"en",mode);vm.show(true,null)}
                val deadline=System.nanoTime()+20_000_000_000L
                while(true) {var ready=false;main {ready=!vm.artworkBusy&&vm.images.size==4}
                    if(ready)break;check(System.nanoTime()<deadline);Thread.sleep(20)}
                main {assertEquals(0,created)}
                for(word in SchoolStartContent.words) for(stage in SchoolStartStage.entries) main {
                    val hidden=SchoolStartState(word=word.id,stage=stage)
                    vm.show(true,hidden);val previous=engine.spoken.size
                    vm.instruction(hidden,automatic=true);vm.instruction(hidden)
                    assertEquals(previous+if(mode=="off")0 else 2,engine.spoken.size)
                    if(mode!="off")assertTrue(engine.spoken.takeLast(2).all {
                        it.context.language==language && it.text==SchoolStartContent.instruction(hidden).speech[language]})
                    val count=engine.spoken.size
                    vm.model(hidden)
                    assertEquals(count+if(mode!="off"&&stage==SchoolStartStage.LISTEN)1 else 0,engine.spoken.size)
                    if(stage==SchoolStartStage.SAY) {
                        val shown=hidden.copy(revealed=true)
                        val n=engine.spoken.size;vm.show(true,shown);assertEquals(n,engine.spoken.size)
                        vm.model(hidden);assertEquals(n,engine.spoken.size) // stale hidden callback
                        vm.model(shown)
                        assertEquals(n+if(mode=="off")0 else 1,engine.spoken.size)
                        if(mode!="off")assertEquals(word.model.speech[language],engine.spoken.last().text)
                    }
                    val n=engine.spoken.size;val stops=engine.stops
                    vm.show(false,null);if(mode!="off")assertTrue(engine.stops>stops)
                    engine.pending?.invoke(EngineResult.Failed(SpeechFailure.ENGINE_UNAVAILABLE))
                    assertFalse(vm.audioFailed)
                    vm.instruction(hidden);vm.model(hidden);assertEquals(n,engine.spoken.size)
                    vm.show(true,hidden);assertEquals(n,engine.spoken.size) // restoration stays silent
                }
                main {
                    val n=engine.spoken.size
                    vm.configure(if(language==ContentLanguage.GERMAN)"en"else"de",mode)
                    assertEquals(n,engine.spoken.size)
                    val state=SchoolStartState(stage=SchoolStartStage.SAY,revealed=true);vm.show(true,state);vm.model(state)
                    if(mode!="off")assertEquals(SchoolStartContent.word(state.word).model.speech[
                        if(language==ContentLanguage.GERMAN)ContentLanguage.ENGLISH else ContentLanguage.GERMAN],engine.spoken.last().text)
                    assertEquals(if(mode=="off")0 else 1,created)
                }
            } finally {main {store.clear()}}
            assertEquals(mode!="off",engine.closed)
        }
        assertEquals(before,files())
    }
}
