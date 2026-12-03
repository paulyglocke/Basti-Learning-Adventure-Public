package com.bellfamily.bastischool

import android.graphics.BitmapFactory
import android.graphics.Color as AndroidColor
import android.app.Dialog
import android.os.Handler
import android.os.Looper
import android.widget.TextView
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

    @Test fun captureWaitsForTransientWindowFocusHandoff() {
        compose.setContent { Box(Modifier.fillMaxSize().background(Color.Blue)) }
        compose.waitUntil(5_000) { compose.activity.window.decorView.hasWindowFocus() }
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
        val bitmap = checkNotNull(BitmapFactory.decodeFile(File(compose.activity.getExternalFilesDir(null), "$name.png").path))
        try {
            assertEquals("Saved display pixels must belong to $name", expected,
                bitmap.getPixel(bitmap.width / 2, bitmap.height / 2))
        } finally { bitmap.recycle() }
    }
}
