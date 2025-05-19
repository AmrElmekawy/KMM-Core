package com.superCommerceCore.base.presentation.options

import androidx.compose.runtime.Composable
import com.superCommerceCore.base.presentation.base.BaseSheet
import com.superCommerceCore.base.presentation.base.getViewModel
import com.superCommerceCore.base.presentation.options.components.OptionsContent
import com.superCommerceCore.base.presentation.options.models.OptionUIModel
import com.superCommerceCore.base.presentation.options.OptionsContract.Event

actual class OptionsSheet actual constructor(
    actual val options: List<OptionUIModel>,
) : BaseSheet<OptionsViewModel>() {

    private val viewModel = getViewModel<OptionsViewModel>()

    init {
        // Init view model
        viewModel.setEvent(
            Event.Init(
                options = options
            )
        )
    }

    @Composable
    actual override fun Content() {
        // Render content
        OptionsContent(
            state = viewModel.viewState.value,
            onEvent = viewModel::setEvent
        )
    }
}