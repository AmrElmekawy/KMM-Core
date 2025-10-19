package com.superCommerceCore.base.presentation.options.models

import com.superCommerceCore.util.CommonImageResource

data class OptionUIModel(
    val id: Int = 0,
    val title: String,
    val icon: CommonImageResource? = null,
    val imageUrl: String? = null,
    val color: ULong? = null,
    val hasArrow: Boolean = false
)