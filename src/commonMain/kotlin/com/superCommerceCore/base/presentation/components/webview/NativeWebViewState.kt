package com.superCommerceCore.base.presentation.components.webview

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

class NativeWebViewState(url: String) {
    var currentUrl: String by mutableStateOf(url)
    var isLoading: Boolean by mutableStateOf(true)
    var progress: Float by mutableStateOf(0f)
    var canGoBack: Boolean by mutableStateOf(false)
}

class NativeWebViewHtmlState(val html: String, val baseUrl: String? = null) {
    var isLoading: Boolean by mutableStateOf(true)
}

@Composable
fun rememberNativeWebViewState(url: String): NativeWebViewState {
    return remember(url) { NativeWebViewState(url) }
}

@Composable
fun rememberNativeWebViewHtmlState(html: String, baseUrl: String? = null): NativeWebViewHtmlState {
    return remember(html) { NativeWebViewHtmlState(html, baseUrl) }
}
