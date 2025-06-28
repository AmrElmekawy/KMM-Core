package com.superCommerceCore.util

expect class ClipboardHelper {
    fun copyText(label: String = "", text: String)
}