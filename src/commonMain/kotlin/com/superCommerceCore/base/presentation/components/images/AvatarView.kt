package com.superCommerceCore.base.presentation.components.images

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import com.superCommerceCore.base.presentation.components.texts.SingleLineText
import com.superCommerceCore.base.presentation.theme.CoreTheme

/**
 * A small reusable avatar: shows the remote [url] image when it's a real http/`/`
 * path, otherwise a [color]-filled square with centered white [initials]. Recurs
 * across chat messages/header/activity and the Employees list.
 */
@Composable
fun AvatarView(
    initials: String,
    color: Color,
    modifier: Modifier = Modifier,
    url: String? = null,
    size: Dp = CoreTheme.spacings.iconLarge,
    shape: Shape = CoreTheme.shapes.xSmall,
    initialsColor: Color = Color.White,
    initialsStyle: TextStyle = CoreTheme.typography.bodySmall,
) {
    val isRemote = !url.isNullOrBlank() && (url.startsWith("http") || url.startsWith("/"))

    if (isRemote) {
        AppImage(
            url = url,
            shape = shape,
            contentScale = ContentScale.Crop,
            modifier = modifier.size(size),
        )
    } else {
        Box(
            modifier = modifier
                .size(size)
                .clip(shape)
                .background(color),
            contentAlignment = Alignment.Center,
        ) {
            SingleLineText(
                text = initials,
                color = initialsColor,
                style = initialsStyle.copy(fontWeight = FontWeight.Bold),
            )
        }
    }
}
