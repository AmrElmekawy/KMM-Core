@file:OptIn(ExperimentalForeignApi::class)

package com.superCommerceCore.base.presentation.components.images

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import androidx.compose.ui.interop.UIKitView
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.Dp
import com.superCommerceCore.base.presentation.theme.CoreTheme
import com.superCommerceCore.util.extensions.backgroundIfNotNull
import com.superCommerceCore.util.extensions.borderIfNotNull
import com.superCommerceCore.util.extensions.clipIfNotNull
import com.superCommerceCore.util.extensions.shadowIfNotNull
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.withContext
import platform.Foundation.NSData
import platform.Foundation.NSURL
import platform.Foundation.dataWithContentsOfURL
import platform.UIKit.UIImage
import platform.UIKit.UIImageView
import platform.UIKit.UIViewContentMode

/**
 * iOS implementation of RemoteGifImage
 * Uses UIImageView with native GIF support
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
    // Prepare painters
    val placeholder = placeholderPainter ?: placeholderVector?.let { rememberVectorPainter(it) }
    val error = errorPainter ?: errorVector?.let { rememberVectorPainter(it) }
    
    var gifImage by remember(url) { mutableStateOf<UIImage?>(null) }
    var isLoading by remember(url) { mutableStateOf(true) }
    var hasError by remember(url) { mutableStateOf(false) }
    
    // Load GIF asynchronously
    LaunchedEffect(url) {
        println("🎬 RemoteGifImage: Starting to load GIF from: $url")
        isLoading = true
        hasError = false
        
        try {
            val image = withContext(Dispatchers.IO) {
                loadGifFromUrl(url)
            }
            gifImage = image
            isLoading = false
            println("🎬 RemoteGifImage: GIF loaded successfully: ${image != null}")
        } catch (e: Exception) {
            println("❌ RemoteGifImage: Error loading GIF: ${e.message}")
            hasError = true
            isLoading = false
        }
    }
    
    Box(
        modifier = modifier
            .shadowIfNotNull(elevation, shape)
            .clipIfNotNull(shape)
            .backgroundIfNotNull(bgColor)
            .borderIfNotNull(border, shape)
    ) {
        when {
            isLoading && placeholder != null -> {
                // Show placeholder while loading
                Image(
                    painter = placeholder,
                    contentDescription = contentDescription,
                    contentScale = contentScale,
                    alignment = alignment,
                    alpha = alpha,
                    colorFilter = colorFilter,
                    modifier = Modifier.matchParentSize()
                )
            }
            hasError && error != null -> {
                // Show error image
                Image(
                    painter = error,
                    contentDescription = contentDescription,
                    contentScale = contentScale,
                    alignment = alignment,
                    alpha = alpha,
                    colorFilter = colorFilter,
                    modifier = Modifier.matchParentSize()
                )
            }
            gifImage != null -> {
                // Show GIF using UIImageView
                println("🎬 RemoteGifImage: Rendering GIF in UIImageView")
                UIKitView(
                    modifier = Modifier.matchParentSize(),
                    factory = {
                        UIImageView().apply {
                            this.contentMode = when (contentScale) {
                                ContentScale.Fit -> UIViewContentMode.UIViewContentModeScaleAspectFit
                                ContentScale.Crop -> UIViewContentMode.UIViewContentModeScaleAspectFill
                                ContentScale.FillBounds -> UIViewContentMode.UIViewContentModeScaleToFill
                                ContentScale.Inside -> UIViewContentMode.UIViewContentModeCenter
                                else -> UIViewContentMode.UIViewContentModeScaleAspectFit
                            }
                            this.clipsToBounds = true
                            this.image = gifImage
                            println("🎬 RemoteGifImage: UIImageView created with image: ${gifImage != null}")
                        }
                    },
                    update = { imageView ->
                        imageView.image = gifImage
                        println("🎬 RemoteGifImage: UIImageView updated with image: ${gifImage != null}")
                    }
                )
            }
        }
    }
}

/**
 * Load GIF from URL using native iOS APIs
 * iOS UIImage automatically handles GIF animation when created from data
 */
private fun loadGifFromUrl(urlString: String): UIImage? {
    return try {
        println("🔄 Loading GIF from URL: $urlString")
        val nsUrl = NSURL.URLWithString(urlString) ?: return null
        val data = NSData.dataWithContentsOfURL(nsUrl) ?: return null
        
        // UIImage.imageWithData automatically handles GIF animation on iOS
        val image = UIImage.imageWithData(data)
        println("✅ GIF loaded successfully: ${image != null}")
        image
    } catch (e: Exception) {
        println("❌ Failed to load GIF from URL: ${e.message}")
        null
    }
}

