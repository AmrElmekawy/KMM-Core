package com.superCommerceCore.base.presentation.components.list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.pullrefresh.rememberPullRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import com.superCommerceCore.base.presentation.components.stateViews.EmptyStateView
import com.superCommerceCore.base.presentation.components.stateViews.ErrorStateView
import com.superCommerceCore.base.presentation.theme.CoreTheme
import com.superCommerceCore.util.extensions.pullRefreshIf

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun ContainerList(
    modifier: Modifier = Modifier,
    mainContent: (LazyListScope.() -> Unit),
    shimmerContent: (@Composable () -> Unit)? = null,
    shimmerCount: Int = 10,
    shimmerSpacing: Dp = CoreTheme.spacings.paddingLarge,
    enablePullToRefresh: Boolean = true,
    isRefreshing: Boolean = false,
    isLoading: Boolean = false,
    isError: Boolean = false,
    isEmpty: Boolean = false,
    errorParams: GenericListErrorParams = GenericListErrorParams(),
    emptyParams: GenericListEmptyParams = GenericListEmptyParams(),
    onSwipedToRefresh: () -> Unit = {},
    contentPadding: PaddingValues = PaddingValues()
) {
    // Prepare flags
    val showLoading = isLoading && isRefreshing.not()
    val showMainContent = showLoading.not() && isError.not() && isEmpty.not()

    // Init pull to refresh state
    val pullRefreshState = rememberPullRefreshState(
        refreshing = isRefreshing,
        onRefresh = {
            if (enablePullToRefresh) onSwipedToRefresh.invoke()
        }
    )

    // Container box
    Box(
        modifier = modifier.pullRefreshIf(
            condition = enablePullToRefresh,
            state = pullRefreshState
        )
    ) {
        // Render error if required
        if (isError) {
            ErrorStateView(
                title = errorParams.title,
                icon = errorParams.icon,
                subTitle = errorParams.subTitle,
                actionTitle = errorParams.actionTitle,
                onActionClick = errorParams.onActionClick,
                actionBtnWidth = errorParams.actionBtnWidth,
                modifier = Modifier
                    .matchParentSize()
                    .padding(contentPadding)
            )
        }

        // Render empty if required
        if (isEmpty) {
            EmptyStateView(
                title = emptyParams.title,
                icon = emptyParams.icon,
                subTitle = emptyParams.subTitle,
                actionTitle = emptyParams.actionTitle,
                onActionClick = emptyParams.onActionClick,
                isActionBtnFullWidth = emptyParams.isActionBtnFullWidth,
                actionBtnWidth = emptyParams.actionBtnWidth,
                modifier = Modifier
                    .matchParentSize()
                    .padding(contentPadding)
            )
        }

        // Show loading if required
        if (showLoading) {
            Column(
                verticalArrangement = Arrangement.spacedBy(shimmerSpacing),
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .matchParentSize()
                    .padding(contentPadding)
            ) {
                repeat(shimmerCount) {
                    shimmerContent?.invoke()
                }
            }
        }

        // Render main content if required
        if (showMainContent) {
            LazyColumn(
                modifier = Modifier.matchParentSize(),
                contentPadding = contentPadding
            ) {
                mainContent()
            }
        }

        // Render pull to refresh indicator if required
        if (enablePullToRefresh) {
//           TODO will add the pull to refresh
        }
    }
}