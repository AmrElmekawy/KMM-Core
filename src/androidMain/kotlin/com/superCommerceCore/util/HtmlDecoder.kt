package com.superCommerceCore.util

import android.text.Html
import android.os.Build

actual object HtmlDecoder {
    actual fun decodeHtml(htmlString: String): String {
        return try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                Html.fromHtml(htmlString, Html.FROM_HTML_MODE_LEGACY).toString()
            } else {
                @Suppress("DEPRECATION")
                Html.fromHtml(htmlString).toString()
            }
        } catch (e: Exception) {
            // Return original string if decoding fails
            htmlString
        }
    }
}
