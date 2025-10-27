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
import platform.UIKit.UIColor
import platform.WebKit.WKWebView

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
    
    // For GIFs, we'll use WKWebView directly without loading the image first
    var isLoading by remember(url) { mutableStateOf(false) }
    var hasError by remember(url) { mutableStateOf(false) }
    
    Box(
        modifier = modifier
            .shadowIfNotNull(elevation, shape)
            .clipIfNotNull(shape)
            .backgroundIfNotNull(bgColor)
            .borderIfNotNull(border, shape)
    ) {
        // Show GIF using WKWebView for proper animation
        println("🎬 RemoteGifImage: Rendering GIF in WKWebView for URL: $url")
        UIKitView(
            modifier = Modifier.matchParentSize(),
            factory = {
                val webView = WKWebView()
                webView.setOpaque(false)
                webView.backgroundColor = UIColor.clearColor
                
                // Create HTML with the GIF
                val html = """
                    <html>
                    <head>
                        <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no">
                        <style>
                            body { 
                                margin: 0; 
                                padding: 0; 
                                background: transparent; 
                                display: flex;
                                align-items: center;
                                justify-content: center;
                            }
                            img { 
                                max-width: 100%; 
                                max-height: 100%; 
                                object-fit: cover;
                                display: block;
                            }
                        </style>
                    </head>
                    <body>
                        <img src="$url" alt="GIF" />
                    </body>
                    </html>
                """.trimIndent()
                
                webView.loadHTMLString(html, null)
                println("🎬 RemoteGifImage: WKWebView created and loaded GIF")
                webView
            },
            update = { webView ->
                // Update if needed
                println("🎬 RemoteGifImage: WKWebView updated")
            }
        )
    }
}


