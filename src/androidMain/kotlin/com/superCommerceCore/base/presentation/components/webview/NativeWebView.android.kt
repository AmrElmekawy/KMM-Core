package com.superCommerceCore.base.presentation.components.webview

import android.graphics.Bitmap
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView

private class UrlTracker {
    var lastLoadedUrl: String = ""
}

@Composable
actual fun NativeWebView(
    modifier: Modifier,
    state: NativeWebViewState,
    userAgent: String?,
    urlInterceptor: UrlInterceptor?,
) {
    val urlTracker = remember { UrlTracker() }

    val webViewClient = remember(urlInterceptor) {
        object : WebViewClient() {
            override fun shouldOverrideUrlLoading(
                view: WebView?,
                request: WebResourceRequest?,
            ): Boolean {
                val requestUrl = request?.url?.toString() ?: return false
                return urlInterceptor?.invoke(requestUrl) ?: false
            }

            override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                state.isLoading = true
                state.canGoBack = view?.canGoBack() ?: false
            }

            override fun onPageFinished(view: WebView?, url: String?) {
                state.isLoading = false
                state.canGoBack = view?.canGoBack() ?: false
                if (url != null) {
                    urlTracker.lastLoadedUrl = url
                    state.currentUrl = url
                }
            }
        }
    }

    val webChromeClient = remember {
        object : WebChromeClient() {
            override fun onProgressChanged(view: WebView?, newProgress: Int) {
                state.progress = newProgress / 100f
            }
        }
    }

    AndroidView(
        modifier = modifier,
        factory = { context ->
            WebView(context).apply {
                this.webViewClient = webViewClient
                this.webChromeClient = webChromeClient
                settings.apply {
                    javaScriptEnabled = true
                    domStorageEnabled = true
                    databaseEnabled = true
                    mediaPlaybackRequiresUserGesture = false
                    allowContentAccess = true
                    allowFileAccess = true
                    loadWithOverviewMode = true
                    useWideViewPort = true
                    setSupportZoom(true)
                    builtInZoomControls = true
                    displayZoomControls = false
                    mixedContentMode = WebSettings.MIXED_CONTENT_COMPATIBILITY_MODE
                    javaScriptCanOpenWindowsAutomatically = true
                    if (userAgent != null) {
                        userAgentString = userAgent
                    }
                }
                val url = state.currentUrl
                if (url.isNotBlank()) {
                    loadUrl(url)
                    urlTracker.lastLoadedUrl = url
                }
            }
        },
        update = { webView ->
            webView.webViewClient = webViewClient
            webView.webChromeClient = webChromeClient
            val url = state.currentUrl
            if (url.isNotBlank() && url != urlTracker.lastLoadedUrl) {
                webView.loadUrl(url)
                urlTracker.lastLoadedUrl = url
            }
        },
    )
}
