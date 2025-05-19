package  com.superCommerceCore.base.presentation.components.containers

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import com.superCommerceApp.app.CoreMR
import com.superCommerceCore.base.presentation.components.toolbar.ActionToolbar
import com.superCommerceCore.base.presentation.theme.CoreTheme
import dev.icerock.moko.resources.ImageResource

@Composable
fun ActionToolbarScreenColumn(
    modifier: Modifier = Modifier,
    verticalArrangement: Arrangement.Vertical = Arrangement.Top,
    horizontalAlignment: Alignment.Horizontal = Alignment.Start,
    title: String = "",
    topPadding: Dp = CoreTheme.spacings.screenPadding,
    bottomPadding: Dp = CoreTheme.spacings.screenPadding,
    startPadding: Dp = CoreTheme.spacings.screenPadding,
    endPadding: Dp = CoreTheme.spacings.screenPadding,
    showDivider: Boolean = true,
    startIcon: ImageResource = CoreMR.images.ic_arrow_back,
    showStartIcon: Boolean = false,
    onStartIconClick: () -> Unit = {},
    actions: (@Composable () -> Unit)? = null,
    isScrollable: Boolean = false,
    isRefreshing: Boolean = false,
    enablePullToRefresh: Boolean = false,
    onSwipedToRefresh: (() -> Unit)? = null,
    startIconTintColor: Color = CoreTheme.colors.secondary,
    titleColor: Color = CoreTheme.colors.secondary,
    content: @Composable ColumnScope.() -> Unit
) {
    ScreenColumn(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = verticalArrangement,
        horizontalAlignment = horizontalAlignment,
        isScrollable = isScrollable,
        isRefreshing = isRefreshing,
        isRefreshable = enablePullToRefresh,
        onRefresh = onSwipedToRefresh,
        topPadding = topPadding,
        bottomPadding = bottomPadding,
        startPadding = startPadding,
        endPadding = endPadding,
        toolbar = {
            // App bar
            ActionToolbar(
                title = title,
                showDivider = showDivider,
                startIcon = startIcon,
                showStartIcon = showStartIcon,
                titleColor = titleColor,
                startIconTintColor = startIconTintColor,
                onStartIconClick = onStartIconClick,
                actions = actions
            )
        },
        mainContent = content,
    )
}