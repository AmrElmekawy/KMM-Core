package com.superCommerceCore.base.presentation.components.webview

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
expect fun NativeWebView(
    modifier: Modifier = Modifier,
    state: NativeWebViewState,
    userAgent: String? = null,
    urlInterceptor: UrlInterceptor? = null,
)
