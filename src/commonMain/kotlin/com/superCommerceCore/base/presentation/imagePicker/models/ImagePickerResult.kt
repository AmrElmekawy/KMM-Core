package com.superCommerceCore.base.presentation.imagePicker.models


sealed class ImagePickerResult {

    data class ImagePicked(val bytes: ByteArray) : ImagePickerResult()

    data object Cancelled : ImagePickerResult()

    data object ImageDeleted : ImagePickerResult()
}