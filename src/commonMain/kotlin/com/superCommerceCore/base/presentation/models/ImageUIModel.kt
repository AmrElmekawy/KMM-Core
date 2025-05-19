package com.superCommerceCore.base.presentation.models

import com.superCommerceCore.util.CommonImageResource


data class ImageUIModel(
    val id: Int? = null,
    val bytes: ByteArray? = null,
    val resource: CommonImageResource? = null,
    val url: String? = null,
    val isUpdating: Boolean = false
) {
    fun getData() = bytes ?: url ?: resource

    fun hasData(): Boolean {
        return bytes != null || url != null || resource != null
    }
}

fun ImageUIModel?.copyOrCreate(bytes: ByteArray? = null): ImageUIModel {
    return this?.copy(bytes = bytes) ?: ImageUIModel(bytes = bytes)
}