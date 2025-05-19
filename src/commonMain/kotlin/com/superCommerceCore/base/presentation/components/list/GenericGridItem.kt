package com.superCommerceCore.base.presentation.components.list

import androidx.compose.foundation.lazy.grid.LazyGridScope
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.runtime.Composable
import com.superCommerceCore.util.extensions.itemIf

fun <T> LazyGridScope.GenericCollectionItem(
    itemContent: (@Composable (Int, T) -> Unit),
    headerContent: (@Composable () -> Unit)? = null,
    footerContent: (@Composable () -> Unit)? = null,
    spanCount: Int,
    items: List<T>,
    isRefreshing: Boolean = false,
    isLoading: Boolean = false,
    enablePagination: Boolean = false,
    onReachEndOfList: () -> Unit = {},
) {
    // Render header if possible
    itemIf(
        condition = headerContent != null,
        spanCount = spanCount,
        content = { headerContent?.invoke() }
    )

    itemsIndexed(items) { index, item ->
        // invoke item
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
        spanCount = spanCount,
        content = { footerContent?.invoke() }
    )
}