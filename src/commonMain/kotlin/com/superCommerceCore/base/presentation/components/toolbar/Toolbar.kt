package com.superCommerceCore.base.presentation.components.toolbar

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.superCommerceApp.app.CoreMR
import com.superCommerceCore.base.presentation.components.dividers.VerticalDivider
import com.superCommerceCore.base.presentation.components.texts.SingleLineText
import com.superCommerceCore.base.presentation.theme.CoreTheme
import com.superCommerceCore.util.extensions.noRippleClickable
import dev.icerock.moko.resources.ImageResource
import dev.icerock.moko.resources.compose.painterResource

@Composable
fun Toolbar(
    modifier: Modifier = Modifier,
    title: String? = null,
    startIcon: ImageResource = CoreMR.images.ic_arrow_back,
    endIcon: ImageResource = CoreMR.images.ic_close,
    showStartIcon: Boolean = false,
    showEndIcon: Boolean = false,
    startIconTintColor: Color = CoreTheme.colors.secondary,
    endIconTintColor: Color = CoreTheme.colors.secondary,
    titleColor: Color = CoreTheme.colors.black,
    titleStyle: TextStyle = CoreTheme.typography.toolbarTitle,
    backgroundColor: Color = Color.Transparent,
    onStartIconClick: () -> Unit = {},
    onEndIconClick: () -> Unit = {},
    showDivider: Boolean = false,
) {

    // init direction
    val layoutDirection = LocalLayoutDirection.current
    val isRtl = layoutDirection == LayoutDirection.Rtl

    // Container column
    Column(
        modifier = modifier
            .fillMaxWidth()
            .height(CoreTheme.spacings.toolbarHeight)
            .background(backgroundColor)
    ) {
        // Container box
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(start = CoreTheme.spacings.paddingMedium)
        ) {
            // show the title if exists
            if (title != null) {
                SingleLineText(
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .padding(horizontal = CoreTheme.spacings.toolbarTitlePadding),
                    text = title,
                    color = titleColor,
                    textAlign = TextAlign.Center,
                    style = titleStyle
                )
            }

            // draw the start action if available
            if (showStartIcon) {
                Box(
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .defaultMinSize(
                            minHeight = CoreTheme.spacings.toolbarIconMinSize,
                            minWidth = CoreTheme.spacings.toolbarIconMinSize
                        )
                        .noRippleClickable(onClick = onStartIconClick)
                        .graphicsLayer(scaleX = if (isRtl) -1f else 1f) // Flip in RTL mode
                ) {
                    Image(
                        painter = painterResource(startIcon),
                        alignment = Alignment.Center,
                        contentDescription = "Toolbar start icon",
                        modifier = Modifier.align(Alignment.CenterStart),
                        colorFilter = ColorFilter.tint(startIconTintColor)

                    )
                }
            }

            // draw the end action if available
            if (showEndIcon) {
                Box(
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .defaultMinSize(
                            minHeight = CoreTheme.spacings.toolbarIconMinSize,
                            minWidth = CoreTheme.spacings.toolbarIconMinSize
                        )
                        .noRippleClickable(onClick = onEndIconClick)
                ) {
                    Image(
                        painter = painterResource(endIcon),
                        alignment = Alignment.Center,
                        contentDescription = "Toolbar end icon",
                        modifier = Modifier.align(Alignment.CenterStart),
                        colorFilter = ColorFilter.tint(endIconTintColor)
                    )
                }
            }
        }

        // Render divider if required
        if (showDivider) {
            VerticalDivider()
        }
    }
}
