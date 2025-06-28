package com.superCommerceCore.util

import platform.UIKit.UIPasteboard

actual class ClipboardHelper {
    actual fun copyText(label: String, text: String) {
        UIPasteboard.generalPasteboard.string = text
    }
}