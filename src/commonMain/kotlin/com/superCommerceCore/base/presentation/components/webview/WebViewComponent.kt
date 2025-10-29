package com.superCommerceCore.base.presentation.components.webview

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.multiplatform.webview.web.LoadingState
import com.multiplatform.webview.web.WebView
import com.multiplatform.webview.web.WebViewNavigator
import com.multiplatform.webview.web.WebViewState
import com.multiplatform.webview.web.rememberWebViewNavigator
import com.superCommerceCore.base.presentation.components.containers.ScreenColumn
import com.superCommerceCore.base.presentation.components.toolbar.Toolbar
import com.superCommerceCore.base.presentation.theme.CoreTheme.spacings

@Composable
fun WebViewComponent(
    modifier: Modifier,
    isRefreshing: Boolean,
    onRefresh: () -> Unit,
    title: String,
    onStartIconClick: () -> Unit,
    webViewState: WebViewState,
    navigator: WebViewNavigator? = null,
) {
    Box(modifier = modifier.fillMaxSize()) {
        ScreenColumn(
            modifier = Modifier.background(Color.White),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            isRefreshable = true,
            isRefreshing = isRefreshing,
            onRefresh = onRefresh,
            startPadding = spacings.spacing16,
            endPadding = spacings.spacing16,
            toolbar = {
                Toolbar(
                    title = title,
                    showDivider = true,
                    showStartIcon = true,
                    onStartIconClick = onStartIconClick,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        ) {
            // Optional: show loading progress
            val loadingState = webViewState.loadingState
            if (loadingState is LoadingState.Loading) {
                LinearProgressIndicator(
                    progress = { loadingState.progress },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            WebView(
                state = webViewState,
                navigator = navigator ?: rememberWebViewNavigator(),
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}