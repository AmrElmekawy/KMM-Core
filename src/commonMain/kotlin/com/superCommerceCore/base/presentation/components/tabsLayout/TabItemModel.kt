package com.superCommerceCore.base.presentation.components.tabsLayout

import com.superCommerceCore.base.presentation.models.ImageUIModel

data class TabItemModel(
    // Use data class instead of class
    val title: String,
    val activeIcon: ImageUIModel? = null,
    val inactiveIcon: ImageUIModel? = null,
)