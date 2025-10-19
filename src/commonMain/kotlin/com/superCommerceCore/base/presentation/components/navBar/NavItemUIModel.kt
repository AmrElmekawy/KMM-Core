package com.superCommerceCore.base.presentation.components.navBar

import dev.icerock.moko.resources.ImageResource

data class NavItemUIModel(
    val route: String,
    val title: String,
    val tabIcon: String,
    val defaultIcon: ImageResource,
    val notificationCounter: Int? = null,
)
