package com.graaleradigger.app

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 40, 32, 32)
            gravity = Gravity.CENTER_HORIZONTAL
        }

        val title = TextView(this).apply {
            text = "Graal Era Auto Digger"
            textSize = 24f
        }
        layout.addView(title)

        val info = TextView(this).apply {
            text = "Enter the screen coordinates to tap, then enable the accessibility service. Keep this app open while using it."
            textSize = 16f
            setPadding(0, 24, 0, 24)
        }
        layout.addView(info)

        val xInput = EditText(this).apply {
            hint = "X coordinate (e.g. 500)"
            inputType = 2
        }
        layout.addView(xInput)

        val yInput = EditText(this).apply {
            hint = "Y coordinate (e.g. 900)"
            inputType = 2
        }
        layout.addView(yInput)

        val intervalInput = EditText(this).apply {
            hint = "Tap interval in milliseconds (minimum 150)"
            inputType = 2
            setText("500")
        }
        layout.addView(intervalInput)

        val accessibilityButton = Button(this).apply {
            text = "Open Accessibility Settings"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
            }
        }
        layout.addView(accessibilityButton)

        val startButton = Button(this).apply {
            text = "Start tapping"
            setOnClickListener {
                val x = xInput.text.toString().toFloatOrNull()
                val y = yInput.text.toString().toFloatOrNull()
                val interval = intervalInput.text.toString().toLongOrNull()
                if (x == null || y == null || interval == null || interval < 150) {
                    Toast.makeText(this@MainActivity, "Enter valid coordinates and an interval of at least 150 ms.", Toast.LENGTH_LONG).show()
                } else if (DiggerAccessibilityService.instance == null) {
                    Toast.makeText(this@MainActivity, "Enable Graal Era Auto Digger in Accessibility Settings first.", Toast.LENGTH_LONG).show()
                } else {
                    DiggerAccessibilityService.instance?.startTapping(x, y, interval)
                    Toast.makeText(this@MainActivity, "Auto tapping started. Return to your game.", Toast.LENGTH_SHORT).show()
                }
            }
        }
        layout.addView(startButton)

        val stopButton = Button(this).apply {
            text = "Stop tapping"
            setOnClickListener {
                DiggerAccessibilityService.instance?.stopTapping()
                Toast.makeText(this@MainActivity, "Auto tapping stopped.", Toast.LENGTH_SHORT).show()
            }
        }
        layout.addView(stopButton)

        setContentView(layout)
    }

    override fun onDestroy() {
        DiggerAccessibilityService.instance?.stopTapping()
        super.onDestroy()
    }
}
