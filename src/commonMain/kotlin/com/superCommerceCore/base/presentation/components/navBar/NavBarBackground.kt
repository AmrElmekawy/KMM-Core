package com.superCommerceCore.base.presentation.components.navBar

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import com.superCommerceCore.base.presentation.components.dividers.VerticalDivider
import com.superCommerceCore.base.presentation.components.images.ColorImage
import com.superCommerceCore.base.presentation.theme.CoreTheme

@Composable
fun NavBarBackground(
    modifier: Modifier = Modifier,
    color: Color = CoreTheme.colors.navBarBg,
    height: Dp
) {
    // Background
    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        // Vertical line
        VerticalDivider()

        // Background image
        ColorImage(
            color = color,
            modifier = Modifier
                .fillMaxWidth()
                .height(height)
        )
    }
}