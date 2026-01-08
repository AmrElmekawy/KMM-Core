package com.superCommerceCore.di

import com.superCommerceCore.base.presentation.imagePicker.ImagePickerViewModel
import com.superCommerceCore.base.presentation.itemPicker.ItemPickerViewModel
import com.superCommerceCore.base.presentation.options.OptionsViewModel
import com.superCommerceCore.base.presentation.searchableOptions.SearchableOptionsViewModel
import org.koin.dsl.module

internal val coreViewModelsModule = module {
    commonViewModel { ImagePickerViewModel() }
    commonViewModel { OptionsViewModel() }
    commonViewModel { ItemPickerViewModel() }
    commonViewModel { SearchableOptionsViewModel() }
}