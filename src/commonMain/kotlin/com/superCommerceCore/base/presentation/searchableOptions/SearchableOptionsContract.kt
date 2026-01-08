package com.superCommerceCore.base.presentation.searchableOptions

import com.superCommerceCore.base.presentation.base.ViewEvent
import com.superCommerceCore.base.presentation.base.ViewSideEffect
import com.superCommerceCore.base.presentation.base.ViewState
import com.superCommerceCore.base.presentation.options.models.OptionUIModel

class SearchableOptionsContract {

    data class State(
        val isInitialized: Boolean = false,
        val searchText: String = "",
        val allOptions: List<OptionUIModel> = emptyList(),
        val filteredOptions: List<OptionUIModel> = emptyList()
    ) : ViewState

    sealed class Event : ViewEvent {
        data class Init(val options: List<OptionUIModel>) : Event()
        data object CloseClicked : Event()
        data class SearchTextChanged(val text: String) : Event()
        data object ClearSearchClicked : Event()
        data class OptionItemClicked(val item: OptionUIModel) : Event()
    }

    sealed class Effect : ViewSideEffect
}
