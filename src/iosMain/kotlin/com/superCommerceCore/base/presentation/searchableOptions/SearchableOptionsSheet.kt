package com.superCommerceCore.base.presentation.searchableOptions

import androidx.compose.runtime.Composable
import com.superCommerceCore.base.presentation.base.BaseSheet
import com.superCommerceCore.base.presentation.base.getViewModel
import com.superCommerceCore.base.presentation.options.models.OptionUIModel
import com.superCommerceCore.base.presentation.searchableOptions.SearchableOptionsContract.Event
import com.superCommerceCore.base.presentation.searchableOptions.components.SearchableOptionsContent

actual class SearchableOptionsSheet actual constructor(
    actual val options: List<OptionUIModel>,
) : BaseSheet<SearchableOptionsViewModel>() {

    private val viewModel = getViewModel<SearchableOptionsViewModel>()

    init {
        viewModel.setEvent(
            Event.Init(options = options)
        )
    }

    @Composable
    actual override fun Content() {
        SearchableOptionsContent(
            state = viewModel.viewState.value,
            onEvent = viewModel::setEvent
        )
    }
}
