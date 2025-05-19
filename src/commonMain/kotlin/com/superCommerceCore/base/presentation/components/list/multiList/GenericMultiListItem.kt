package com.superCommerceCore.base.presentation.components.list.multiList

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.superCommerceCore.base.presentation.components.dividers.VerticalDivider
import com.superCommerceCore.base.presentation.components.list.GenericListEmptyParams
import com.superCommerceCore.base.presentation.components.list.GenericListErrorParams
import com.superCommerceCore.base.presentation.components.progress.SmallProgressIndicator
import com.superCommerceCore.base.presentation.components.stateViews.EmptyStateView
import com.superCommerceCore.base.presentation.components.stateViews.ErrorStateView
import com.superCommerceCore.base.presentation.theme.CoreTheme
import com.superCommerceCore.util.extensions.isNotNullOrEmpty
import com.superCommerceCore.util.extensions.itemIf

fun <T> LazyListScope.GenericMultiListItem(
    mainItemContent: ((@Composable (Int, T) -> Unit))? = null,
    secondaryItemContent: ((@Composable (Int, T) -> Unit))? = null,
    stickyHeaderContent: (@Composable () -> Unit)? = null,
    headerContent: (@Composable () -> Unit)? = null,
    footerContent: (@Composable () -> Unit)? = null,
    mainContent: ((() -> Unit))? = null,
    mainListItems: List<T>,
    secondaryListItems: List<T>,
    isRefreshing: Boolean = false,
    isLoading: Boolean = false,
    enablePagination: Boolean = false,
    isError: Boolean = false,
    errorParams: GenericListErrorParams = GenericListErrorParams(),
    emptyParams: GenericListEmptyParams = GenericListEmptyParams(),
    onReachEndOfList: () -> Unit = {},
    shimmerPaddingValues: Dp = 0.dp,
    shimmerItemContent: (@Composable () -> Unit)? = null,
    shimmerItemsCount: Int = 10,
    insideGenericList: Boolean = false,
) {
    // Prepare flags
    val showEmptyView = mainListItems.isEmpty() && isLoading.not() && isError.not()
    val showLoadingView = mainListItems.isEmpty() && isLoading && shimmerItemContent != null
    val showItemsView =
        showEmptyView.not() && isError.not() && (mainListItems.isEmpty() && isLoading).not()

    // Show error state view if required
    if (insideGenericList.not()) {
        itemIf(isError) {
            ErrorStateView(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(errorParams.errorViewPadding)
                    .background(CoreTheme.colors.white),
                title = errorParams.title,
                icon = errorParams.icon,
                subTitle = errorParams.subTitle,
                actionTitle = errorParams.actionTitle,
                onActionClick = errorParams.onActionClick,
                actionBtnWidth = errorParams.actionBtnWidth
            )
        }

        // Show empty state view if required
        itemIf(showEmptyView) {
            EmptyStateView(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(emptyParams.emptyViewPadding)
                    .background(CoreTheme.colors.white)
                    .padding(),
                title = emptyParams.title,
                icon = emptyParams.icon,
                subTitle = emptyParams.subTitle,
                actionTitle = emptyParams.actionTitle,
                onActionClick = emptyParams.onActionClick,
                isActionBtnFullWidth = emptyParams.isActionBtnFullWidth,
                actionBtnWidth = emptyParams.actionBtnWidth
            )
        }
        // Show loading view if required
        itemIf(showLoadingView) {
            Column(
                Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(shimmerPaddingValues),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                repeat(shimmerItemsCount) {
                    shimmerItemContent?.invoke()
                }
            }
        }
    }

    // Show items view if required
    if (showItemsView) {

        // Render header if possible
        itemIf(headerContent != null) {
            headerContent?.invoke()
        }

        // Render items
        itemsIndexed(mainListItems) { index, item ->
            // Render list item
            mainItemContent?.invoke(index, item)

            // Handle load more pagination
            val isLastItem = index == mainListItems.lastIndex
            if (isLastItem && isLoading.not() && enablePagination && isRefreshing.not()) {
                onReachEndOfList()
            }
        }

        // Show the divider between lists if the secondary list is not empty.
        if (secondaryListItems.isNotNullOrEmpty())
            item {
                VerticalDivider()
            }

        itemsIndexed(secondaryListItems) { index, item ->
            // Render list item
            secondaryItemContent?.invoke(index, item)

            // Handle load more pagination
            val isLastItem = index == secondaryListItems.lastIndex
            if (isLastItem && isLoading.not() && enablePagination && isRefreshing.not()) {
                onReachEndOfList()
            }
        }

        // Render main content if possible
        mainContent?.invoke()

        // Render footer if possible
        itemIf(footerContent != null) {
            footerContent?.invoke()
        }

        // Render progress indicator if required
        itemIf(mainListItems.isNotEmpty() && isLoading) {
            SmallProgressIndicator()
        }
    }
}