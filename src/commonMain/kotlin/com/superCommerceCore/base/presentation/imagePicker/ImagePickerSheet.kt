package com.superCommerceCore.base.presentation.imagePicker

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import com.preat.peekaboo.image.picker.SelectionMode
import com.preat.peekaboo.image.picker.rememberImagePickerLauncher
import com.superCommerceCore.base.presentation.base.BaseSheet
import com.superCommerceCore.base.presentation.base.SIDE_EFFECTS_KEY
import com.superCommerceCore.base.presentation.base.rememberViewModel
import com.superCommerceCore.base.presentation.components.imagePicker.rememberImagePicker
import com.superCommerceCore.base.presentation.imagePicker.ImagePickerContract.Effect
import com.superCommerceCore.base.presentation.imagePicker.ImagePickerContract.Event
import com.superCommerceCore.base.presentation.imagePicker.components.ImagePickerContent
import com.superCommerceCore.util.extensions.consume

class ImagePickerSheet(
    val allowGallery: Boolean = true,
    val allowCamera: Boolean = true,
    val fieldKey: String,
) : BaseSheet<ImagePickerViewModel>() {

    @Composable
    override fun Content() {
        // Get main objects
        val viewModel = rememberViewModel<ImagePickerViewModel>()
        val scope = rememberCoroutineScope()

        val singleImagePicker = rememberImagePickerLauncher(
            selectionMode = SelectionMode.Single,
            scope = scope,
            onResult = { byteArrays ->
                byteArrays.firstOrNull()?.let {
                    // Process the selected images' ByteArrays.
                    viewModel.setEvent(Event.PickImageResult(it))
                }
            }
        )
        val imagePicker = rememberImagePicker(
            enableCropping = false,
            aspectRatioX = null,
            aspectRatioY = null
        )

        imagePicker.registerPicker { bytes ->
            viewModel.setEvent(Event.PickImageResult(bytes))
        }


        // Handle side effects
        viewModel.effect.consume { effect ->
            when (effect) {
                Effect.PickImage -> {
                    singleImagePicker.launch()
                }

                Effect.CaptureImage -> imagePicker.captureUsingCamera()
            }
        }

        // Init view model
        LaunchedEffect(SIDE_EFFECTS_KEY) {
            viewModel.setEvent(
                Event.Init(
                    allowGallery = allowGallery,
                    allowCamera = allowCamera,
                    fieldKey = fieldKey
                )
            )
        }

        // Render content
        ImagePickerContent(
            state = viewModel.viewState.value,
            onEvent = viewModel::setEvent
        )
    }
}