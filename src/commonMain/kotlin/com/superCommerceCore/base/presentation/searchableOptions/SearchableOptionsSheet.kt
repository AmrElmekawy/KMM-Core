package com.superCommerceCore.base.presentation.searchableOptions

import androidx.compose.runtime.Composable
import com.superCommerceCore.base.presentation.base.BaseSheet
import com.superCommerceCore.base.presentation.options.models.OptionUIModel

expect class SearchableOptionsSheet(
    options: List<OptionUIModel>,
) : BaseSheet<SearchableOptionsViewModel> {

    val options: List<OptionUIModel>

    @Composable
    public override fun Content()
}
