package com.superCommerceCore.base.presentation.components.navBar

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import com.superCommerceCore.base.presentation.theme.CoreTheme
import com.superCommerceCore.util.extensions.half
import com.superCommerceCore.util.extensions.middleSplit

@Composable
fun FloatingNavBar(
    modifier: Modifier = Modifier,
    items: List<NavItemUIModel>,
    selectedRoute: String?,
    onItemClick: (NavItemUIModel) -> Unit,
    barHeight: Dp = CoreTheme.spacings.navBarHeight,
    middleIconSize: Dp = CoreTheme.spacings.floatingNavBarMiddleItemSize
) {
    // Prepare items
    val data = remember(items) { items.middleSplit() }
    val leftItems = remember(data) { data?.first }
    val middleItem = remember(data) { data?.second }
    val rightItems = remember(data) { data?.third }

    // Prepare dimensions
    val fullBarHeight = barHeight + middleIconSize.half()

    // Bottom box
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(fullBarHeight)
    ) {
        // Background
        NavBarBackground(
            height = barHeight,
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
        )

        // Render items if possible
        if (leftItems != null && middleItem != null && rightItems != null) {
            FloatingNavBarItems(
                selectedRoute = selectedRoute,
                leftItems = leftItems,
                middleItem = middleItem,
                rightItems = rightItems,
                onItemClick = onItemClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.TopCenter)
            )
        }
    }
}