package com.superCommerceCore.base.presentation.imagePicker.cameraScreen

import com.superCommerceCore.base.presentation.base.CoreViewModel
import com.superCommerceCore.base.presentation.imagePicker.ImagePickerSheet
import com.superCommerceCore.base.presentation.imagePicker.cameraScreen.CameraScreenContract.Effect
import com.superCommerceCore.base.presentation.imagePicker.cameraScreen.CameraScreenContract.Event
import com.superCommerceCore.base.presentation.imagePicker.cameraScreen.CameraScreenContract.State
import com.superCommerceCore.base.presentation.imagePicker.models.ImagePickerResult

class CameraScreenViewModel : CoreViewModel<State, Event, Effect>() {

    override fun setInitialState() = State()

    override fun handleEvents(event: Event): Any = when (event) {
        is Event.Init -> init(event.fieldKey)
        is Event.CaptureImageResult -> handleCaptureImageResult(event.bytes)
        Event.BackClicked -> handleBackClick()
    }

    private fun init(fieldKey: String) {
        // Validate if already initialized
        if (currentState.isInitialized) return

        // Init
        setState { copy(fieldKey = fieldKey) }
        // Update the flag
        setState { copy(isInitialized = true) }
    }

    private fun handleCaptureImageResult(bytes: ByteArray?) {
        bytes?.let {
            navManager.goBackWithResult(
                source = ImagePickerSheet::class.simpleName,
                result = mapOf(currentState.fieldKey to ImagePickerResult.ImagePicked(bytes))
            )
        }
    }

    private fun handleBackClick() {
        navManager.goBack()
    }
}
