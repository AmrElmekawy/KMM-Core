package com.superCommerceCore.base.presentation.options

import com.superCommerceCore.base.presentation.base.ViewEvent
import com.superCommerceCore.base.presentation.base.ViewSideEffect
import com.superCommerceCore.base.presentation.base.ViewState
import com.superCommerceCore.base.presentation.options.models.OptionUIModel

class OptionsContract {

    data class State(
        val isInitialized: Boolean = false,
        val options: List<OptionUIModel> = emptyList()
    ) : ViewState

    sealed class Event : ViewEvent {
        data class Init(val options: List<OptionUIModel>) : Event()
        data object CloseClicked : Event()
        data class OptionItemClicked(val item: OptionUIModel) : Event()
    }

    sealed class Effect : ViewSideEffect
}