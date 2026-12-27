package com.sivabalan.jarvis

import android.accessibilityservice.AccessibilityService
import android.os.Handler
import android.os.Looper
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo

class NextAssistantAccessibilityService : AccessibilityService() {
    private val handler = Handler(Looper.getMainLooper())
    private var lastScreenSignature = ""
    private var lastInsertedSignature = ""
    private var pendingSignature = ""

    private val insertNextRunnable = Runnable {
        if (pendingSignature.isBlank() || pendingSignature == lastInsertedSignature) return@Runnable
        val root = rootInActiveWindow ?: return@Runnable
        val field = findEditable(root) ?: return@Runnable
        val current = field.text?.toString()?.trim().orEmpty()
        if (!field.isShowingHintText && current.isNotEmpty()) return@Runnable
        if (current.equals("next", ignoreCase = true)) {
            lastInsertedSignature = pendingSignature
            return@Runnable
        }
        field.performAction(AccessibilityNodeInfo.ACTION_FOCUS)
        val args = android.os.Bundle().apply {
            putCharSequence(AccessibilityNodeInfo.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE, "next")
        }
        if (field.performAction(AccessibilityNodeInfo.ACTION_SET_TEXT, args)) {
            lastInsertedSignature = pendingSignature
        }
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event == null) return
        val packageName = event.packageName?.toString() ?: return
        // ChatGPT for Android only. Do not inspect or act in Gemini or other apps.
        if (packageName != "com.openai.chatgpt") return

        val root = rootInActiveWindow ?: return
        val signature = buildScreenSignature(root)
        if (signature.isBlank() || signature == lastScreenSignature) return
        lastScreenSignature = signature
        pendingSignature = signature
        handler.removeCallbacks(insertNextRunnable)
        handler.postDelayed(insertNextRunnable, 2200L)
    }

    private fun findEditable(node: AccessibilityNodeInfo?): AccessibilityNodeInfo? {
        if (node == null) return null
        if (node.isEditable && node.isVisibleToUser && node.isEnabled) return node
        for (i in 0 until node.childCount) {
            val found = findEditable(node.getChild(i))
            if (found != null) return found
        }
        return null
    }

    private fun buildScreenSignature(root: AccessibilityNodeInfo): String {
        val parts = ArrayList<String>()
        collectText(root, parts)
        return parts.joinToString("|").take(4000)
    }

    private fun collectText(node: AccessibilityNodeInfo?, parts: MutableList<String>) {
        if (node == null || parts.size >= 80) return
        if (!node.isEditable) {
            val value = node.text?.toString()?.trim().orEmpty()
            if (value.isNotEmpty()) parts.add(value)
            val description = node.contentDescription?.toString()?.trim().orEmpty()
            if (description.isNotEmpty()) parts.add(description)
        }
        for (i in 0 until node.childCount) collectText(node.getChild(i), parts)
    }

    override fun onInterrupt() {
        handler.removeCallbacks(insertNextRunnable)
    }

    override fun onDestroy() {
        handler.removeCallbacks(insertNextRunnable)
        super.onDestroy()
    }
}
