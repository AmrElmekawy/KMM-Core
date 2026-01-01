package com.superCommerceCore.base.presentation.components.navBar

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import com.superCommerceCore.base.presentation.components.images.AppImage
import com.superCommerceCore.base.presentation.components.texts.SingleLineText
import com.superCommerceCore.base.presentation.theme.CoreTheme
import com.superCommerceCore.util.extensions.noRippleClickable
import com.superCommerceCore.util.extensions.orZero
import com.superCommerceCore.util.extensions.tintIfNotNull
import dev.icerock.moko.resources.compose.painterResource

@Composable
fun BottomNavItem(
    modifier: Modifier = Modifier,
    item: NavItemUIModel,
    isSelected: Boolean,
    onClick: () -> Unit,
    verticalSpacing: Dp = CoreTheme.spacings.paddingXSmall,
    inActiveStyle: TextStyle = CoreTheme.typography.inActiveNavBarItem,
    activeStyle: TextStyle = CoreTheme.typography.activeNavBarItem,
    activeColor: Color = CoreTheme.colors.activeNavBarItem,
    inActiveColor: Color = CoreTheme.colors.inActiveNavBarItem,
    badgeBackgroundColor: Color = CoreTheme.colors.red,
    badgeTextColor: Color = CoreTheme.colors.white,
) {
    // Prepare values
    val color = if (isSelected) activeColor else inActiveColor
    val titleStyle = if (isSelected) activeStyle else inActiveStyle

    val iconBoxModifier = if (isSelected) {
        Modifier
            .clip(shape = CoreTheme.shapes.xLarge)
            .background(CoreTheme.colors.white, shape = CoreTheme.shapes.xLarge)
    } else {
        Modifier
    }
    val iconSize = if (isSelected) CoreTheme.spacings.iconSmall else CoreTheme.spacings.iconSmall
    // Container column
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(verticalSpacing),
        modifier = modifier.noRippleClickable(onClick = onClick)
    ) {

        // Outer box to hold icon box and badge (no clipping)
        Box(
            modifier = Modifier
                .wrapContentSize()
                .defaultMinSize(
                    minWidth = CoreTheme.spacings.navBarBubbleWidth,
                    minHeight = CoreTheme.spacings.navBarBubbleHeight
                )
        ) {
            // Inner box for icon with background (clipped when selected)
            Box(
                modifier = iconBoxModifier
                    .align(Alignment.Center)
                    .defaultMinSize(
                        minWidth = CoreTheme.spacings.navBarBubbleWidth,
                        minHeight = CoreTheme.spacings.navBarBubbleHeight
                    )
            ) {
                // Icon
                AppImage(
                    modifier = Modifier
                        .size(iconSize)
                        .align(Alignment.Center),
                    url = item.tabIcon,
                    placeholderPainter = painterResource(item.defaultIcon),
                    contentDescription = item.title,
                    contentScale = ContentScale.FillBounds,
                    colorFilter = tintIfNotNull(color)
                )
            }

            // Badge outside the clipped box
            if (item.notificationCounter.orZero() > 0) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .size(CoreTheme.spacings.iconSmall)
                        .clip(CoreTheme.shapes.circle)
                        .background(badgeBackgroundColor, CircleShape)
                ) {
                    Text(
                        modifier = Modifier.align(Alignment.Center),
                        text = "${item.notificationCounter.orZero()}",
                        textAlign = TextAlign.Center,
                        color = badgeTextColor,
                        style = CoreTheme.typography.bodySmall
                    )
                }
            }
        }

        // Label
        SingleLineText(
            text = item.title,
            style = titleStyle,
            color = color
        )
    }
}