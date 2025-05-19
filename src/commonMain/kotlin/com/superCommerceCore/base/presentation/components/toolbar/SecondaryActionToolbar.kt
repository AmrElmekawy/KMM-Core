package  com.superCommerceCore.base.presentation.components.toolbar

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import com.superCommerceApp.app.CoreMR
import com.superCommerceCore.base.presentation.theme.CoreTheme
import dev.icerock.moko.resources.ImageResource

@Composable
fun SecondaryActionToolbar(
    modifier: Modifier = Modifier,
    horizontalPadding: Dp = CoreTheme.spacings.paddingMedium,
    title: String? = null,
    showDivider: Boolean = true,
    startIcon: ImageResource = CoreMR.images.ic_arrow_back,
    showStartIcon: Boolean = false,
    onStartIconClick: () -> Unit = {},
    actions: (@Composable () -> Unit)? = null
) {
    ActionToolbar(
        modifier = modifier,
        title = title,
        showDivider = showDivider,
        startIcon = startIcon,
        actions = actions,
        showStartIcon = showStartIcon,
        horizontalPadding = horizontalPadding,
        startIconTintColor = CoreTheme.colors.onSecondary,
        titleColor = CoreTheme.colors.onSecondary,
        backgroundColor = CoreTheme.colors.secondary,
        onStartIconClick = onStartIconClick
    )
}