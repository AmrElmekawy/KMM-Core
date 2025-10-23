package com.superCommerceCore.base.presentation.components.images

import android.os.Build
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.Dp
import coil.ImageLoader
import coil.compose.AsyncImage
import coil.decode.GifDecoder
import coil.decode.ImageDecoderDecoder
import coil.request.CachePolicy
import coil.request.ImageRequest
import com.superCommerceCore.base.presentation.theme.CoreTheme
import com.superCommerceCore.util.extensions.backgroundIfNotNull
import com.superCommerceCore.util.extensions.borderIfNotNull
import com.superCommerceCore.util.extensions.clipIfNotNull
import com.superCommerceCore.util.extensions.shadowIfNotNull

/**
 * Android implementation of RemoteGifImage
 * Uses Coil with GIF decoder to handle animated GIFs
 */
@Composable
actual fun RemoteGifImage(
    url: String,
    modifier: Modifier,
    placeholderPainter: Painter?,
    placeholderVector: ImageVector?,
    errorPainter: Painter?,
    errorVector: ImageVector?,
    contentDescription: String?,
    alignment: Alignment,
    contentScale: ContentScale,
    alpha: Float,
    colorFilter: ColorFilter?,
    shape: Shape?,
    border: BorderStroke?,
    elevation: Dp,
    bgColor: Color?,
    quality: FilterQuality,
) {
    val context = LocalContext.current
    
    // Create ImageLoader with GIF support
    val imageLoader = remember {
        ImageLoader.Builder(context)
            .components {
                // Use ImageDecoderDecoder for Android P+ (better performance)
                // Fall back to GifDecoder for older versions
                if (Build.VERSION.SDK_INT >= 28) {
                    add(ImageDecoderDecoder.Factory())
                } else {
                    add(GifDecoder.Factory())
                }
            }
            .build()
    }
    
    // Prepare painters
    val placeholder = placeholderPainter ?: placeholderVector?.let { rememberVectorPainter(it) }
    val error = errorPainter ?: errorVector?.let { rememberVectorPainter(it) }
    
    // Build the request
    val model = remember(url) {
        ImageRequest.Builder(context)
            .data(url)
            .diskCachePolicy(CachePolicy.ENABLED)
            .memoryCachePolicy(CachePolicy.ENABLED)
            .build()
    }
    
    // Render animated GIF
    AsyncImage(
        model = model,
        imageLoader = imageLoader,
        placeholder = placeholder,
        error = error ?: placeholder,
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

