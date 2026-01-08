package com.superCommerceCore.base.presentation.searchableOptions

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.superCommerceCore.base.presentation.base.BaseSheet
import com.superCommerceCore.base.presentation.base.SIDE_EFFECTS_KEY
import com.superCommerceCore.base.presentation.base.rememberViewModel
import com.superCommerceCore.base.presentation.options.models.OptionUIModel
import com.superCommerceCore.base.presentation.searchableOptions.SearchableOptionsContract.Event
import com.superCommerceCore.base.presentation.searchableOptions.components.SearchableOptionsContent

actual class SearchableOptionsSheet actual constructor(
    actual val options: List<OptionUIModel>
) : BaseSheet<SearchableOptionsViewModel>() {

    @Composable
    actual override fun Content() {
        val viewModel = rememberViewModel<SearchableOptionsViewModel>()

        LaunchedEffect(SIDE_EFFECTS_KEY) {
            viewModel.setEvent(
                Event.Init(options = options)
            )
        }

        SearchableOptionsContent(
            state = viewModel.viewState.value,
            onEvent = viewModel::setEvent
        )
    }
}
