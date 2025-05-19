package  com.superCommerceCore.base.presentation.components.toolbar

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.sp
import com.superCommerceApp.app.CoreMR
import com.superCommerceCore.base.presentation.components.dividers.VerticalDivider
import com.superCommerceCore.base.presentation.components.texts.SingleLineText
import com.superCommerceCore.base.presentation.theme.CoreTheme
import com.superCommerceCore.util.extensions.noRippleClickable
import dev.icerock.moko.resources.ImageResource
import dev.icerock.moko.resources.compose.painterResource

@Composable
fun ActionToolbar(
    modifier: Modifier = Modifier,
    title: String? = null,
    showDivider: Boolean = true,
    startIcon: ImageResource = CoreMR.images.ic_arrow_back,
    actions: (@Composable () -> Unit)? = null,
    showStartIcon: Boolean = false,
    horizontalPadding: Dp = CoreTheme.spacings.paddingMedium,
    startIconTintColor: Color = CoreTheme.colors.secondary,
    titleColor: Color = CoreTheme.colors.secondary,
    backgroundColor: Color = Color.Transparent,
    onStartIconClick: () -> Unit = {}
) {
    // init direction
    val layoutDirection = LocalLayoutDirection.current
    val isRtl = layoutDirection == LayoutDirection.Rtl

    // Container box
    Box(
        Modifier
            .fillMaxWidth()
            .height(CoreTheme.spacings.toolbarHeight)
            .background(backgroundColor)
            .then(modifier)
    ) {
        // Render divider if required
        if (showDivider) {
            VerticalDivider(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomCenter)
            )
        }

        // show the title if exists
        if (title != null)
            SingleLineText(
                modifier = Modifier.align(Alignment.Center),
                text = title,
                color = titleColor,
                textAlign = TextAlign.Center,
                style = CoreTheme.typography.headline.copy(fontSize = 18.sp)
            )

        // draw the start action if available
        if (showStartIcon)
            Box(
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .padding(start = horizontalPadding)
                    .defaultMinSize(
                        minHeight = CoreTheme.spacings.toolbarIconMinSize,
                        minWidth = CoreTheme.spacings.toolbarIconMinSize
                    )
                    .noRippleClickable(onClick = onStartIconClick)
                    .graphicsLayer(scaleX = if (isRtl) -1f else 1f) // Flip in RTL mode
            ) {
                Image(
                    modifier = Modifier.align(Alignment.CenterStart),
                    painter = painterResource(startIcon),
                    alignment = Alignment.Center,
                    contentDescription = "Toolbar start icon",
                    colorFilter = ColorFilter.tint(startIconTintColor)
                )
            }

        // draw the end actions if available
        actions?.let {
            Box(
                modifier = Modifier
                    .wrapContentSize()
                    .align(Alignment.CenterEnd)
                    .padding(end = horizontalPadding)
            ) {
                it.invoke()
            }
        }
    }
}