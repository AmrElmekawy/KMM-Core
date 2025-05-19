package com.superCommerceCore.base.presentation.imagePicker

import com.superCommerceCore.base.presentation.base.ViewEvent
import com.superCommerceCore.base.presentation.base.ViewSideEffect
import com.superCommerceCore.base.presentation.base.ViewState

class ImagePickerContract {

    data class State(
        val isInitialized: Boolean = false,
        val allowGallery: Boolean = false,
        val allowCamera: Boolean = false,
        val showDeleteAction: Boolean = false,
        val fieldKey: String = "",
    ) : ViewState

    sealed class Event : ViewEvent {
        data class Init(
            val allowGallery: Boolean,
            val allowCamera: Boolean,
            val showDeleteAction: Boolean,
            val fieldKey: String,
        ) : Event()

        data object CloseClicked : Event()
        data object PickFromGalleryClicked : Event()
        data object CaptureUsingCameraClicked : Event()
        data class PickImageResult(val bytes: ByteArray) : Event()
        data object DeleteCurrentPhotoClicked : Event()
    }

    sealed class Effect : ViewSideEffect {
        data object PickImage : Effect()
    }
}