package com.superCommerceCore.base.presentation.itemPicker

import androidx.compose.runtime.Composable
import com.superCommerceCore.base.presentation.base.BaseSheet
import com.superCommerceCore.base.presentation.base.getViewModel
import com.superCommerceCore.base.presentation.itemPicker.ItemPickerContract.Event
import com.superCommerceCore.base.presentation.itemPicker.components.ItemPickerContent
import com.superCommerceCore.base.presentation.itemPicker.models.PickerItem

actual class ItemPickerSheet actual constructor(
    actual val items: List<PickerItem>,
    actual val selectedItem: PickerItem?,
    actual val canSearch: Boolean,
) : BaseSheet<ItemPickerViewModel>() {

    private val viewModel = getViewModel<ItemPickerViewModel>()

    init {
        // Init view model
        viewModel.setEvent(
            Event.Init(
                items = items,
                selectedItem = selectedItem,
                canSearch = canSearch
            )
        )
    }

    @Composable
    actual override fun Content() {
        // Render content
        ItemPickerContent(
            state = viewModel.viewState.value,
            onEvent = viewModel::setEvent
        )
    }
}