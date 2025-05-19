package com.superCommerceCore.base.presentation.itemPicker.models

import com.superCommerceCore.util.CommonSerializable

interface PickerItem : CommonSerializable {
    val key: String
    val title: String
}