package com.superCommerceCore.base.presentation.components.list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.material.CircularProgressIndicator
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
import androidx.compose.ui.unit.dp
import com.superCommerceCore.base.presentation.components.stateViews.EmptyStateView
import com.superCommerceCore.base.presentation.components.stateViews.ErrorStateView
import com.superCommerceCore.base.presentation.theme.CoreTheme
import com.superCommerceCore.util.extensions.pullRefreshIf
import kotlinx.coroutines.flow.distinctUntilChanged

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun <T> GenericList(
    modifier: Modifier = Modifier,
    items: List<T>,
    listType: GenericListType,
    itemContent: (@Composable (Int, T) -> Unit),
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
    val showEmptyView = items.isEmpty() && isLoading.not() && isError.not() && forceShowEmpty
    val showLoadingView = items.isEmpty() && isLoading && shimmerItemContent != null
    val showItemsView = items.isNotEmpty() || !isLoading || !isError

    // init grid state
    val gridState = rememberLazyGridState()
    val listState = rememberLazyListState()

    // Detect if the user is actively scrolling
    val isScrolling = remember {
        derivedStateOf {
            when (listType) {
                GenericListType.GRID_VERTICAL, GenericListType.GRID_HORIZONTAL -> gridState.isScrollInProgress
                else -> listState.isScrollInProgress
            }
        }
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

    // Handle pagination through scroll position
    if (enablePagination && !isLoading && items.isNotEmpty()) {
        when (listType) {
            GenericListType.GRID_VERTICAL, GenericListType.GRID_HORIZONTAL -> {
                LaunchedEffect(gridState) {
                    snapshotFlow {
                        val layoutInfo = gridState.layoutInfo
                        val totalItemsCount = layoutInfo.totalItemsCount
                        val lastVisibleItemIndex =
                            layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: 0

                        // Trigger pagination when we're 5 items from the end
                        lastVisibleItemIndex >= totalItemsCount - 5
                    }
                        .distinctUntilChanged() // Only trigger once when condition changes
                        .collect { isNearEnd ->
                            if (isNearEnd) {
                                onReachEndOfList()
                            }
                        }
                }
            }

            else -> {
                LaunchedEffect(listState) {
                    snapshotFlow {
                        val layoutInfo = listState.layoutInfo
                        val totalItemsCount = layoutInfo.totalItemsCount
                        val lastVisibleItemIndex =
                            layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: 0

                        // Trigger pagination when we're 5 items from the end
                        lastVisibleItemIndex >= totalItemsCount - 5
                    }
                        .distinctUntilChanged() // Only trigger once when condition changes
                        .collect { isNearEnd ->
                            if (isNearEnd) {
                                onReachEndOfList()
                            }
                        }
                }
            }
        }
    }

    // Track visible items
    LaunchedEffect(Unit) {
        when (listType) {
            GenericListType.GRID_VERTICAL, GenericListType.GRID_HORIZONTAL -> {
                snapshotFlow { gridState.firstVisibleItemIndex }
                    .collect { currentVisibleItem(it) }
            }

            else -> {
                snapshotFlow { listState.firstVisibleItemIndex }
                    .collect { currentVisibleItem(it) }
            }
        }
    }

    // Container box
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
            when (listType) {
                GenericListType.VERTICAL -> LazyColumn(
                    state = listState,
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(spacedBy),
                    contentPadding = contentPadding
                ) {
                    // Render generic list item
                    GenericListItem(
                        itemContent = itemContent,
                        stickyHeaderContent = stickyHeaderContent,
                        headerContent = headerContent,
                        footerContent = footerContent,
                        items = items,
                        isRefreshing = isRefreshing,
                        isLoading = isLoading,
                        enablePagination = false, // Let the parent handle pagination
                        onReachEndOfList = {},
                        isError = isError,
                        emptyParams = emptyParams,
                        errorParams = errorParams,
                        insideGenericList = true
                    )
                }

                GenericListType.HORIZONTAL -> LazyRow(
                    state = listState,
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(spacedBy),
                    contentPadding = contentPadding
                ) {
                    // Render generic list item
                    GenericListItem(
                        itemContent = itemContent,
                        stickyHeaderContent = stickyHeaderContent,
                        headerContent = headerContent,
                        footerContent = footerContent,
                        items = items,
                        isRefreshing = isRefreshing,
                        isLoading = isLoading,
                        enablePagination = false, // Let the parent handle pagination
                        onReachEndOfList = {},
                        isError = isError,
                        emptyParams = emptyParams,
                        errorParams = errorParams,
                        insideGenericList = true
                    )
                }

                GenericListType.GRID_VERTICAL -> LazyVerticalGrid(
                    modifier = Modifier.fillMaxWidth(),
                    state = gridState,
                    verticalArrangement = Arrangement.spacedBy(spacedBy),
                    horizontalArrangement = Arrangement.spacedBy(spacedBy),
                    columns = GridCells.Fixed(spanCount),
                    contentPadding = contentPadding
                ) {
                    // Render generic collection item
                    GenericCollectionItem(
                        itemContent = itemContent,
                        headerContent = headerContent,
                        footerContent = footerContent,
                        spanCount = spanCount,
                        items = items,
                        isRefreshing = isRefreshing,
                        isLoading = isLoading,
                        enablePagination = false, // Let the parent handle pagination
                        onReachEndOfList = {}
                    )
                }

                GenericListType.GRID_HORIZONTAL -> LazyHorizontalGrid(
                    modifier = Modifier.fillMaxWidth(),
                    state = gridState,
                    rows = GridCells.Fixed(spanCount),
                    contentPadding = contentPadding
                ) {
                    // Render generic collection item
                    GenericCollectionItem(
                        itemContent = itemContent,
                        headerContent = headerContent,
                        footerContent = footerContent,
                        spanCount = spanCount,
                        items = items,
                        isRefreshing = isRefreshing,
                        isLoading = isLoading,
                        enablePagination = false, // Let the parent handle pagination
                        onReachEndOfList = {}
                    )
                }

                GenericListType.STAGGERED_GRID_VERTICAL -> LazyVerticalStaggeredGrid(
                    modifier = Modifier.fillMaxWidth(),
                    columns = StaggeredGridCells.Fixed(spanCount),
                    contentPadding = contentPadding
                ) {
                    // Render generic staggered grid item
                    GenericStaggeredGridItem(
                        itemContent = itemContent,
                        headerContent = headerContent,
                        footerContent = footerContent,
                        items = items,
                        isRefreshing = isRefreshing,
                        isLoading = isLoading,
                        enablePagination = false, // Let the parent handle pagination
                        onReachEndOfList = {}
                    )
                }

                GenericListType.STAGGERED_GRID_HORIZONTAL -> LazyHorizontalStaggeredGrid(
                    modifier = Modifier.fillMaxWidth(),
                    rows = StaggeredGridCells.Fixed(spanCount),
                    contentPadding = contentPadding
                ) {
                    // Render generic staggered grid item
                    GenericStaggeredGridItem(
                        itemContent = itemContent,
                        headerContent = headerContent,
                        footerContent = footerContent,
                        items = items,
                        isRefreshing = isRefreshing,
                        isLoading = isLoading,
                        enablePagination = false, // Let the parent handle pagination
                        onReachEndOfList = {}
                    )
                }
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

        // Show loading indicator at the bottom during pagination
        if (isLoading && items.isNotEmpty() && enablePagination) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .align(Alignment.BottomCenter),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    color = CoreTheme.colors.pullRefreshIndicator,
                    modifier = Modifier.size(24.dp)
                )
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