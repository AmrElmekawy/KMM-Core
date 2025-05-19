package com.superCommerceCore.base.presentation.components.progress

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.superCommerceCore.base.presentation.theme.CoreTheme
import androidx.compose.ui.graphics.Color

@Composable
fun PrimaryProgressIndicator(
    modifier: Modifier = Modifier,
    isBlocking: Boolean = false,
    color: Color = CoreTheme.colors.primaryProgressIndicator.progressColor
) {
    ProgressIndicator(
        modifier = modifier,
        isBlocking = isBlocking,
        color = color
    )
}