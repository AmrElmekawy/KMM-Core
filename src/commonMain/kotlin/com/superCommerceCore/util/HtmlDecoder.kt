package com.superCommerceCore.util

expect object HtmlDecoder {
    fun decodeHtml(htmlString: String): String
}
