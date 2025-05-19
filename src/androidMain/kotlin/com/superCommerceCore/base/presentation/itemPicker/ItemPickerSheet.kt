package com.superCommerceCore.base.presentation.itemPicker

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.superCommerceCore.base.presentation.base.BaseSheet
import com.superCommerceCore.base.presentation.base.SIDE_EFFECTS_KEY
import com.superCommerceCore.base.presentation.base.rememberViewModel
import com.superCommerceCore.base.presentation.itemPicker.ItemPickerContract.Event
import com.superCommerceCore.base.presentation.itemPicker.components.ItemPickerContent
import com.superCommerceCore.base.presentation.itemPicker.models.PickerItem

actual class ItemPickerSheet actual constructor(
    actual val items: List<PickerItem>,
    actual val selectedItem: PickerItem?,
    actual val canSearch: Boolean,
) : BaseSheet<ItemPickerViewModel>() {

    @Composable
    actual override fun Content() {
        val viewModel = rememberViewModel<ItemPickerViewModel>()

        // Init view model
        LaunchedEffect(SIDE_EFFECTS_KEY) {
            viewModel.setEvent(
                Event.Init(
                    items = items,
                    selectedItem = selectedItem,
                    canSearch = canSearch
                )
            )
        }

        // Render content
        ItemPickerContent(
            state = viewModel.viewState.value,
            onEvent = viewModel::setEvent
        )
    }
}