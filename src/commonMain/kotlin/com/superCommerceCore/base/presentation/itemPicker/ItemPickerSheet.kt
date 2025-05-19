package com.superCommerceCore.base.presentation.itemPicker

import androidx.compose.runtime.Composable
import com.superCommerceCore.base.presentation.base.BaseSheet
import com.superCommerceCore.base.presentation.itemPicker.models.PickerItem

expect class ItemPickerSheet(
    items: List<PickerItem>,
    selectedItem: PickerItem? = null,
    canSearch: Boolean = false,
) : BaseSheet<ItemPickerViewModel> {

    val items: List<PickerItem>
    val selectedItem: PickerItem?
    val canSearch: Boolean

    @Composable
    public override fun Content()
}