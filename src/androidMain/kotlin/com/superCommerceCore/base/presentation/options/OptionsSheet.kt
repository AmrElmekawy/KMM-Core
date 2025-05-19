package com.superCommerceCore.base.presentation.options

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.superCommerceCore.base.presentation.base.BaseSheet
import com.superCommerceCore.base.presentation.base.SIDE_EFFECTS_KEY
import com.superCommerceCore.base.presentation.base.rememberViewModel
import com.superCommerceCore.base.presentation.options.OptionsContract.Event
import com.superCommerceCore.base.presentation.options.components.OptionsContent
import com.superCommerceCore.base.presentation.options.models.OptionUIModel

actual class OptionsSheet actual constructor(
    actual val options: List<OptionUIModel>
) : BaseSheet<OptionsViewModel>() {

    @Composable
    actual override fun Content() {
        // Get the view model
        val viewModel = rememberViewModel<OptionsViewModel>()

        // Init view model
        LaunchedEffect(SIDE_EFFECTS_KEY) {
            viewModel.setEvent(
                Event.Init(
                    options = options
                )
            )
        }

        // Render content
        OptionsContent(
            state = viewModel.viewState.value,
            onEvent = viewModel::setEvent
        )
    }
}