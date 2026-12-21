package com.bellfamily.bastischool

import android.graphics.Bitmap
import android.os.Build
import android.os.SystemClock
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

/** Keep the existing final-lambda API: callers' phase checks must never bind to a different callback. */
internal fun captureNativeDisplayReview(name:String,compose:ComposeTestRule,assertExpected:()->Unit = {}) {
    capturePresentedNativeDisplayReview(name,compose,onFirstMismatch={},assertExpected=assertExpected)
}

/** Commit establishes submission; an independent window/display match establishes visible content. */
@Suppress("DEPRECATION") // Accessibility nodes require recycling before API 33.
internal fun capturePresentedNativeDisplayReview(name:String,compose:ComposeTestRule,
    onFirstMismatch:()->Unit,assertExpected:()->Unit = {}) {
    compose.waitForIdle()
    assertExpected()
    val instrumentation=InstrumentationRegistry.getInstrumentation()
    instrumentation.waitForIdleSync()
    val advancing=compose.mainClock.autoAdvance
    val tree=compose.onRoot(useUnmergedTree=true).printToString()
    var bitmap:Bitmap?=null
    var mismatches=0
    compose.mainClock.autoAdvance=false // Hold animated Compose content while comparing two independent readers.
    try {
        withNativeFailureDiagnostics({failure ->
            recordArtworkFailure(name,"display-matches-current-window",1,true,0,5_000,tree,failure)
        }) {
            val window=awaitNativeReviewWindow(name,compose)
            awaitNativeReviewFrames(name,window)
            val deadline=SystemClock.uptimeMillis()+5_000
            compose.waitUntil(5_000) {
                val reference=copyNativeWindowBuffer(window,deadline)
                try {
                    val display=checkNotNull(instrumentation.uiAutomation.takeScreenshot()) {"Missing emulator screenshot"}
                    var accepted=false
                    try {
                        val active=instrumentation.uiAutomation.rootInActiveWindow
                        try {
                            accepted=active?.windowId==reference.region.windowId &&
                                nativeWindowRegion(window)==reference.region && displayMatchesWindow(display,reference)
                        } finally {active?.recycle()}
                        if(accepted)bitmap=display else {
                            if(mismatches++==0) {
                                recordNativeDisplayMismatch(name,display,reference)
                                onFirstMismatch()
                            }
                        }
                    } finally {if(!accepted)display.recycle()}
                    if(!accepted)awaitNativeReviewFrames(name,window,deadline)
                    accepted
                } finally {reference.bitmap.recycle()}
            }
            assertExpected()
            saveNativeReviewBitmap(name,checkNotNull(bitmap)) // Entire, unchanged UiAutomation display bitmap.
            assertExpected()
        }
    } finally {bitmap?.recycle();compose.mainClock.autoAdvance=advancing}
}

@Suppress("DEPRECATION") // Accessibility nodes require recycling before API 33.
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
            val active=instrumentation.uiAutomation.rootInActiveWindow
            try {
                ready=decor!=null && active?.packageName?.toString()==instrumentation.targetContext.packageName
            } finally {active?.recycle()}
            ready
        }
        checkNotNull(decor) { "No single resumed, focused window for $name" }
    }
}

/** API 29+ hardware-rendered review hosts only; unsupported/no-frame capture fails explicitly. */
private fun awaitNativeReviewFrames(name:String,decor:View,deadline:Long=SystemClock.uptimeMillis()+10_000) {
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
                check(deadline>SystemClock.uptimeMillis()) {"Frame presentation deadline expired for $name"}
                check(decor.isAttachedToWindow&&decor.hasWindowFocus()&&decor.isHardwareAccelerated) {
                    "Review window detached, unfocused or not hardware rendered: $name"
                }
                observer.registerFrameCommitCallback(callback)
                decor.invalidate()
            }
            val remaining=minOf(5_000,deadline-SystemClock.uptimeMillis())
            check(remaining>0 && committed.await(remaining,TimeUnit.MILLISECONDS)) { "No rendered frame committed for $name" }
        } finally {
            instrumentation.runOnMainSync {
                if(observer.isAlive)observer.unregisterFrameCommitCallback(callback)
            }
        }
    }
}
