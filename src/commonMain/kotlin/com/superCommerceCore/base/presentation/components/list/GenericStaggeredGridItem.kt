package com.superCommerceCore.base.presentation.components.list

import androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan
import androidx.compose.foundation.lazy.staggeredgrid.itemsIndexed
import androidx.compose.runtime.Composable
import com.superCommerceCore.util.extensions.itemIf

fun <T> LazyStaggeredGridScope.GenericStaggeredGridItem(
    itemContent: (@Composable (Int, T) -> Unit),
    headerContent: (@Composable () -> Unit)? = null,
    footerContent: (@Composable () -> Unit)? = null,
    items: List<T>,
    isRefreshing: Boolean = false,
    isLoading: Boolean = false,
    enablePagination: Boolean = false,
    onReachEndOfList: () -> Unit = {},
) {
    // Render header if possible
    itemIf(
        condition = headerContent != null,
        span = StaggeredGridItemSpan.FullLine,
        content = { headerContent?.invoke() }
    )

    itemsIndexed(items) { index, item ->
        // draw item
        itemContent.invoke(index, item)

        // check pagination
        val isLastItem = index == items.lastIndex
        if (isLastItem && isLoading.not() && enablePagination && isRefreshing.not()) {
            onReachEndOfList()
        }
    }

    // Render footer if possible
    itemIf(
        condition = footerContent != null,
        span = StaggeredGridItemSpan.FullLine,
        content = { footerContent?.invoke() }
    )
}