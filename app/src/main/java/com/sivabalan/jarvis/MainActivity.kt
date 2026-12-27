package com.sivabalan.jarvis

import android.app.Activity
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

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
            text = "Manual ChatGPT helper\n\nTap the button to copy the word next. Then switch to ChatGPT and paste it yourself. Jarvis never opens ChatGPT, reads your screen, types for you, or sends a message."
            textSize = 16f
            setPadding(0, 24, 0, 24)
        }

        val copyButton = Button(this).apply {
            text = "Copy NEXT"
            setOnClickListener {
                val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                clipboard.setPrimaryClip(ClipData.newPlainText("Jarvis next", "next"))
                Toast.makeText(this@MainActivity, "Copied: next", Toast.LENGTH_SHORT).show()
            }
        }

        val privacy = TextView(this).apply {
            text = "Privacy: This version requests no Accessibility permission and does not monitor other apps. Clipboard content is changed only when you tap Copy NEXT."
            textSize = 14f
            setPadding(0, 24, 0, 0)
        }

        layout.addView(title, ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
        layout.addView(info)
        layout.addView(copyButton)
        layout.addView(privacy)
        setContentView(layout)
    }
}
