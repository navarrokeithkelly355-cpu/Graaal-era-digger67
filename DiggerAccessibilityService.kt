package com.graaleradigger.app

import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.GestureDescription
import android.graphics.Path
import android.os.Handler
import android.os.Looper
import android.view.accessibility.AccessibilityEvent

class DiggerAccessibilityService : AccessibilityService() {
    private val handler = Handler(Looper.getMainLooper())
    private var running = false
    private var tapX = 0f
    private var tapY = 0f
    private var intervalMs = 500L

    private val tapRunnable = object : Runnable {
        override fun run() {
            if (!running) return
            performTap()
            handler.postDelayed(this, intervalMs)
        }
    }

    override fun onServiceConnected() {
        super.onServiceConnected()
        instance = this
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) = Unit

    override fun onInterrupt() {
        stopTapping()
    }

    fun startTapping(x: Float, y: Float, interval: Long) {
        tapX = x
        tapY = y
        intervalMs = interval.coerceAtLeast(150L)
        stopTapping()
        running = true
        handler.post(tapRunnable)
    }

    fun stopTapping() {
        running = false
        handler.removeCallbacks(tapRunnable)
    }

    private fun performTap() {
        val path = Path().apply { moveTo(tapX, tapY) }
        val gesture = GestureDescription.Builder()
            .addStroke(GestureDescription.StrokeDescription(path, 0, 60))
            .build()
        dispatchGesture(gesture, null, null)
    }

    override fun onDestroy() {
        stopTapping()
        if (instance === this) instance = null
        super.onDestroy()
    }

    companion object {
        @Volatile
        var instance: DiggerAccessibilityService? = null
            private set
    }
}
