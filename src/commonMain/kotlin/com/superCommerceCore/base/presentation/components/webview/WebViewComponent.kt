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
    state: NativeWebViewState,
    userAgent: String? = null,
    urlInterceptor: UrlInterceptor? = null,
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
            if (state.isLoading) {
                LinearProgressIndicator(
                    progress = { state.progress },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            NativeWebView(
                state = state,
                userAgent = userAgent,
                urlInterceptor = urlInterceptor,
                modifier = Modifier.fillMaxSize(),
            )
        }
    }
}
