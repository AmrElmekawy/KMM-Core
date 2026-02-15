package com.superCommerceCore.base.presentation.components.webview

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * A composable that displays HTML content in a WebView with proper configuration
 * for media playback (including YouTube videos).
 *
 * Features:
 * - JavaScript enabled for interactive content
 * - Configured for inline video playback
 * - DOM storage enabled for proper functionality
 * - Uses youtube-nocookie.com as base URL for YouTube video compatibility
 *
 * @param htmlContent The processed HTML content to display (should be wrapped with proper HTML structure)
 * @param modifier Modifier for the WebView
 * @param minHeight Minimum height for the WebView (default: 200.dp)
 */
@Composable
fun HtmlContentWebView(
    htmlContent: String,
    modifier: Modifier = Modifier,
    minHeight: Dp = 200.dp,
) {
    val state = rememberNativeWebViewHtmlState(
        html = htmlContent,
        baseUrl = YOUTUBE_BASE_URL,
    )

    NativeHtmlWebView(
        state = state,
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = minHeight),
    )
}

private const val YOUTUBE_BASE_URL = "https://www.youtube-nocookie.com"
