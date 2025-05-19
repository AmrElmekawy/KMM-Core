package com.superCommerceCore.base.presentation.components.tabsLayout

import androidx.compose.runtime.Composable
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import com.superCommerceCore.base.presentation.theme.CoreTheme

const val TABS_SCROLL_MIN_COUNT_BUTTONS = 3

@Composable
fun TabsButtonLayout(
    modifier: Modifier = Modifier,
    tabModels: List<TabItemModel>,
    currentPage: Int,
    showIndicator: Boolean = false,
    tabsScrollMinCount: Int = TABS_SCROLL_MIN_COUNT_BUTTONS,
    horizontalArrangement: Arrangement.Horizontal = Arrangement.Start,
    tabItemHorizontalArrangement: Arrangement.Horizontal = Arrangement.spacedBy(
        space = CoreTheme.spacings.tabTextPadding,
        alignment = Alignment.CenterHorizontally
    ),
    activeBgColor: Color = CoreTheme.colors.tapItem.activeBgColor,
    inactiveBgColor: Color = CoreTheme.colors.tapItem.inactiveBgColor,
    activeTextColor: Color = CoreTheme.colors.tapItem.activeTextColor,
    inactiveTextColor: Color = CoreTheme.colors.tapItem.inactiveTextColor,
    iconSize: Dp = CoreTheme.spacings.tabIconSize,
    shape: Shape? = null,
    onTabClicked: ((Int) -> Unit)? = null
) {

    var selectedTab by remember { mutableStateOf(currentPage) }

    val tabsCounts = tabModels.size
    val isRequiredScroll = tabsCounts > tabsScrollMinCount

    // init the tabLayout modifier
    val tabsLayoutModifier = if (isRequiredScroll) {
        modifier.horizontalScroll(rememberScrollState()).fillMaxWidth()
    } else {
        modifier.fillMaxWidth()
    }

    // Container row
    Row(
        horizontalArrangement = horizontalArrangement,
        modifier = tabsLayoutModifier
    ) {
        // init the tab item modifier
        val tabItemModifier = if (isRequiredScroll) {
            Modifier.fillMaxHeight()
                .defaultMinSize(minWidth = CoreTheme.spacings.tabItemMinWidth)
                .clip(CircleShape)
                .background(
                    color = CoreTheme.colors.primaryContainer,
                    shape = CircleShape
                )
        } else {
            Modifier.weight(1f)
                .clip(CircleShape)
                .background(
                    color = CoreTheme.colors.primaryContainer,
                    shape = CircleShape
                )
        }

        tabModels.forEachIndexed { index, tab ->
            TabItem(
                modifier = tabItemModifier,
                title = tab.title,
                showIndicator = showIndicator,
                horizontalArrangement = tabItemHorizontalArrangement,
                isSelected = index == selectedTab,
                activeBgColor = activeBgColor,
                inactiveBgColor = inactiveBgColor,
                shape = shape,
                activeTextColor = activeTextColor,
                inactiveTextColor = inactiveTextColor,
                iconSize = iconSize,
                onClick = {
                    if (onTabClicked != null) {
                        // Notify the listener
                        onTabClicked.invoke(index)
                        selectedTab = index
                    }
                }
            )
        }
    }
}