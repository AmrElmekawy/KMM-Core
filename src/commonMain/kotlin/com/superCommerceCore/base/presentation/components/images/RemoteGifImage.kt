package com.superCommerceCore.base.presentation.components.images

import androidx.compose.foundation.BorderStroke
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.DefaultAlpha
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.Dp
import com.superCommerceCore.base.presentation.theme.CoreTheme

/**
 * Platform-specific GIF image loader for remote URLs
 * 
 * This component handles animated GIFs from remote URLs.
 * - Android: Uses Coil 3 with GIF decoder
 * - iOS: Uses UIImageView with native GIF support
 * 
 * For static images or when GIF support is not critical, use AppImage instead.
 */
@Composable
expect fun RemoteGifImage(
    url: String,
    modifier: Modifier = Modifier,
    placeholderPainter: Painter? = null,
    placeholderVector: ImageVector? = null,
    errorPainter: Painter? = null,
    errorVector: ImageVector? = null,
    contentDescription: String? = null,
    alignment: Alignment = Alignment.Center,
    contentScale: ContentScale = ContentScale.FillBounds,
    alpha: Float = DefaultAlpha,
    colorFilter: ColorFilter? = null,
    shape: Shape? = null,
    border: BorderStroke? = null,
    elevation: Dp = CoreTheme.spacings.appImageElevation,
    bgColor: Color? = null,
    quality: FilterQuality = FilterQuality.Medium,
)

