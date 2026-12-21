package com.bellfamily.bastischool

import android.graphics.BitmapFactory
import android.graphics.Color as AndroidColor
import android.app.Dialog
import android.os.Handler
import android.os.Looper
import android.widget.TextView
import android.widget.PopupWindow
import android.view.View
import android.view.Gravity
import android.view.ViewGroup
import android.graphics.drawable.ColorDrawable
import android.view.ViewTreeObserver
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import com.bellfamily.bastischool.ui.testing.LayoutTestActivity
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import java.io.File

class NativeReviewCaptureTest {
    @get:Rule val compose = createAndroidComposeRule<LayoutTestActivity>()

    @Test fun captureWaitsForNonFocusableCoverToLeaveTheDisplay() {
        compose.setContent { Box(Modifier.fillMaxSize().background(Color.Red)) }
        awaitNativeReviewWindow("covered-red-fixture",compose)
        lateinit var cover: PopupWindow
        compose.runOnUiThread {
            cover=PopupWindow(View(compose.activity).apply {setBackgroundColor(AndroidColor.rgb(250,250,250))},
                ViewGroup.LayoutParams.MATCH_PARENT,ViewGroup.LayoutParams.MATCH_PARENT,false).apply {
                isTouchable=false
                setBackgroundDrawable(ColorDrawable(AndroidColor.rgb(250,250,250)))
                showAtLocation(compose.activity.window.decorView,Gravity.TOP or Gravity.START,0,0)
            }
        }
        try {
            // Prove the obstruction is actually visible while Activity focus remains valid.
            compose.waitUntil(5_000) {
                val bitmap=checkNotNull(androidx.test.platform.app.InstrumentationRegistry.getInstrumentation().uiAutomation.takeScreenshot())
                try {bitmap.getPixel(bitmap.width/2,bitmap.height/2)==AndroidColor.rgb(250,250,250)}
                finally {bitmap.recycle()}
            }
            compose.runOnUiThread {org.junit.Assert.assertTrue(compose.activity.window.decorView.hasWindowFocus())}
            var observedMismatch=false
            // Release only after a real mismatch, so renderer speed cannot bypass the regression.
            capturePresentedNativeDisplayReview("capture-after-nonfocusable-cover",compose,onFirstMismatch={
                observedMismatch=true
                Handler(Looper.getMainLooper()).post {cover.dismiss()}
            })
            org.junit.Assert.assertTrue(observedMismatch)
            org.junit.Assert.assertTrue(compose.mainClock.autoAdvance)
            assertCapturedCenter("capture-after-nonfocusable-cover",AndroidColor.RED)
        } finally {compose.runOnUiThread {cover.dismiss()}}
    }

    @Test fun genuineWrongRenderedColorStillFailsTheIndependentPixelAssertion() {
        compose.setContent {Box(Modifier.fillMaxSize().background(Color.Blue))}
        compose.waitForIdle()
        compose.mainClock.autoAdvance=false
        try {
            captureNativeDisplayReview("capture-genuinely-blue",compose)
            org.junit.Assert.assertFalse(compose.mainClock.autoAdvance)
            assertCapturedCenter("capture-genuinely-blue",AndroidColor.BLUE)
            org.junit.Assert.assertThrows(AssertionError::class.java) {
                assertCapturedCenter("capture-genuinely-blue",AndroidColor.RED)
            }
        } finally {compose.mainClock.autoAdvance=true}
    }

    @Test fun callerFailurePreservesItsExceptionAndRestoresEitherClockMode() {
        compose.setContent {Box(Modifier.fillMaxSize().background(Color.Blue))}
        compose.waitForIdle()
        try {
            for(advancing in listOf(true,false)) {
                compose.mainClock.autoAdvance=advancing
                var checks=0
                val expected=AssertionError("Expected caller phase failure after presentation")
                val actual=org.junit.Assert.assertThrows(AssertionError::class.java) {
                    captureNativeDisplayReview("capture-caller-failure-$advancing",compose) {
                        if(++checks==2)throw expected
                    }
                }
                org.junit.Assert.assertSame(expected,actual)
                org.junit.Assert.assertEquals(advancing,compose.mainClock.autoAdvance)
            }
        } finally {compose.mainClock.autoAdvance=true}
    }

    @Test fun captureWaitsForTransientWindowFocusHandoff() {
        compose.setContent { Box(Modifier.fillMaxSize().background(Color.Blue)) }
        awaitNativeReviewWindow("focus-handoff-fixture",compose)
        lateinit var dialog:Dialog
        compose.runOnUiThread {
            dialog=Dialog(compose.activity).apply {
                setContentView(TextView(context).apply{text="Transient focus owner"})
                show()
            }
        }
        try {
            compose.waitUntil(5_000) { !compose.activity.window.decorView.hasWindowFocus() }
            // A controlled asynchronous focus handoff, not a delay in the capture helper.
            Handler(Looper.getMainLooper()).postDelayed({dialog.dismiss()},500)
            captureNativeDisplayReview("capture-after-focus-handoff",compose)
            compose.runOnUiThread { assertEquals(false,dialog.isShowing) }
            assertCapturedCenter("capture-after-focus-handoff",AndroidColor.BLUE)
        } finally { compose.runOnUiThread { dialog.dismiss() } }
    }

    @Test fun captureWaitsForDrawAfterSemanticsAlreadyChanged() {
        val phase = mutableIntStateOf(0)
        compose.setContent {
            Box(Modifier.fillMaxSize().background(if (phase.intValue == 0) Color.Red else Color.Green)
                .testTag("capture-phase-${phase.intValue}"))
        }
        captureNativeDisplayReview("capture-before-transition", compose)
        val decor = compose.activity.window.decorView
        var remaining = 12
        val gate = object : ViewTreeObserver.OnPreDrawListener {
            override fun onPreDraw(): Boolean {
                if (remaining-- > 0) {
                    decor.postInvalidateOnAnimation()
                    return false
                }
                decor.viewTreeObserver.removeOnPreDrawListener(this)
                return true
            }
        }
        try {
            compose.runOnUiThread {
                decor.viewTreeObserver.addOnPreDrawListener(gate)
                phase.intValue = 1
            }
            compose.onNodeWithTag("capture-phase-1").assertIsDisplayed()
            captureNativeDisplayReview("capture-after-delayed-draw", compose)
            assertCapturedCenter("capture-after-delayed-draw", AndroidColor.GREEN)
        } finally {
            compose.runOnUiThread { decor.viewTreeObserver.removeOnPreDrawListener(gate) }
        }
    }

    @Test fun repeatedTransitionsCaptureTheCurrentPixels() {
        val phase = mutableIntStateOf(0)
        val colors = listOf(AndroidColor.RED, AndroidColor.BLUE, AndroidColor.GREEN, AndroidColor.MAGENTA)
        compose.setContent {
            Box(Modifier.fillMaxSize().background(Color(colors[phase.intValue % colors.size]))
                .testTag("capture-phase-${phase.intValue}"))
        }
        repeat(8) { index ->
            compose.runOnUiThread { phase.intValue = index }
            compose.onNodeWithTag("capture-phase-$index").assertIsDisplayed()
            val name = "capture-transition-$index"
            captureNativeDisplayReview(name, compose)
            assertCapturedCenter(name, colors[index % colors.size])
        }
    }

    private fun assertCapturedCenter(name: String, expected: Int) {
        val file=File(compose.activity.getExternalFilesDir(null), "$name.png")
        val bitmap = checkNotNull(BitmapFactory.decodeFile(file.path))
        try {
            val actual=bitmap.getPixel(bitmap.width / 2, bitmap.height / 2)
            withNativeFailureDiagnostics({
                val directory=nativeDiagnosticsDirectory().apply {check(isDirectory||mkdirs())}
                file.copyTo(File(directory,"$name-pixel-assertion.png"),overwrite=true)
                File(directory,"$name-pixel-assertion.json").writeText(org.json.JSONObject()
                    .put("phase",name).put("expectedArgb",expected).put("actualArgb",actual)
                    .put("screenshot","$name-pixel-assertion.png").toString(2)+"\n")
            }) {assertEquals("Saved display pixels must belong to $name",expected,actual)}
        } finally { bitmap.recycle() }
    }
}
