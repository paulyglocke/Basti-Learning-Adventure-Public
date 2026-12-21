package com.bellfamily.bastischool.ui.vocabulary

import android.app.Application
import androidx.lifecycle.ViewModelStore
import androidx.test.platform.app.InstrumentationRegistry
import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.progress.*
import com.bellfamily.bastischool.learning.progress.android.AndroidProgressRepository
import com.bellfamily.bastischool.learning.session.*
import com.bellfamily.bastischool.learning.vocabulary.*
import org.junit.Assert.*
import org.junit.Test
import java.io.*
import java.util.concurrent.atomic.*

internal fun isolatedVocabularyStores(block:()->Unit) {
    val context=InstrumentationRegistry.getInstrumentation().targetContext
    val names=listOf("native-progress","vocabulary-selection","vocabulary-find","vocabulary-name")+
        VocabularyContent.categories.flatMap {c->listOf("find","name").map {"vocabulary-${c.value.substringAfter('.')}-$it"}}
    val backup=File(context.cacheDir,"vocabulary-art-test-${System.nanoTime()}").apply {check(mkdirs())}
    try {names.forEach {n->val f=File(context.noBackupFilesDir,n);if(f.exists())check(f.renameTo(File(backup,n)))};block()}
    finally {names.forEach {n->val f=File(context.noBackupFilesDir,n);check(!f.exists()||f.deleteRecursively());val b=File(backup,n);if(b.exists())check(b.renameTo(f))};check(backup.deleteRecursively())}
}

class VocabularyArtworkOwnerTest {
    @Test fun missingAndCorruptEssentialPicturesCannotCreateEvidenceAndRetryPreservesTheRound() {
        val i=InstrumentationRegistry.getInstrumentation();val app=i.targetContext.applicationContext as Application
        fun main(block:()->Unit)=i.runOnMainSync(block)
        for(lang in listOf("en","de")) for(phase in listOf(VocabularyPhase.FIND,VocabularyPhase.NAME))
            for(targetMissing in listOf(true,false)) isolatedVocabularyStores {
                val store=ViewModelStore();val missing=AtomicBoolean(true);val corrupt=AtomicReference<String?>(null)
                lateinit var vm:VocabularyViewModel
                fun settled() {
                    val end=System.nanoTime()+20_000_000_000L
                    while(true) {var ready=false;main {ready=!vm.busy&&!vm.artworkBusy&&vm.selection!=null&&!vm.saveFailed}
                        if(ready)return;check(System.nanoTime()<end){"Vocabulary did not settle"};Thread.sleep(20)}
                }
                fun records()=(AndroidProgressRepository.create(app).read() as ProgressReadResult.Events).records
                try {
                    main {vm=VocabularyViewModel(app,engineFactory={error("OFF allocated speech")},artworkOpen={path->
                        if(missing.get())throw IOException("Unavailable")
                        if(path==corrupt.get())ByteArrayInputStream(byteArrayOf(1,2,3)) else app.assets.open(path)
                    });store.put("vocabulary",vm);vm.configure(lang,"off",5);vm.setVisible(true)};settled()
                    main {vm.phase(phase)};settled()
                    val s=vm.quiz!!;val answer=SessionAction.Answer(s.nextAttempt!!,s.task.question.correct)
                    val checkpoint=SessionCheckpoint.encode(s)
                    main {vm.action(answer)};settled()
                    assertArrayEquals(checkpoint,SessionCheckpoint.encode(vm.quiz!!));assertTrue(records().isEmpty())
                    val bad=if(targetMissing)s.task.question.correct else s.task.question.choices.first {it!=s.task.question.correct}
                    corrupt.set(VocabularyArtwork.paths.getValue(bad));missing.set(false)
                    main {vm.retryArtwork()};settled()
                    assertArrayEquals(checkpoint,SessionCheckpoint.encode(vm.quiz!!));assertTrue(records().isEmpty())
                    main {vm.action(answer)};settled()
                    val allowed=phase==VocabularyPhase.NAME&&!targetMissing
                    assertEquals(if(allowed)1 else 0,vm.quiz!!.current.attempts)
                    assertEquals(if(allowed)1 else 0,records().size)
                    val beforeRetry=SessionCheckpoint.encode(vm.quiz!!)
                    corrupt.set(null);main {vm.retryArtwork()};settled()
                    assertEquals(VocabularyArtwork.paths.keys,vm.images.keys)
                    assertArrayEquals(beforeRetry,SessionCheckpoint.encode(vm.quiz!!))
                    main {vm.action(answer);vm.action(answer)};settled()
                    assertEquals(1,vm.quiz!!.current.attempts);assertEquals(1,records().size)
                    assertTrue(records().single().event is AttemptEvent)
                } finally {main {vm.setVisible(false);store.clear()}}
            }
    }
}
