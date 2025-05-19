package com.superCommerceCore.base.presentation.components.list.multiList

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.pullrefresh.PullRefreshIndicator
import androidx.compose.material.pullrefresh.rememberPullRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import com.superCommerceCore.base.presentation.components.list.GenericListEmptyParams
import com.superCommerceCore.base.presentation.components.list.GenericListErrorParams
import com.superCommerceCore.base.presentation.components.stateViews.EmptyStateView
import com.superCommerceCore.base.presentation.components.stateViews.ErrorStateView
import com.superCommerceCore.base.presentation.theme.CoreTheme
import com.superCommerceCore.util.extensions.pullRefreshIf

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun <T> GenericMultiList(
    modifier: Modifier = Modifier,
    mainListItems: List<T>,
    secondaryListItems: List<T>,
    mainItemContent: (@Composable (Int, T) -> Unit),
    secondaryItemContent: (@Composable (Int, T) -> Unit),
    stickyHeaderContent: (@Composable () -> Unit)? = null,
    headerContent: (@Composable () -> Unit)? = null,
    footerContent: (@Composable () -> Unit)? = null,
    shimmerItemContent: (@Composable () -> Unit)? = null,
    shimmerItemsCount: Int = 10,
    spanCount: Int = 2,
    enablePullToRefresh: Boolean = true,
    isRefreshing: Boolean = false,
    isLoading: Boolean = false,
    enablePagination: Boolean = false,
    isError: Boolean = false,
    errorParams: GenericListErrorParams = GenericListErrorParams(),
    emptyParams: GenericListEmptyParams = GenericListEmptyParams(),
    spacedBy: Dp = CoreTheme.spacings.noSpacing,
    onReachEndOfList: () -> Unit = {},
    onRefreshCalled: () -> Unit = {},
    onScrolled: (isScrolled: Boolean) -> Unit = {},
    currentVisibleItem: (Int) -> Unit = {},
    contentPadding: PaddingValues = PaddingValues(),
    forceShowEmpty: Boolean = true,
) {
    // Prepare flags
    val showEmptyView = mainListItems.isEmpty() && isLoading.not() && isError.not() && forceShowEmpty
    val showLoadingView = mainListItems.isEmpty() && isLoading && shimmerItemContent != null
    val showItemsView = mainListItems.isNotEmpty() || !isLoading || !isError

    // init grid state
    val gridState = rememberLazyGridState()

    // Detect if the user is actively scrolling
    val isScrolling = remember {
        derivedStateOf { gridState.isScrollInProgress }
    }

    // Callback for scrolling state changes
    LaunchedEffect(isScrolling.value) {
        onScrolled(isScrolling.value)
    }

    // Init pull to refresh state
    val pullRefreshState = rememberPullRefreshState(
        refreshing = isRefreshing,
        onRefresh = {
            if (enablePullToRefresh) onRefreshCalled.invoke()
        }
    )

    // Handle scroll events
    val scrollState = rememberLazyListState()
    LaunchedEffect(scrollState) {
        snapshotFlow { scrollState.isScrollInProgress }
            .collect {
                if (showEmptyView.not() && showLoadingView.not())
                    onScrolled.invoke(it)
            }.also {
                snapshotFlow { scrollState.firstVisibleItemIndex }
                    .collect {
                        currentVisibleItem.invoke(it)
                    }
            }
    }

    // Container column
    Box(
        modifier = modifier.pullRefreshIf(
            condition = enablePullToRefresh,
            state = pullRefreshState
        )
    ) {

        // Show error state view if required
        if (isError) {
            ErrorStateView(
                title = errorParams.title,
                icon = errorParams.icon,
                subTitle = errorParams.subTitle,
                actionTitle = errorParams.actionTitle,
                onActionClick = errorParams.onActionClick,
                actionBtnWidth = errorParams.actionBtnWidth,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(contentPadding)
            )
        }

        // Show empty state view if required
        if (showEmptyView) {
            EmptyStateView(
                title = emptyParams.title,
                icon = emptyParams.icon,
                subTitle = emptyParams.subTitle,
                actionTitle = emptyParams.actionTitle,
                onActionClick = emptyParams.onActionClick,
                isActionBtnFullWidth = emptyParams.isActionBtnFullWidth,
                actionBtnWidth = emptyParams.actionBtnWidth,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(contentPadding)
            )
        }

        // Render list based on list type
        if (showItemsView) {
            LazyColumn(
                state = scrollState,
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(spacedBy),
                contentPadding = contentPadding
            ) {
                // Render generic list item
                GenericMultiListItem(
                    stickyHeaderContent = stickyHeaderContent,
                    headerContent = headerContent,
                    footerContent = footerContent,
                    mainListItems = mainListItems,
                    secondaryListItems = secondaryListItems,
                    mainItemContent = mainItemContent,
                    secondaryItemContent = secondaryItemContent,
                    isRefreshing = isRefreshing,
                    isLoading = isLoading,
                    enablePagination = enablePagination,
                    onReachEndOfList = onReachEndOfList,
                    isError = isError,
                    emptyParams = emptyParams,
                    errorParams = errorParams,
                    insideGenericList = true
                )
            }
        }

        // Show shimmer loading if required
        if (showLoadingView) {
            Column(
                verticalArrangement = Arrangement.spacedBy(spacedBy),
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(contentPadding)
            ) {
                repeat(shimmerItemsCount) {
                    shimmerItemContent?.invoke()
                }
            }
        }

        // Render pull to refresh indicator if required
        if (enablePullToRefresh) {
            // Render pull refresh indicator
            if (pullRefreshState != null) {
                PullRefreshIndicator(
                    modifier = Modifier.align(Alignment.TopCenter),
                    refreshing = isRefreshing,
                    state = pullRefreshState,
                    contentColor = CoreTheme.colors.pullRefreshIndicator,
                    backgroundColor = CoreTheme.colors.pullRefreshIndicatorBackground
                )
            }
        }
    }
}