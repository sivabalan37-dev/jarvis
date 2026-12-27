package com.sivabalan.jarvis

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(28, 40, 28, 28)
        }

        val title = TextView(this).apply {
            text = "JARVIS"
            textSize = 30f
            gravity = Gravity.CENTER
        }
        val info = TextView(this).apply {
            text = "Gemini helper\n\nTurn on the Jarvis accessibility service below. When a supported Gemini screen changes and becomes quiet, Jarvis tries to place the word \"next\" in the message field. It does not send the message.\n\nAccessibility access is powerful. Enable it only if you understand and accept that Jarvis can read on-screen content in the supported app."
            textSize = 16f
            setPadding(0, 24, 0, 24)
        }
        val settingsButton = Button(this).apply {
            text = "Open Accessibility Settings"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
            }
        }
        val help = TextView(this).apply {
            text = "After enabling Jarvis Gemini helper, return to Gemini. Keep Jarvis enabled only while you want this automation."
            textSize = 14f
            setPadding(0, 18, 0, 0)
        }

        layout.addView(title, ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
        layout.addView(info)
        layout.addView(settingsButton)
        layout.addView(help)
        setContentView(layout)
    }
}
