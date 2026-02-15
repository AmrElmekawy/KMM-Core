package com.superCommerceCore.base.presentation.components.webview

import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView

@Composable
actual fun NativeHtmlWebView(
    modifier: Modifier,
    state: NativeWebViewHtmlState,
) {
    val webViewClient = remember {
        object : WebViewClient() {
            override fun onPageFinished(view: WebView?, url: String?) {
                state.isLoading = false
            }
        }
    }

    AndroidView(
        modifier = modifier,
        factory = { context ->
            WebView(context).apply {
                this.webViewClient = webViewClient
                settings.apply {
                    javaScriptEnabled = true
                    domStorageEnabled = true
                    databaseEnabled = true
                    mediaPlaybackRequiresUserGesture = false
                    allowContentAccess = true
                    allowFileAccess = true
                    loadWithOverviewMode = true
                    useWideViewPort = true
                    mixedContentMode = WebSettings.MIXED_CONTENT_COMPATIBILITY_MODE
                    javaScriptCanOpenWindowsAutomatically = true
                    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
                        isAlgorithmicDarkeningAllowed = false
                    }
                }
                loadDataWithBaseURL(
                    state.baseUrl,
                    state.html,
                    "text/html",
                    "UTF-8",
                    null,
                )
            }
        },
    )
}
