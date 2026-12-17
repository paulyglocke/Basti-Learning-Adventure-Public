package com.bellfamily.bastischool

import android.app.Application
import androidx.lifecycle.ViewModelStore
import androidx.test.platform.app.InstrumentationRegistry
import com.bellfamily.bastischool.audio.*
import com.bellfamily.bastischool.learning.grammar.NounNumberContent
import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.session.*
import com.bellfamily.bastischool.ui.grammar.NounNumberViewModel
import org.junit.Assert.*
import org.junit.Test

class NounNumberOwnerTest {
    private class Engine: SpeechEngine {
        override val readiness=EngineReadiness.READY
        override var onReadinessChanged:((EngineReadiness)->Unit)?=null
        val spoken=mutableListOf<EngineSpeechRequest>()
        var closed=false
        override fun speak(request:EngineSpeechRequest,result:(EngineResult)->Unit) {spoken+=request;result(EngineResult.Completed)}
        override fun stop() {}
        override fun close() {closed=true}
    }
    @Test fun exploreIsUnscoredOffIsLazyAndRestorationIsSilentInBothLanguages() {
        val instrumentation=InstrumentationRegistry.getInstrumentation()
        val app=instrumentation.targetContext.applicationContext as Application
        fun main(block:()->Unit)=instrumentation.runOnMainSync(block)
        for(language in ContentLanguage.entries) for(mode in listOf("all","questions","off")) isolatedNounNumberStores {
            val first=ViewModelStore();val second=ViewModelStore();val engine=Engine();var created=0
            lateinit var vm:NounNumberViewModel
            fun settled(practice:Boolean=false) {
                val deadline=System.nanoTime()+20_000_000_000L
                do {var done=false;main {done=!vm.busy&&!vm.saveFailed&&vm.images.size==6&&(!practice||vm.state!=null)};if(done)return;Thread.sleep(20)}while(System.nanoTime()<deadline)
                fail("Noun-number owner did not settle")
            }
            try {
                main {vm=NounNumberViewModel(app){created++;engine};first.put("noun-number",vm)
                    vm.configure(if(language==ContentLanguage.GERMAN)"de"else"en",mode,5);vm.setVisible(true)};settled()
                main {
                    assertEquals(0,created);assertNull(vm.state)
                    vm.phrase(NounNumberContent.words.first().group(2).id)
                    vm.contrast(ContentId("food.banana"),3);vm.introduction()
                    assertNull(vm.state)
                    assertEquals(if(mode=="off")0 else 3,engine.spoken.size)
                    if(mode!="off")assertEquals(NounNumberContent.introduction.speech[language],engine.spoken.last().text)
                    vm.setVisible(true,true)
                };settled(true)
                main {assertEquals(if(mode=="off")0 else 4,engine.spoken.size);vm.replay()};settled(true)
                main {vm.action(SessionAction.Hint(vm.state!!.task.id))};settled(true)
                lateinit var saved:ByteArray
                main {
                    assertEquals(if(mode=="off")0 else 6,engine.spoken.size)
                    if(mode!="off")assertTrue(engine.spoken.all {it.context.language==language})
                    assertEquals(0,vm.state!!.current.attempts);assertTrue(vm.state!!.current.support.hint)
                    saved=SessionCheckpoint.encode(vm.state!!);vm.setVisible(false)
                    vm.phrase(NounNumberContent.words.first().group(1).id);vm.replay()
                    assertEquals(if(mode=="off")0 else 6,engine.spoken.size)
                    first.clear();assertEquals(mode!="off",engine.closed)
                    vm=NounNumberViewModel(app){created++;Engine()};second.put("noun-number",vm)
                    vm.configure(if(language==ContentLanguage.GERMAN)"de"else"en",mode,10);vm.setVisible(true,true)
                };settled(true)
                main {assertArrayEquals(saved,SessionCheckpoint.encode(vm.state!!));assertEquals(if(mode=="off")0 else 1,created)}
            } finally {main {first.clear();second.clear()}}
        }
    }
}
