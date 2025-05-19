package com.superCommerceCore.base.presentation.components.list

import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.superCommerceCore.base.presentation.components.progress.SmallProgressIndicator
import com.superCommerceCore.base.presentation.components.stateViews.EmptyStateView
import com.superCommerceCore.base.presentation.components.stateViews.ErrorStateView
import com.superCommerceCore.base.presentation.theme.CoreTheme

@Composable
fun <T> GenericScrollListItem(
    itemContent: ((@Composable (Int, T) -> Unit))? = null,
    headerContent: (@Composable () -> Unit)? = null,
    footerContent: (@Composable () -> Unit)? = null,
    mainContent: ((() -> Unit))? = null,
    items: List<T>,
    isRefreshing: Boolean = false,
    isLoading: Boolean = false,
    enablePagination: Boolean = false,
    isError: Boolean = false,
    errorParams: GenericListErrorParams = GenericListErrorParams(),
    emptyParams: GenericListEmptyParams = GenericListEmptyParams(),
    scrollState: ScrollState? = null,
    onReachEndOfList: () -> Unit = {},
    shimmerPaddingValues: Dp = 0.dp,
    shimmerItemContent: (@Composable () -> Unit)? = null,
    shimmerItemsCount: Int = 10,
    insideGenericList: Boolean = false,
) {
    // Prepare flags
    val showEmptyView = items.isEmpty() && isLoading.not() && isError.not()
    val showLoadingView = items.isEmpty() && isLoading && shimmerItemContent != null
    val showItemsView = showEmptyView.not() && isError.not() && (items.isEmpty() && isLoading).not()

    val endReached by remember {
        derivedStateOf {
            scrollState != null && scrollState.value == scrollState.maxValue
        }
    }

    // Show error state view if required
    if (insideGenericList.not()) {
        if (isError) {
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
        if (showEmptyView) {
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
        if (showLoadingView) {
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
        if (headerContent != null) {
            headerContent?.invoke()
        }

        // Render items
        items.forEachIndexed { index, item ->
            // Render list item
            itemContent?.invoke(index, item)

            // Handle load more pagination
            val isLastItem = index == items.lastIndex
            if (isLastItem && isLoading.not() && enablePagination && isRefreshing.not() && endReached) {
                onReachEndOfList()
            }
        }

        // Render main content if possible
        mainContent?.invoke()

        // Render footer if possible
        if (footerContent != null) {
            footerContent?.invoke()
        }

        // Render progress indicator if required
        if (items.isNotEmpty() && isLoading) {
            SmallProgressIndicator()
        }
    }
}