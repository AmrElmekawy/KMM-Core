@file:OptIn(ExperimentalForeignApi::class)

package com.superCommerceCore.util

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.addressOf
import kotlinx.cinterop.usePinned
import platform.Foundation.NSAttributedString
import platform.Foundation.NSData
import platform.Foundation.create
import platform.UIKit.NSDocumentTypeDocumentAttribute
import platform.UIKit.NSHTMLTextDocumentType
import platform.UIKit.create

actual object HtmlDecoder {
    actual fun decodeHtml(htmlString: String): String {
        val data = htmlString.encodeToByteArray().toNSData()
        val decoded = NSAttributedString.create(
            data = data,
            options = mapOf(
                NSDocumentTypeDocumentAttribute to NSHTMLTextDocumentType
            ),
            documentAttributes = null,
            error = null
        )
        return decoded?.string() ?: htmlString
    }

    private fun ByteArray.toNSData(): NSData {
        return this.usePinned {
            NSData.create(bytes = it.addressOf(0), length = this.size.toULong())
        }
    }
}
