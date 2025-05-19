package com.superCommerceCore.base.presentation.imagePicker.cameraScreen

import com.superCommerceCore.base.presentation.base.ViewEvent
import com.superCommerceCore.base.presentation.base.ViewSideEffect
import com.superCommerceCore.base.presentation.base.ViewState
import com.superCommerceCore.base.presentation.imagePicker.ImagePickerContract.Event

class CameraScreenContract {

    data class State(
        val isInitialized: Boolean = false,
        val fieldKey: String = "",
    ) : ViewState

    sealed class Event : ViewEvent {
        data class Init(val fieldKey: String) : Event()
        data class CaptureImageResult(val bytes: ByteArray?) : Event()
        data object BackClicked : Event()
    }

    sealed class Effect : ViewSideEffect
}
