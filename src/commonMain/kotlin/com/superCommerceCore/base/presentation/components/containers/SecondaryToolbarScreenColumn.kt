package  com.superCommerceCore.base.presentation.components.containers

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import com.superCommerceApp.app.CoreMR
import com.superCommerceCore.base.presentation.components.toolbar.SecondaryToolbar
import com.superCommerceCore.base.presentation.theme.CoreTheme
import dev.icerock.moko.resources.ImageResource


@Composable
fun SecondaryToolbarScreenColumn(
    modifier: Modifier = Modifier,
    verticalArrangement: Arrangement.Vertical = Arrangement.Top,
    horizontalAlignment: Alignment.Horizontal = Alignment.Start,
    title: String = "",
    showBack: Boolean = false,
    topPadding: Dp = CoreTheme.spacings.screenPadding,
    bottomPadding: Dp = CoreTheme.spacings.screenPadding,
    startPadding: Dp = CoreTheme.spacings.screenPadding,
    endPadding: Dp = CoreTheme.spacings.screenPadding,
    onBackClick: () -> Unit = {},
    showClose: Boolean = false,
    showEndIcon: Boolean = false,
    endIcon: ImageResource = CoreMR.images.ic_arrow_back,
    onEndIconClicked: () -> Unit = {},
    onCloseClick: () -> Unit = {},
    showToolbarDivider: Boolean = false,
    isScrollable: Boolean = false,
    isRefreshing: Boolean = false,
    enablePullToRefresh: Boolean = false,
    onSwipedToRefresh: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    // Prepare toolbar attrs
    // TODO will handle the close icon
    val startIcon = if (showClose) CoreMR.images.ic_arrow_back else CoreMR.images.ic_arrow_back
    val showStartIcon = showBack || showClose
    val onStartIconClick = if (showClose) onCloseClick else onBackClick

    // Render screen column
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
            SecondaryToolbar(
                title = title,
                startIcon = startIcon,
                showStartIcon = showStartIcon,
                onStartIconClick = onStartIconClick,
                showEndIcon = showEndIcon,
                endIcon = endIcon,
                onEndIconClick = onEndIconClicked,
                showDivider = showToolbarDivider
            )
        },
        mainContent = content,
    )
}