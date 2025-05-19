package com.superCommerceCore.base.presentation.imagePicker

import com.superCommerceCore.base.presentation.base.CoreViewModel
import com.superCommerceCore.base.presentation.imagePicker.ImagePickerContract.Effect
import com.superCommerceCore.base.presentation.imagePicker.ImagePickerContract.Event
import com.superCommerceCore.base.presentation.imagePicker.ImagePickerContract.State
import com.superCommerceCore.base.presentation.imagePicker.cameraScreen.CameraScreenScreen
import com.superCommerceCore.base.presentation.imagePicker.models.ImagePickerResult


class ImagePickerViewModel : CoreViewModel<State, Event, Effect>() {

    override fun setInitialState() = State()

    override fun handleEvents(event: Event): Any = when (event) {
        is Event.Init -> init(
            allowGallery = event.allowGallery,
            allowCamera = event.allowCamera,
            showDeleteAction = event.showDeleteAction,
            fieldKey = event.fieldKey
        )

        Event.CloseClicked -> navManager.goBack()
        Event.PickFromGalleryClicked -> handlePickFromGalleryClick()
        Event.CaptureUsingCameraClicked -> handleCaptureUsingCameraClick()
        is Event.PickImageResult -> handlePickImageResult(event.bytes)
        Event.DeleteCurrentPhotoClicked -> handleDeleteCurrentPhotoClick()
    }

    private fun init(
        allowGallery: Boolean,
        allowCamera: Boolean,
        showDeleteAction: Boolean,
        fieldKey: String,
    ) {
        // Validate if already initialized
        if (currentState.isInitialized) return

        // Update state
        setState {
            copy(
                allowGallery = allowGallery,
                allowCamera = allowCamera,
                showDeleteAction = showDeleteAction,
                fieldKey = fieldKey
            )
        }

        // Update the flag
        setState { copy(isInitialized = true) }
    }

    private fun handlePickFromGalleryClick() {
        setEffect { Effect.PickImage }
    }

    private fun handleCaptureUsingCameraClick() {
        navManager.goBack()
        navManager.navigate(CameraScreenScreen(fieldKey = currentState.fieldKey))
    }

    private fun handlePickImageResult(bytes: ByteArray) {
        navManager.goBackWithResult(
            source = ImagePickerSheet::class.simpleName,
            result = mapOf(currentState.fieldKey to ImagePickerResult.ImagePicked(bytes))
        )
    }

    private fun handleDeleteCurrentPhotoClick() {
        navManager.goBackWithResult(
            source = ImagePickerSheet::class.simpleName,
            result = ImagePickerResult.ImageDeleted
        )
    }
}