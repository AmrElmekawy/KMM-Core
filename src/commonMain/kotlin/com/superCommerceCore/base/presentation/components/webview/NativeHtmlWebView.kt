package com.superCommerceCore.base.presentation.components.webview

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
expect fun NativeHtmlWebView(
    modifier: Modifier = Modifier,
    state: NativeWebViewHtmlState,
)
