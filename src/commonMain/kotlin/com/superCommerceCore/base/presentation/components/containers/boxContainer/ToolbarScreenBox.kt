package com.superCommerceCore.base.presentation.components.containers.boxContainer

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import com.superCommerceApp.app.CoreMR
import com.superCommerceCore.base.presentation.components.toolbar.Toolbar
import com.superCommerceCore.base.presentation.theme.CoreTheme
import dev.icerock.moko.resources.ImageResource

@Composable
fun ToolbarScreenBox(
    modifier: Modifier = Modifier,
    verticalArrangement: Arrangement.Vertical = Arrangement.Top,
    horizontalAlignment: Alignment.Horizontal = Alignment.Start,
    title: String = "",
    showStartIcon: Boolean = false,
    startIcon: ImageResource = CoreMR.images.ic_arrow_back,
    onStartIconClick: () -> Unit = {},
    showEndIcon: Boolean = false,
    endIcon: ImageResource = CoreMR.images.ic_close,
    onEndIconClick: () -> Unit = {},
    showToolbarDivider: Boolean = false,
    isScrollable: Boolean = false,
    isRefreshing: Boolean = false,
    enablePullToRefresh: Boolean = false,
    showBottomDivider: Boolean = false,
    onSwipedToRefresh: (() -> Unit)? = null,
    //top content padding
    topPaddingTopContent: Dp = CoreTheme.spacings.noSpacing,
    bottomPaddingTopContent: Dp = CoreTheme.spacings.noSpacing,
    startPaddingTopContent: Dp = CoreTheme.spacings.noSpacing,
    endPaddingTopContent: Dp = CoreTheme.spacings.noSpacing,
    //main content padding
    topPadding: Dp = CoreTheme.spacings.screenPadding,
    bottomPadding: Dp = CoreTheme.spacings.screenPadding,
    startPadding: Dp = CoreTheme.spacings.screenPadding,
    endPadding: Dp = CoreTheme.spacings.screenPadding,
    //bottom content padding
    topPaddingBottomContent: Dp = CoreTheme.spacings.noSpacing,
    bottomPaddingBottomContent: Dp = CoreTheme.spacings.noSpacing,
    startPaddingBottomContent: Dp = CoreTheme.spacings.noSpacing,
    endPaddingBottomContent: Dp = CoreTheme.spacings.noSpacing,
    titleStyle: TextStyle = CoreTheme.typography.toolbarTitle,
    topContent: @Composable () -> Unit = {},
    bottomContent: @Composable () -> Unit = {},
    mainContent: @Composable () -> Unit = {}
) {
    ScreenBox(
        modifier = modifier.fillMaxSize(),
        //main content padding
        topPadding = topPadding + topPaddingTopContent + bottomPaddingTopContent,
        bottomPadding = bottomPadding,
        startPadding = startPadding,
        endPadding = endPadding,
        //bottom content padding
        topPaddingBottomContent = topPaddingBottomContent,
        bottomPaddingBottomContent = bottomPaddingBottomContent,
        startPaddingBottomContent = startPaddingBottomContent,
        endPaddingBottomContent = endPaddingBottomContent,
        verticalArrangement = verticalArrangement,
        horizontalAlignment = horizontalAlignment,
        isScrollable = isScrollable,
        isRefreshing = isRefreshing,
        isRefreshable = enablePullToRefresh,
        onRefresh = onSwipedToRefresh,
        showBottomDivider = showBottomDivider,
        toolbar = {
            Column(
                verticalArrangement = Arrangement.spacedBy(CoreTheme.spacings.stroke),
                modifier = Modifier.padding(
                    top = topPaddingTopContent,
                    bottom = bottomPaddingTopContent,
                    start = startPaddingTopContent,
                    end = endPaddingTopContent
                )
            ) {
                // App bar
                Toolbar(
                    title = title,
                    startIcon = startIcon,
                    showStartIcon = showStartIcon,
                    onStartIconClick = onStartIconClick,
                    endIcon = endIcon,
                    showEndIcon = showEndIcon,
                    onEndIconClick = onEndIconClick,
                    showDivider = showToolbarDivider,
                    titleStyle = titleStyle
                )

                topContent()
            }
        },
        mainContent = mainContent,
        bottomContent = bottomContent,
    )
}