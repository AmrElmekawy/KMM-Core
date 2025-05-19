package com.superCommerceCore.base.presentation.components.shimmer

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import com.superCommerceCore.base.presentation.theme.CoreTheme
import com.superCommerceCore.util.extensions.clipIfNotNull

@Composable
fun RectShimmerItem(
    modifier: Modifier = Modifier,
    width: Dp = CoreTheme.spacings.shimmerRectDefaultWidth,
    height: Dp = CoreTheme.spacings.shimmerRectDefaultHeight,
    shape: RoundedCornerShape? = null,
    colors: List<Color>? = null
) {
    Box(
        modifier = modifier
            .width(width)
            .height(height)
            .clipIfNotNull(shape)
            .shimmerLoadingAnimation(
                isLoadingCompleted = false,
                colors = colors
            )
    )
}
