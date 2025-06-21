package com.superCommerceCore.util.deepLink

interface DeepLinkParser {
    fun parse(url: String): DeepLink?
}