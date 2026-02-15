package com.superCommerceCore.base.presentation.components.webview

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.interop.UIKitView
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.coroutines.delay
import platform.Foundation.NSURL
import platform.WebKit.WKWebView
import platform.WebKit.WKWebViewConfiguration
import platform.WebKit.javaScriptEnabled

@OptIn(ExperimentalForeignApi::class)
@Composable
actual fun NativeHtmlWebView(
    modifier: Modifier,
    state: NativeWebViewHtmlState,
) {
    val webViewRef = remember { mutableStateOf<WKWebView?>(null) }

    LaunchedEffect(webViewRef.value) {
        val webView = webViewRef.value ?: return@LaunchedEffect
        while (true) {
            state.isLoading = webView.isLoading()
            delay(100)
        }
    }

    UIKitView(
        modifier = modifier,
        factory = {
            val configuration = WKWebViewConfiguration().apply {
                preferences.javaScriptEnabled = true
                preferences.javaScriptCanOpenWindowsAutomatically = true
                allowsInlineMediaPlayback = true
            }
            WKWebView(frame = kotlinx.cinterop.cValue { }, configuration = configuration).apply {
                webViewRef.value = this

                val baseNSURL = state.baseUrl?.let { NSURL(string = it) }
                loadHTMLString(state.html, baseURL = baseNSURL)
            }
        },
    )
}
 
