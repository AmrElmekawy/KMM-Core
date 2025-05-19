package  com.superCommerceCore.base.presentation.components.containers

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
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
fun ToolbarScreenColumn(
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
    onSwipedToRefresh: (() -> Unit)? = null,
    topPadding: Dp = CoreTheme.spacings.screenPadding,
    bottomPadding: Dp = CoreTheme.spacings.screenPadding,
    startPadding: Dp = CoreTheme.spacings.screenPadding,
    endPadding: Dp = CoreTheme.spacings.screenPadding,
    titleStyle: TextStyle = CoreTheme.typography.toolbarTitle,
    content: @Composable ColumnScope.() -> Unit,
) {
    ScreenColumn(
        modifier = modifier.fillMaxSize(),
        topPadding = topPadding,
        bottomPadding = bottomPadding,
        startPadding = startPadding,
        endPadding = endPadding,
        verticalArrangement = verticalArrangement,
        horizontalAlignment = horizontalAlignment,
        isScrollable = isScrollable,
        isRefreshing = isRefreshing,
        isRefreshable = enablePullToRefresh,
        onRefresh = onSwipedToRefresh,
        toolbar = {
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
        },
        mainContent = content,
    )
}