package com.bellfamily.bastischool

import android.graphics.Bitmap
import android.graphics.Rect
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.view.PixelCopy
import android.view.View
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.runner.lifecycle.ActivityLifecycleMonitorRegistry
import androidx.test.runner.lifecycle.Stage
import org.json.JSONObject
import java.io.File
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicInteger

/** An independent queued window buffer is a reference, never a replacement display screenshot. */
internal data class NativeWindowRegion(val screen: Rect, val local: Rect, val windowId: Int)
internal data class NativeWindowBuffer(val bitmap: Bitmap, val region: NativeWindowRegion)

@Suppress("DEPRECATION") // AccessibilityNodeInfo still needs recycling on the API 29–32 review hosts.
internal fun nativeWindowRegion(decor: View): NativeWindowRegion {
    var region: NativeWindowRegion? = null
    InstrumentationRegistry.getInstrumentation().runOnMainSync {
        check(decor.isAttachedToWindow && decor.hasWindowFocus()) {"Review window lost attachment/focus"}
        val location=IntArray(2);decor.getLocationOnScreen(location)
        val visible=Rect();decor.getWindowVisibleDisplayFrame(visible)
        check(visible.intersect(Rect(location[0],location[1],location[0]+decor.width,location[1]+decor.height)) && !visible.isEmpty) {
            "No visible app-window content for display comparison"
        }
        val node=decor.createAccessibilityNodeInfo()
        try {
            region=NativeWindowRegion(Rect(visible),Rect(visible).apply {offset(-location[0],-location[1])},node.windowId)
        } finally {node.recycle()}
    }
    return checkNotNull(region)
}

internal fun copyNativeWindowBuffer(decor: View, deadline: Long): NativeWindowBuffer {
    check(deadline>SystemClock.uptimeMillis()) {"Window-buffer presentation deadline expired"}
    val instrumentation=InstrumentationRegistry.getInstrumentation()
    val region=nativeWindowRegion(decor)
    val bitmap=Bitmap.createBitmap(region.local.width(),region.local.height(),Bitmap.Config.ARGB_8888)
    val copied=CountDownLatch(1)
    // The callback owns disposal after timeout; a pending PixelCopy must never write a recycled bitmap.
    val ownership=AtomicInteger(0) // waiting, completed, abandoned
    var status=-1
    var requested=false
    try {
        instrumentation.runOnMainSync {
            check(deadline>SystemClock.uptimeMillis()) {"Window-buffer presentation deadline expired"}
            val window=ActivityLifecycleMonitorRegistry.getInstance().getActivitiesInStage(Stage.RESUMED)
                .single {it.window.decorView===decor}.window
            // PixelCopy offsets its argument for surface insets; keep the geometry snapshot immutable.
            PixelCopy.request(window,Rect(region.local),bitmap,{result ->
                status=result
                if(!ownership.compareAndSet(0,1))bitmap.recycle()
                copied.countDown()
            },Handler(Looper.getMainLooper()))
            requested=true
        }
        val remaining=deadline-SystemClock.uptimeMillis()
        check(remaining>0 && copied.await(remaining,TimeUnit.MILLISECONDS)) {
            "Window-buffer copy did not finish before the presentation deadline"
        }
        check(status==PixelCopy.SUCCESS) {"Window-buffer copy failed: $status"}
        return NativeWindowBuffer(bitmap,region)
    } catch(failure:Throwable) {
        // Includes interruption: the queued callback either owns cleanup, or has already completed.
        if(!requested || !ownership.compareAndSet(0,2))bitmap.recycle()
        throw failure
    }
}

/** Exact comparison in bounded strips, excluding system bars outside the visible app frame. */
internal fun displayMatchesWindow(display: Bitmap, reference: NativeWindowBuffer): Boolean {
    val area=reference.region.screen
    if(area.left<0 || area.top<0 || area.right>display.width || area.bottom>display.height)return false
    val width=area.width();val rows=32
    val windowPixels=IntArray(width*rows);val displayPixels=IntArray(width*rows)
    var y=0
    while(y<area.height()) {
        val height=minOf(rows,area.height()-y)
        reference.bitmap.getPixels(windowPixels,0,width,0,y,width,height)
        display.getPixels(displayPixels,0,width,area.left,area.top+y,width,height)
        if(!windowPixels.contentEquals(displayPixels))return false
        y+=height
    }
    return true
}

internal fun recordNativeDisplayMismatch(name: String, display: Bitmap, reference: NativeWindowBuffer) {
    val directory=nativeDiagnosticsDirectory().apply {check(isDirectory||mkdirs())}
    val prefix="${name.take(90)}-${SystemClock.uptimeMillis()}-presentation"
    for((suffix,bitmap) in listOf("display" to display,"window-reference" to reference.bitmap)) {
        File(directory,"$prefix-$suffix.png").outputStream().use {check(bitmap.compress(Bitmap.CompressFormat.PNG,100,it))}
    }
    File(directory,"$prefix.json").writeText(JSONObject().put("phase",name)
        .put("observation","First actual display/window mismatch; exact presentation condition still pending")
        .put("screenRegion",reference.region.screen.toShortString()).put("windowRegion",reference.region.local.toShortString())
        .put("windowId",reference.region.windowId).put("displayConfig",display.config.toString())
        .put("displayColorSpace",display.colorSpace.toString()).put("windowConfig",reference.bitmap.config.toString())
        .put("windowColorSpace",reference.bitmap.colorSpace.toString()).put("display","$prefix-display.png")
        .put("windowReference","$prefix-window-reference.png").toString(2)+"\n")
}
