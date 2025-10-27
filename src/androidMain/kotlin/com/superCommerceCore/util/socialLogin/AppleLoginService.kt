package com.superCommerceCore.util.socialLogin

import android.content.Context

/**
 * Android implementation of AppleLoginService
 * Apple login is not available on Android, so this throws NotAvailable exception
 */
actual class AppleLoginService(private val context: Context) {

    actual suspend fun login(): AppleLoginResult {
        throw AppleLoginException.NotAvailable
    }

    actual fun logout() {
        // No-op on Android
    }
}

