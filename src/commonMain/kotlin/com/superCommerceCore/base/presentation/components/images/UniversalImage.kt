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
import com.superCommerceCore.base.presentation.models.ImageUIModel
import com.superCommerceCore.base.presentation.theme.CoreTheme

/**
 * Universal Image Loader - Supports all formats including GIFs
 * 
 * This component automatically detects the image format and uses the appropriate loader:
 * - GIF files (.gif): Uses RemoteGifImage (platform-specific GIF support)
 * - Other formats (.jpg, .png, .webp): Uses AppImage (Coil 3)
 * 
 * Usage:
 * ```kotlin
 * UniversalImage(
 *     url = "https://example.com/image.gif",  // Works!
 *     url = "https://example.com/image.jpg",  // Works!
 *     placeholderPainter = painterResource(MR.images.ic_placeholder)
 * )
 * ```
 * 
 * **Platform Support:**
 * - Android: Full GIF support via Coil GIF decoder
 * - iOS: Full GIF support via native UIImageView
 */
@Composable
fun UniversalImage(
    modifier: Modifier = Modifier,
    url: String? = null,
    image: ImageUIModel? = null,
    placeholderPainter: Painter? = null,
    placeholderVector: ImageVector? = null,
    errorPainter: Painter? = null,
    errorVector: ImageVector? = null,
    fallbackPainter: Painter? = null,
    fallbackVector: ImageVector? = null,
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
    crossFade: Boolean = true,
    crossFadeDuration: Int = DEFAULT_IMAGE_CROSS_FADE_DURATION,
) {
    val imageUrl = url ?: image?.url
    
    // Check if URL is a GIF
    val isGif = imageUrl?.endsWith(".gif", ignoreCase = true) == true
    
    println("🎬 UniversalImage: URL=$imageUrl, isGif=$isGif")
    
    if (isGif && imageUrl.isNotEmpty()) {
        // Use platform-specific GIF loader
        println("🎬 UniversalImage: Using RemoteGifImage for GIF")
        RemoteGifImage(
            url = imageUrl,
            modifier = modifier,
            placeholderPainter = placeholderPainter,
            placeholderVector = placeholderVector,
            errorPainter = errorPainter,
            errorVector = errorVector,
            contentDescription = contentDescription,
            alignment = alignment,
            contentScale = contentScale,
            alpha = alpha,
            colorFilter = colorFilter,
            shape = shape,
            border = border,
            elevation = elevation,
            bgColor = bgColor,
            quality = quality,
        )
    } else {
        // Use regular AppImage for non-GIF formats
        println("🎬 UniversalImage: Using AppImage for non-GIF")
        AppImage(
            modifier = modifier,
            url = url,
            image = image,
            placeholderPainter = placeholderPainter,
            placeholderVector = placeholderVector,
            errorPainter = errorPainter,
            errorVector = errorVector,
            fallbackPainter = fallbackPainter,
            fallbackVector = fallbackVector,
            contentDescription = contentDescription,
            alignment = alignment,
            contentScale = contentScale,
            alpha = alpha,
            colorFilter = colorFilter,
            shape = shape,
            border = border,
            elevation = elevation,
            bgColor = bgColor,
            quality = quality,
            crossFade = crossFade,
            crossFadeDuration = crossFadeDuration,
        )
    }
}

