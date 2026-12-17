package com.bellfamily.bastischool.learning.quantitychange
import com.bellfamily.bastischool.audio.*
import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.session.*
import org.junit.Assert.*
import org.junit.Test
class QuantityGuidanceTest {
 @Test fun shortPromptsStayCompatibleAndGuidanceExplainsControls() {
  val task=ChangeTask(1,ContentId("animal.dinosaur"));val config=ChangeConfig(ChangeMode.LESS,ChangeRange.FIVE)
  assertEquals("There is one animal. Take one animal away. How many now? Change the group, then press Check.",QuantityChange.prompt(task,config).speech.en)
  assertEquals("Hier ist ein Tier. Nimm ein Tier weg. Wie viele sind es jetzt? Verändere die Gruppe. Tippe dann auf Prüfen.",QuantityChange.prompt(task,config).speech.de)
  for(c in ChangeConfig.all){val text=QuantityChange.instruction(task,c)
   assertTrue(text.speech.en.contains("Tap one"));assertTrue(text.speech.en.contains("Check"));assertTrue(text.speech.en.contains("Undo last move"))
   assertTrue(text.speech.de.contains("Tippe"));assertTrue(text.speech.de.contains("Prüfen"));assertTrue(text.speech.de.contains("rückgängig"))}
 }
 @Test fun examplesIncludeTwoToThreeAndOneToZero() {
  assertEquals(2,QuantityChange.exampleStart(ChangeMode.MORE));assertEquals(3,QuantityChange.exampleStart(ChangeMode.MORE)+ChangeMode.MORE.delta)
  assertEquals(1,QuantityChange.exampleStart(ChangeMode.LESS));assertEquals(0,QuantityChange.exampleStart(ChangeMode.LESS)+ChangeMode.LESS.delta)
  assertTrue(QuantityChange.example(ChangeMode.MORE).speech.en.contains("two dinosaurs"))
  assertTrue(QuantityChange.example(ChangeMode.LESS).speech.en.contains("zero dinosaurs"));assertTrue(QuantityChange.example(ChangeMode.LESS).speech.de.contains("null Dinosaurier"))
 }
 @Test fun languagePolicyReplayAndBackgroundCancellationKeepWorkUnchanged() {
  for(c in ChangeConfig.all)for(lang in ContentLanguage.entries)for(mode in AudioMode.entries){
   val engine=FakeSpeechEngine();val audio=QuantityChangeAudio(DefaultAudioController(engine,mode));val s=QuantityChange.start(SessionId("guide"),c,RoundLength.FIVE,1,lang)
   audio.visible(true);audio.speak(s,QuantityChange.instruction(s.task,c),SpeechKind.QUESTION)
   audio.speak(s,QuantityChangeAudio.current(s),SpeechKind.QUESTION,true);audio.speak(s,QuantityChange.example(c.mode),SpeechKind.EXPLANATION,true)
   if(mode==AudioMode.OFF)assertTrue(engine.spoken.isEmpty())else{
    assertEquals(3,engine.spoken.size);assertEquals(QuantityChange.instruction(s.task,c).speech[lang],engine.spoken[0].text)
    assertEquals(engine.spoken[0].text,engine.spoken[1].text);assertEquals(QuantityChange.example(c.mode).speech[lang],engine.spoken[2].text)
    assertTrue(engine.spoken.all{it.context.language==lang})}
   audio.visible(false);if(mode!=AudioMode.OFF)assertTrue(engine.cancelled.contains(engine.spoken.last().id))
   val count=engine.spoken.size;audio.speak(s,QuantityChange.example(c.mode),SpeechKind.EXPLANATION,true);assertEquals(count,engine.spoken.size)
   assertEquals(QuantityChange.initialMask(s.task),s.mask);assertEquals(0,s.current.attempts);audio.close()
  }
 }
}
