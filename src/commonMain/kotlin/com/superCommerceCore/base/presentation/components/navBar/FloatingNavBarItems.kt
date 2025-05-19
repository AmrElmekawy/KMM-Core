package com.superCommerceCore.base.presentation.components.navBar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.superCommerceCore.base.presentation.theme.CoreTheme

@Composable
fun FloatingNavBarItems(
    modifier: Modifier = Modifier,
    selectedRoute: String?,
    leftItems: List<NavItemUIModel>,
    middleItem: NavItemUIModel,
    rightItems: List<NavItemUIModel>,
    onItemClick: (NavItemUIModel) -> Unit,
) {
    // Container row
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.Bottom
    ) {
        // Render left items
        Row(
            modifier = Modifier.weight(2f),
            verticalAlignment = Alignment.Bottom
        ) {
            leftItems.forEach { item ->
                BottomNavItem(
                    modifier = Modifier.weight(1f),
                    item = item,
                    isSelected = item.route == selectedRoute,
                    onClick = {
                        onItemClick.invoke(item)
                    }
                )
            }
        }

        // Render middle item
        BottomNavItem(
            modifier = Modifier.weight(1f),
            item = middleItem,
            verticalSpacing = CoreTheme.spacings.paddingSmall,
            isSelected = middleItem.route == selectedRoute,
            onClick = {
                onItemClick.invoke(middleItem)
            }
        )

        // Render right items
        Row(
            modifier = Modifier.weight(2f),
            verticalAlignment = Alignment.Bottom
        ) {
            rightItems.forEach { item ->
                BottomNavItem(
                    modifier = Modifier.weight(1f),
                    item = item,
                    isSelected = item.route == selectedRoute,
                    onClick = {
                        onItemClick.invoke(item)
                    }
                )
            }
        }
    }
}