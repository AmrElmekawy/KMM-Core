package com.superCommerceCore.base.presentation.components.navBar

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import com.superCommerceCore.base.presentation.theme.CoreTheme

@Composable
fun FlatNavBar(
    modifier: Modifier = Modifier,
    items: List<NavItemUIModel>,
    selectedRoute: String?,
    onItemClick: (NavItemUIModel,Int) -> Unit,
    barHeight: Dp = CoreTheme.spacings.navBarHeight,
) {

    // Bottom box
    Box(
        modifier = modifier
            .fillMaxWidth()
            .wrapContentHeight()
    ) {
        // Background
        NavBarBackground(
            height = barHeight,
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
        )

        // Render items if possible
        FlatNavBarItems(
            selectedRoute = selectedRoute,
            items = items,
            onItemClick = onItemClick,
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.TopCenter)
        )
    }
}