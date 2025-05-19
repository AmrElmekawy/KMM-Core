package com.superCommerceCore.base.presentation.globalState.models

data class PopupAdsParams(
    val isCancellable: Boolean = true,
    val icon: String? = null,
    val onDismiss: (() -> Unit)? = null,
    val onAdsClick: () -> Unit
)