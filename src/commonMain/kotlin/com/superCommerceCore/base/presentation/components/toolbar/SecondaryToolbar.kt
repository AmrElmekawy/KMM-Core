package  com.superCommerceCore.base.presentation.components.toolbar

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.superCommerceApp.app.CoreMR
import com.superCommerceCore.base.presentation.theme.CoreTheme
import dev.icerock.moko.resources.ImageResource

@Composable
fun SecondaryToolbar(
    modifier: Modifier = Modifier,
    title: String? = null,
    startIcon: ImageResource = CoreMR.images.ic_arrow_back,
    endIcon: ImageResource = CoreMR.images.ic_arrow_back,
    showStartIcon: Boolean = false,
    showEndIcon: Boolean = false,
    onStartIconClick: () -> Unit = {},
    onEndIconClick: () -> Unit = {},
    showDivider: Boolean = false,
) {
    Toolbar(
        modifier = modifier,
        title = title,
        startIcon = startIcon,
        endIcon = endIcon,
        showStartIcon = showStartIcon,
        showEndIcon = showEndIcon,
        onStartIconClick = onStartIconClick,
        onEndIconClick = onEndIconClick,
        titleStyle = CoreTheme.typography.toolbarTitle,
        titleColor = CoreTheme.colors.onSecondary,
        startIconTintColor = CoreTheme.colors.onSecondary,
        endIconTintColor = CoreTheme.colors.onSecondary,
        backgroundColor = CoreTheme.colors.secondary,
        showDivider = showDivider
    )
}