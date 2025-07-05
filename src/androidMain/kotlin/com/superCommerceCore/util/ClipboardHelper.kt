package com.superCommerceCore.util

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context

actual class ClipboardHelper(private val context: Context) {
    actual fun copyText(label: String, text: String) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val clip = ClipData.newPlainText(label, text)
        clipboard.setPrimaryClip(clip)
    }
}