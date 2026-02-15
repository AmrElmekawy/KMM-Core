package com.superCommerceCore.base.presentation.components.webview

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.interop.UIKitView
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.coroutines.delay
import platform.Foundation.NSMutableURLRequest
import platform.Foundation.NSURL
import platform.WebKit.WKNavigationAction
import platform.WebKit.WKNavigationActionPolicy
import platform.WebKit.WKNavigationDelegateProtocol
import platform.WebKit.WKWebView
import platform.WebKit.WKWebViewConfiguration
import platform.WebKit.javaScriptEnabled
import platform.darwin.NSObject

@OptIn(ExperimentalForeignApi::class)
@Composable
actual fun NativeWebView(
    modifier: Modifier,
    state: NativeWebViewState,
    userAgent: String?,
    urlInterceptor: UrlInterceptor?,
) {
    val navigationDelegate = remember(urlInterceptor) {
        NativeWebViewNavigationDelegate(urlInterceptor)
    }

    val webViewRef = remember { mutableStateOf<WKWebView?>(null) }
    var lastLoadedUrl by remember { mutableStateOf("") }

    LaunchedEffect(webViewRef.value) {
        val webView = webViewRef.value ?: return@LaunchedEffect
        while (true) {
            state.isLoading = webView.isLoading()
            state.canGoBack = webView.canGoBack
            state.progress = webView.estimatedProgress.toFloat()
            webView.URL?.absoluteString?.let {
                lastLoadedUrl = it
                state.currentUrl = it
            }
            delay(100)
        }
    }

    // Load URL when it changes (e.g., arrives from API after initial composition)
    val currentUrl = state.currentUrl
    LaunchedEffect(currentUrl) {
        val webView = webViewRef.value ?: return@LaunchedEffect
        if (currentUrl.isNotBlank() && currentUrl != lastLoadedUrl) {
            val nsUrl = NSURL(string = currentUrl) ?: return@LaunchedEffect
            val request = NSMutableURLRequest(uRL = nsUrl)
            webView.loadRequest(request)
            lastLoadedUrl = currentUrl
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
                this.navigationDelegate = navigationDelegate
                if (userAgent != null) {
                    this.customUserAgent = userAgent
                }
                allowsBackForwardNavigationGestures = true

                webViewRef.value = this

                val url = state.currentUrl
                if (url.isNotBlank()) {
                    val nsUrl = NSURL(string = url)
                    if (nsUrl != null) {
                        val request = NSMutableURLRequest(uRL = nsUrl)
                        loadRequest(request)
                        lastLoadedUrl = url
                    }
                }
            }
        },
        update = { webView ->
            webView.navigationDelegate = navigationDelegate
        },
    )
}

private class NativeWebViewNavigationDelegate(
    private val urlInterceptor: UrlInterceptor?,
) : NSObject(), WKNavigationDelegateProtocol {

    override fun webView(
        webView: WKWebView,
        decidePolicyForNavigationAction: WKNavigationAction,
        decisionHandler: (WKNavigationActionPolicy) -> Unit,
    ) {
        val requestUrl = decidePolicyForNavigationAction.request.URL?.absoluteString
        if (requestUrl != null && urlInterceptor != null) {
            val shouldBlock = urlInterceptor.invoke(requestUrl)
            if (shouldBlock) {
                decisionHandler(WKNavigationActionPolicy.WKNavigationActionPolicyCancel)
                return
            }
        }
        decisionHandler(WKNavigationActionPolicy.WKNavigationActionPolicyAllow)
    }
}
