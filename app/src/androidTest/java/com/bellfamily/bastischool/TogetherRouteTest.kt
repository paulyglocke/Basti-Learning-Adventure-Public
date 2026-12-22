package com.bellfamily.bastischool

import android.app.Activity
import android.app.Application
import android.os.Bundle
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.test.core.app.ActivityScenario
import androidx.test.platform.app.InstrumentationRegistry
import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.schoolstart.*
import com.bellfamily.bastischool.ui.vocabulary.*
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized
import java.util.concurrent.atomic.AtomicReference

@RunWith(Parameterized::class)
class TogetherRouteTest(private val de: Boolean) {
    @get:Rule val compose = createEmptyComposeRule()
    companion object { @JvmStatic @Parameterized.Parameters(name = "de={0}") fun cases() = listOf(false, true) }
    @Test fun exactPausedAndRevealedStateSurvivesOptionsLanguageRecreationWithoutProgressChanges() = isolatedVocabularyStores {
        val i = InstrumentationRegistry.getInstrumentation(); val context = i.targetContext
        val app = context.applicationContext as Application; val prefs = context.getSharedPreferences("basti_shell", 0)
        val keys = setOf("lang", "audioMode", "round", "sound"); val original = prefs.all.filterKeys { it in keys }
        val saved = AtomicReference<Bundle>()
        val listener = object: Application.ActivityLifecycleCallbacks {
            override fun onActivitySaveInstanceState(a: Activity, b: Bundle) { if (a is MainActivity) saved.set(Bundle(b)) }
            override fun onActivityCreated(a: Activity, b: Bundle?) {}
            override fun onActivityStarted(a: Activity) {}
            override fun onActivityResumed(a: Activity) {}
            override fun onActivityPaused(a: Activity) {}
            override fun onActivityStopped(a: Activity) {}
            override fun onActivityDestroyed(a: Activity) {}
        }
        i.runOnMainSync { app.registerActivityLifecycleCallbacks(listener) }
        fun files() = context.noBackupFilesDir.walkTopDown().filter { it.isFile }
            .associate { it.relativeTo(context.noBackupFilesDir).path to it.readBytes().toList() }
        try {
            prefs.edit().putString("lang", if (de) "de" else "en").putString("audioMode", "off").putBoolean("sound", false).putInt("round", 5).commit()
            ActivityScenario.launch(MainActivity::class.java).use { scenario ->
                fun vocabulary(): VocabularyViewModel { lateinit var vm: VocabularyViewModel
                    scenario.onActivity { vm = ViewModelProvider(it)[VocabularyViewModel::class.java] }; return vm }
                fun ready() = compose.waitUntil(20_000) { val v = vocabulary(); !v.busy && !v.artworkBusy && !v.saveFailed }
                fun click(tag: String) {
                    val node = compose.onNodeWithTag(tag)
                    if (compose.onAllNodes(hasTestTag(tag) and hasAnyAncestor(hasScrollAction())).fetchSemanticsNodes().isNotEmpty()) node.performScrollTo()
                    node.assertIsDisplayed().performClick(); ready()
                }
                fun back() { scenario.onActivity { it.onBackPressedDispatcher.onBackPressed() }; ready() }
                fun restored(expected: TogetherState, screen: String = "SCHOOL_TOGETHER") {
                    saved.set(null); scenario.recreate(); ready(); val b = checkNotNull(saved.get())
                    assertEquals(screen, b.getString("screen")); assertEquals(1, b.getInt("togetherVersion"))
                    assertEquals(expected.card, b.getString("togetherCard")); assertEquals(expected.phrase.value, b.getString("togetherPhrase"))
                    assertEquals(expected.modelRevealed, b.getBoolean("togetherRevealed")); assertEquals(expected.paused, b.getBoolean("togetherPaused"))
                }
                compose.openHomeActivity(if (de) "Wortschatz" else "Vocabulary Booster"); ready()
                click("vocabulary-category-food"); click("vocabulary-open-FIND"); click("vocabulary-help")
                val question = vocabulary().quiz!!.task.question
                click("answer-${question.choices.first { it != question.correct }.value}")
                val selection = vocabulary().selection; val checkpoint = com.bellfamily.bastischool.learning.session.SessionCheckpoint.encode(vocabulary().quiz!!)
                back(); back(); val before = files(); assertTrue(before.keys.any { it.startsWith("native-progress/") })
                compose.openHomeActivity(if (de) "Mein Schulstart" else "Getting Ready for School"); ready(); click("school-start-together")
                compose.waitUntil(10_000) { compose.onAllNodesWithTag("bundled-art-${TogetherContent.card("move").artwork}", useUnmergedTree = true).fetchSemanticsNodes().size == 1 }
                captureNativeDisplayReview("together-production-${if (de) "de" else "en"}-idea", compose)
                click("together-card-turns"); click("together-phrase-school_phrase.help"); click("together-model-toggle")
                val shown = TogetherState("turns", ContentId("school_phrase.help"), true)
                restored(shown); compose.onNodeWithTag("together-model").performScrollTo().assertExists()
                captureNativeDisplayReview("together-production-${if (de) "de" else "en"}-model", compose)
                click("together-pause"); val paused = shown.copy(paused = true); restored(paused)
                compose.onNodeWithTag("together-model").assertDoesNotExist()
                click("shell-options"); restored(paused, "OPTIONS"); click(if (de) "options-language-en" else "options-language-de")
                scenario.recreate(); back(); restored(paused)
                captureNativeDisplayReview("together-production-${if (de) "en" else "de"}-pause", compose)
                scenario.moveToState(Lifecycle.State.CREATED); scenario.moveToState(Lifecycle.State.RESUMED); ready(); restored(paused)
                click("together-resume"); restored(shown)
                val language = if (de) ContentLanguage.ENGLISH else ContentLanguage.GERMAN
                compose.onNodeWithTag("together-model").performScrollTo().assertTextEquals(TogetherContent.card("turns").model.display[language])
                compose.onNodeWithTag("together-phrase").performScrollTo().assertTextEquals(TogetherContent.phrase(shown.phrase).text.display[language])
                click("together-model-toggle"); click("together-next"); restored(TogetherState("move"))
                assertEquals(selection, vocabulary().selection)
                vocabulary().quiz?.let { assertArrayEquals(checkpoint, com.bellfamily.bastischool.learning.session.SessionCheckpoint.encode(it)) }
                assertEquals(before, files())
                back(); compose.onNodeWithTag("school-start-hub").assertExists()
                back(); compose.onNodeWithTag("home-scroll").assertExists(); assertEquals(before, files())
            }
        } finally {
            i.runOnMainSync { app.unregisterActivityLifecycleCallbacks(listener) }
            val edit = prefs.edit(); keys.forEach(edit::remove)
            original.forEach { (k, v) -> when (v) { is String -> edit.putString(k, v); is Boolean -> edit.putBoolean(k, v); is Int -> edit.putInt(k, v) } }; edit.commit()
        }
    }
}
