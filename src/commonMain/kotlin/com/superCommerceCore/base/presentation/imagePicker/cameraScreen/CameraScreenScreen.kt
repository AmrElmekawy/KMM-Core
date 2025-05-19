package com.superCommerceCore.base.presentation.imagePicker.cameraScreen

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.superCommerceCore.base.presentation.base.BaseScreen
import com.superCommerceCore.base.presentation.base.SIDE_EFFECTS_KEY
import com.superCommerceCore.base.presentation.base.rememberViewModel
import com.superCommerceCore.base.presentation.imagePicker.cameraScreen.CameraScreenContract.Event
import com.superCommerceCore.base.presentation.imagePicker.cameraScreen.components.CameraScreenContent

internal class CameraScreenScreen(val fieldKey: String) : BaseScreen<CameraScreenViewModel>() {
    @Composable
    override fun Content() {
        // Get the view model
        val viewModel = rememberViewModel<CameraScreenViewModel>()

        // Init view model
        LaunchedEffect(SIDE_EFFECTS_KEY) {
            viewModel.setEvent(Event.Init(fieldKey = fieldKey))
        }

        // Render content
        CameraScreenContent(
            state = viewModel.viewState.value,
            onEvent = viewModel::setEvent
        )
    }
}
