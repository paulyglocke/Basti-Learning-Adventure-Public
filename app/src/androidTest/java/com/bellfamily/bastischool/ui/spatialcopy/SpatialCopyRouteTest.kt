package com.bellfamily.bastischool.ui.spatialcopy

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.test.core.app.ActivityScenario
import androidx.test.platform.app.InstrumentationRegistry
import com.bellfamily.bastischool.MainActivity
import com.bellfamily.bastischool.openHomeActivity
import com.bellfamily.bastischool.captureNativeDisplayReview
import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.progress.*
import com.bellfamily.bastischool.learning.progress.android.AndroidProgressRepository
import com.bellfamily.bastischool.learning.spatialcopy.*
import java.io.File
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test

internal fun isolatedSpatialCopyStores(block: () -> Unit) {
    val app = InstrumentationRegistry.getInstrumentation().targetContext
    val stores = listOf("spatial-copy-session", "native-progress").map { File(app.noBackupFilesDir, it) }
    val backup = File(app.cacheDir, "spatial-copy-backup-${System.nanoTime()}").apply { check(mkdirs()) }
    val moved = mutableSetOf<File>(); var isolated = false
    try {
        stores.forEach { if (it.exists()) { check(it.renameTo(File(backup, it.name))); moved += it } }
        isolated = true; block()
    } finally {
        stores.forEach { if (isolated || it in moved) {
            check(!it.exists() || it.deleteRecursively())
            val old = File(backup, it.name); if (old.exists()) check(old.renameTo(it))
        } }
        check(backup.deleteRecursively())
    }
}

class SpatialCopyRouteTest {
    @get:Rule val compose = createEmptyComposeRule()
    @Test fun fiveAndTenRoundsKeepExactWorkAcrossOptionsLanguageBackgroundAndRecreation() = isolatedSpatialCopyStores {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val prefs = context.getSharedPreferences("basti_shell", 0)
        val original = prefs.all.filterKeys { it in setOf("lang", "audioMode", "round", "sound") }
        fun otherJournals() = context.noBackupFilesDir.walkTopDown().filter { it.isFile &&
            it.relativeTo(context.noBackupFilesDir).path.let { p -> p.startsWith("pattern-") || p.startsWith("vocabulary-") } }
            .associate { it.relativeTo(context.noBackupFilesDir).path to it.readBytes().toList() }
        val originalJournals = otherJournals()
        try {
            prefs.edit().putString("lang", "en").putString("audioMode", "off").putBoolean("sound", false).putInt("round", 5).commit()
            ActivityScenario.launch(MainActivity::class.java).use { scenario ->
                fun vm(): SpatialCopyViewModel { lateinit var value: SpatialCopyViewModel
                    scenario.onActivity { value = ViewModelProvider(it)[SpatialCopyViewModel::class.java] }; return value }
                fun settled() = compose.waitUntil(20_000) { var ready = false
                    scenario.onActivity { val v = ViewModelProvider(it)[SpatialCopyViewModel::class.java]
                        ready = v.state != null && !v.busy && !v.saveFailed }; ready }
                fun state() = vm().state!!
                fun click(tag: String) {
                    val node = compose.onNodeWithTag(tag)
                    if (compose.onAllNodes(hasTestTag(tag) and hasAnyAncestor(hasScrollAction())).fetchSemanticsNodes().isNotEmpty()) node.performScrollTo()
                    node.assertIsDisplayed().performClick(); settled()
                }
                fun back() { scenario.onActivity { it.onBackPressedDispatcher.onBackPressed() }; settled() }
                fun options() { click("shell-options"); compose.onNodeWithTag("options-screen").assertExists() }
                fun select(id: ContentId) = click("spatial-copy-select-${id.value.substringAfter('.')}")
                fun arrange(board: List<ContentId?>) {
                    SpatialCopy.shapes.forEach { id -> if (id in state().current.board) { select(id); click("spatial-copy-remove") } }
                    board.forEachIndexed { index, id -> if (id != null) { select(id); click("spatial-copy-work-$index") } }
                }
                compose.openHomeActivity("Getting Ready for School")
                compose.onNodeWithTag("school-start-spatial-copy").performScrollTo().performClick(); settled()
                captureNativeDisplayReview("spatial-copy-production-en-start", compose)
                for (count in listOf(5, 10)) {
                    assertEquals(count, state().tasks.size)
                    var first = true
                    while (!state().completed) {
                        if (first) {
                            compose.onNodeWithTag("spatial-copy-check").performScrollTo().assertIsNotEnabled()
                            select(SpatialCopy.shapes.first()); click("spatial-copy-work-0")
                            val partial = state(); scenario.recreate(); settled(); assertEquals(partial, state())
                            click("spatial-copy-undo"); assertTrue(state().current.board.all { it == null })
                            arrange(state().task.target.reversed()); click("spatial-copy-check")
                            assertTrue(state().needsCorrection)
                            compose.onNodeWithTag("spatial-copy-check").assertIsNotEnabled()
                            val wrong = state(); scenario.recreate(); settled(); assertEquals(wrong, state())
                            click("spatial-copy-help"); click("spatial-copy-companion")
                            val supported = state(); assertFalse(supported.current.support.parentHelp)
                            options(); click("options-language-de"); scenario.recreate(); back()
                            assertEquals(ContentLanguage.GERMAN, state().language)
                            assertEquals(supported.tasks, state().tasks); assertEquals(supported.work, state().work)
                            assertEquals(supported.undo, state().undo); assertEquals(supported.selected, state().selected)
                            assertTrue(state().helpShown && state().companionShown)
                            scenario.moveToState(Lifecycle.State.CREATED); scenario.moveToState(Lifecycle.State.RESUMED); settled()
                            val resumed = state(); scenario.recreate(); settled(); assertEquals(resumed, state())
                            compose.onNodeWithTag("spatial-copy-work-0").performScrollTo()
                            captureNativeDisplayReview("spatial-copy-production-de-$count-retry", compose)
                            click("spatial-copy-companion")
                        }
                        arrange(state().task.target); click("spatial-copy-check"); assertTrue(state().solved)
                        if (first) { val solved = state(); scenario.recreate(); settled(); assertEquals(solved, state()); first = false }
                        click("spatial-copy-next")
                    }
                    assertTrue(state().acknowledged)
                    compose.onNodeWithTag("completion-celebration").assertExists()
                    val completed = state(); scenario.recreate(); settled(); assertEquals(completed, state())
                    if (count == 5) {
                        options(); click("options-round-10"); back(); assertEquals(completed, state())
                        click("spatial-copy-again"); assertNotEquals(completed.tasks.first(), state().tasks.first())
                    }
                }
                val events = (AndroidProgressRepository.create(context).read() as ProgressReadResult.Events).records.map { it.event }
                assertEquals(17, events.filterIsInstance<AttemptEvent>().size)
                assertEquals(listOf(5, 10), events.filterIsInstance<CompletionEvent>().map { it.tasks.size })
                assertTrue(events.filterIsInstance<AttemptEvent>().all { it.support.hint && !it.support.parentHelp })
                back(); compose.onNodeWithTag("school-start-hub").assertExists()
                back(); compose.onNodeWithTag("home-scroll").assertExists()
                assertEquals(originalJournals, otherJournals())
            }
        } finally {
            val edit = prefs.edit(); setOf("lang", "audioMode", "round", "sound").forEach(edit::remove)
            original.forEach { (k, v) -> when (v) { is String -> edit.putString(k, v); is Boolean -> edit.putBoolean(k, v); is Int -> edit.putInt(k, v) } }; edit.commit()
        }
    }
}
