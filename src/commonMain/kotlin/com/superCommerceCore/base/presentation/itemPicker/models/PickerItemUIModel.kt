package com.superCommerceCore.base.presentation.itemPicker.models


data class PickerItemUIModel(
    override val key: String,
    override val title: String
) : PickerItem
