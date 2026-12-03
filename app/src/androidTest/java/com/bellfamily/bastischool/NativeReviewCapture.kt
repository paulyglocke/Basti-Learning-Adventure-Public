package com.bellfamily.bastischool

import android.graphics.Bitmap
import android.os.Build
import android.view.View
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.printToString
import androidx.compose.ui.test.junit4.ComposeTestRule
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.runner.lifecycle.ActivityLifecycleMonitorRegistry
import androidx.test.runner.lifecycle.Stage
import java.io.File
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit

/** Genuine renderer/capture artifacts on this disposable emulator, retained through test APK uninstall. */
internal fun saveNativeReviewBitmap(name:String,bitmap:Bitmap) {
    require(name.matches(Regex("[a-z0-9-]+")))
    val instrumentation=InstrumentationRegistry.getInstrumentation()
    val file=File(instrumentation.targetContext.getExternalFilesDir(null),"$name.png")
    file.outputStream().use{check(bitmap.compress(Bitmap.CompressFormat.PNG,100,it))}
    val directory="/sdcard/Download/basti-native-verbs-bonds-20261107"
    instrumentation.uiAutomation.executeShellCommand("mkdir -p $directory").use{android.os.ParcelFileDescriptor.AutoCloseInputStream(it).readBytes()}
    instrumentation.uiAutomation.executeShellCommand("cp ${file.absolutePath} $directory/$name.png").use{android.os.ParcelFileDescriptor.AutoCloseInputStream(it).readBytes()}
}
internal fun captureNativeReview(name:String,compose:ComposeTestRule) {
    compose.waitForIdle();val bitmap=compose.onRoot().captureToImage().asAndroidBitmap()
    try{saveNativeReviewBitmap(name,bitmap)}finally{bitmap.recycle()}
}

/** Semantics/idleness can precede rendering. Require real window frame commits before display capture. */
internal fun captureNativeDisplayReview(name:String,compose:ComposeTestRule,assertExpected:()->Unit = {}) {
    compose.waitForIdle()
    assertExpected()
    val instrumentation=InstrumentationRegistry.getInstrumentation()
    instrumentation.waitForIdleSync()
    val window=awaitNativeReviewWindow(name,compose)
    awaitNativeReviewFrames(name,window)
    assertExpected()
    val bitmap=checkNotNull(instrumentation.uiAutomation.takeScreenshot()) { "Missing emulator screenshot" }
    try {
        assertExpected()
        saveNativeReviewBitmap(name,bitmap)
    } finally { bitmap.recycle() }
}

internal fun awaitNativeReviewWindow(name:String,compose:ComposeTestRule):View {
    val instrumentation=InstrumentationRegistry.getInstrumentation()
    var decor:View?=null
    var ready=false
    val tree=compose.onRoot(useUnmergedTree=true).printToString()
    // Lifecycle/semantics may be ready before WindowManager finishes a focus handoff.
    return withNativeFailureDiagnostics({ failure ->
        recordArtworkFailure(name,"focused-app-window",1,true,if(ready)1 else 0,5_000,tree,failure)
    }) {
        compose.waitUntil(5_000) {
            instrumentation.runOnMainSync {
                decor=ActivityLifecycleMonitorRegistry.getInstance().getActivitiesInStage(Stage.RESUMED)
                    .map{it.window.decorView}.singleOrNull{it.isAttachedToWindow&&it.hasWindowFocus()}
            }
            // A previous test's EmptyActivity or splash can still cover a resumed host.
            ready=decor!=null && instrumentation.uiAutomation.rootInActiveWindow?.packageName?.toString()==
                instrumentation.targetContext.packageName
            ready
        }
        checkNotNull(decor) { "No single resumed, focused window for $name" }
    }
}

/** API 29+ hardware-rendered review hosts only; unsupported/no-frame capture fails explicitly. */
private fun awaitNativeReviewFrames(name:String,decor:View) {
    check(Build.VERSION.SDK_INT>=29) { "Frame-verified review capture requires API 29+: $name" }
    val instrumentation=InstrumentationRegistry.getInstrumentation()
    // Two submissions give the compositor a following frame as well as the first
    // updated buffer. Unlike postOnAnimation, these callbacks require actual drawing.
    repeat(2) {
        val committed=CountDownLatch(1)
        val callback=Runnable{committed.countDown()}
        val observer=decor.viewTreeObserver
        try {
            instrumentation.runOnMainSync {
                check(decor.isAttachedToWindow&&decor.hasWindowFocus()&&decor.isHardwareAccelerated) {
                    "Review window detached, unfocused or not hardware rendered: $name"
                }
                observer.registerFrameCommitCallback(callback)
                decor.invalidate()
            }
            check(committed.await(5,TimeUnit.SECONDS)) { "No rendered frame committed for $name" }
        } finally {
            instrumentation.runOnMainSync {
                if(observer.isAlive)observer.unregisterFrameCommitCallback(callback)
            }
        }
    }
}
