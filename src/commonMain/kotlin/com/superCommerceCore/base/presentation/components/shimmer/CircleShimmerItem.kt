package com.superCommerceCore.base.presentation.components.shimmer

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import com.superCommerceCore.base.presentation.theme.CoreTheme

@Composable
fun CircleShimmerItem(
    modifier: Modifier = Modifier,
    colors: List<Color>? = null
) {
    Box(
        modifier = modifier
            .clip(CoreTheme.shapes.circle)
            .shimmerLoadingAnimation(
                isLoadingCompleted = false,
                colors = colors
            )
    )
}