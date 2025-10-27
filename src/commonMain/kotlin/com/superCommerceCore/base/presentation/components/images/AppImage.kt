package com.superCommerceCore.base.presentation.components.images

import androidx.compose.foundation.BorderStroke
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.DefaultAlpha
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.Dp
import coil3.compose.AsyncImage
import coil3.compose.LocalPlatformContext
import coil3.request.CachePolicy
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.superCommerceCore.base.presentation.models.ImageUIModel
import com.superCommerceCore.base.presentation.theme.CoreTheme
import com.superCommerceCore.util.applyIf
import com.superCommerceCore.util.extensions.backgroundIfNotNull
import com.superCommerceCore.util.extensions.borderIfNotNull
import com.superCommerceCore.util.extensions.clipIfNotNull
import com.superCommerceCore.util.extensions.shadowIfNotNull

internal const val DEFAULT_IMAGE_CROSS_FADE_DURATION = 200

@Composable
fun AppImage(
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
    // Prepare painters
    val placeholder = placeholderPainter ?: placeholderVector?.let { rememberVectorPainter(it) }
    val error = errorPainter ?: errorVector?.let { rememberVectorPainter(it) }
    val fallback = fallbackPainter ?: fallbackVector?.let { rememberVectorPainter(it) }


    // Build the model
    val context = LocalPlatformContext.current
    val imageUrl = url ?: image?.getData()
    
    val model = remember(imageUrl) {
        ImageRequest.Builder(context)
            .data(imageUrl)
            .diskCachePolicy(CachePolicy.ENABLED)
            .memoryCachePolicy(CachePolicy.ENABLED)
            .applyIf(crossFade) { crossfade(crossFadeDuration) }
            // Coil 3 automatically handles GIFs, no need for explicit decoder
            .build()
    }

    // Render image (supports static images, GIFs, and animated formats)
    AsyncImage(
        model = model,
        placeholder = placeholder,
        error = error ?: placeholder,
        fallback = fallback ?: placeholder,
        filterQuality = quality,
        contentScale = contentScale,
        contentDescription = contentDescription,
        alignment = alignment,
        alpha = alpha,
        colorFilter = colorFilter,
        modifier = modifier
            .shadowIfNotNull(elevation, shape)
            .clipIfNotNull(shape)
            .backgroundIfNotNull(bgColor)
            .borderIfNotNull(border, shape)
    )
}