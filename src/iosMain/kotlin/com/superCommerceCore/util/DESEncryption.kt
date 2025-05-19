@file:OptIn(ExperimentalForeignApi::class)

package com.superCommerceCore.util
import kotlinx.cinterop.ExperimentalForeignApi

actual class DESEncryption actual constructor(key: String, iv: String) {
    private val desEncryption = DESEncryption(key = key, iv = iv)

    actual fun encrypt(input: String): String {
        return ""
    }

    actual fun decrypt(input: String): String {
        return ""
    }
}