package com.superCommerceCore.base.presentation.components.tagsList

import dev.icerock.moko.resources.ImageResource

data class TagUIModel(
    val id: Int? = null,
    val title: String? = null,
    val startIconVectorRes: ImageResource? = null,
    val endIconVectorRes: ImageResource? = null,
    val isSelected: Boolean = false,
)

fun List<TagUIModel>.selectTags(selectedIds: List<Int>): List<TagUIModel> {
    return map { tag ->
        val isSelected = selectedIds.contains(tag.id)
        tag.copy(isSelected = isSelected)
    }
}