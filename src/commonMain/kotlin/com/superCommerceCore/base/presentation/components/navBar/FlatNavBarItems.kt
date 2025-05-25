package com.superCommerceCore.base.presentation.components.navBar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.superCommerceCore.base.presentation.theme.CoreTheme

@Composable
fun FlatNavBarItems(
    modifier: Modifier = Modifier,
    selectedRoute: String?,
    items: List<NavItemUIModel>,
    onItemClick: (NavItemUIModel, Int) -> Unit,
) {
    // Container row
    Row(
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = CoreTheme.spacings.paddingSmall)
    ) {
        // Render left items
        items.forEachIndexed { index, item ->
            BottomNavItem(
                modifier = Modifier.weight(1f),
                item = item,
                activeColor = MaterialTheme.colorScheme.primary,
                isSelected = item.route == selectedRoute,
                onClick = { onItemClick.invoke(item, index) }
            )
        }
    }
}