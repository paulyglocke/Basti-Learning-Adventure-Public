package com.bellfamily.bastischool
import android.content.pm.ActivityInfo
import android.content.res.Configuration
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.*
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.unit.*
import com.bellfamily.bastischool.learning.quantitychange.*
import com.bellfamily.bastischool.learning.models.ContentLanguage
import com.bellfamily.bastischool.learning.session.*
import com.bellfamily.bastischool.ui.quantitychange.QuantityChangeContent
import com.bellfamily.bastischool.ui.common.LocalLargerSupportText
import com.bellfamily.bastischool.ui.testing.LayoutTestActivity
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized
@RunWith(Parameterized::class)
class QuantityGuidanceLayoutTest(private val config:ChangeConfig,private val de:Boolean,private val short:Boolean) {
 @get:Rule val compose=createAndroidComposeRule<LayoutTestActivity>()
 companion object {@JvmStatic @Parameterized.Parameters(name="{0}-de={1}-short={2}") fun cases()=ChangeConfig.all.flatMap{c->listOf(false,true).flatMap{de->listOf(false,true).map{arrayOf<Any>(c,de,it)}}}}
 private fun readable(tag:String){
  val node=compose.onNodeWithTag(tag,useUnmergedTree=true).performScrollTo().assertIsDisplayed();val layouts=mutableListOf<TextLayoutResult>()
  node.performSemanticsAction(SemanticsActions.GetTextLayoutResult){assertTrue(it(layouts))}
  val result=layouts.single();assertFalse("Overflow $tag/$config/$de/$short",result.hasVisualOverflow)
  repeat(result.lineCount){assertFalse(result.isLineEllipsized(it))}
 }
 @Test fun exampleKeepsReferenceWorkUndoAndCheckIndependentAtLargeText(){
  compose.activity.requestedOrientation=if(short)ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE else ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
  compose.waitUntil(10_000){compose.activity.resources.configuration.orientation==if(short)Configuration.ORIENTATION_LANDSCAPE else Configuration.ORIENTATION_PORTRAIT}
  val lang=if(de)ContentLanguage.GERMAN else ContentLanguage.ENGLISH;val start=QuantityChange.exampleStart(config.mode)
  val initial=(0L..200).asSequence().map{QuantityChange.start(SessionId("guide-${config.key}"),config,RoundLength.FIVE,it,lang)}.first{it.task.start==start}
  val slot=if(config.mode==ChangeMode.MORE)start else start-1
  var state by mutableStateOf(QuantityChange.reduce(initial,QuantityChange.Action.Toggle(slot)));val edited=state;var replay=0
  compose.setContent{CompositionLocalProvider(LocalDensity provides Density(1f,2f),LocalLargerSupportText provides de){MaterialTheme{Box(Modifier.size(if(short)640.dp else 360.dp,if(short)320.dp else 800.dp)){
   QuantityChangeContent(state,config,lang,false,false,false,{state=QuantityChange.reduce(state,QuantityChange.Action.Toggle(it))},
    {state=QuantityChange.reduce(state,QuantityChange.Action.Undo)},{},{},{replay++},{state=QuantityChange.reduce(state,QuantityChange.Action.Help)},{},{},{},{})
  }}}}
  readable("quantity-change-how-to");compose.onNodeWithTag("construction-example-copy",useUnmergedTree=true).assertDoesNotExist()
  repeat(2){compose.onNodeWithTag("quantity-change-help").performScrollTo().assertHeightIsAtLeast(56.dp).performClick()}
  readable("construction-example-copy")
  val noun=if(!de&&start==1)"dinosaur"else if(de)"Dinosaurier"else"dinosaurs"
  compose.onNodeWithTag("construction-example-before").assertContentDescriptionEquals("${if(de)"Am Anfang"else"Start"}: $start $noun")
  val label=if(config.mode==ChangeMode.MORE)if(de)"Nach dem Dazulegen"else"After adding" else if(de)"Nach dem Wegnehmen"else"After taking one away"
  compose.onNodeWithTag("construction-example-after").performScrollTo().assertIsDisplayed()
   .assertContentDescriptionEquals("$label: ${start+config.mode.delta} ${if(de)"Dinosaurier"else"dinosaurs"}")
   .assert(SemanticsMatcher.keyNotDefined(SemanticsActions.OnClick))
  captureNativeDisplayReview("quantity-guide-${config.key}-${if(de)"de"else"en"}-${if(short)"short"else"phone"}",compose){compose.onNodeWithTag("construction-example-after").assertIsDisplayed()}
  assertEquals(edited.mask,state.mask);assertEquals(edited.undoMasks,state.undoMasks);assertEquals(edited.tasks,state.tasks)
  assertEquals(0,state.current.attempts);assertTrue(state.current.support.hint)
  compose.onNodeWithTag("quantity-change-replay").performScrollTo().performClick();assertEquals(1,replay)
  compose.onNodeWithTag("quantity-change-check").performScrollTo().assertIsEnabled()
  compose.onNodeWithTag("quantity-change-undo").performScrollTo().assertIsEnabled().performClick()
  assertEquals(initial.mask,state.mask);assertEquals(0,state.current.attempts)
 }
}
