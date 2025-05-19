package com.superCommerceCore.base.presentation.options

import androidx.compose.runtime.Composable
import com.superCommerceCore.base.presentation.base.BaseSheet
import com.superCommerceCore.base.presentation.options.models.OptionUIModel

expect class OptionsSheet(
    options: List<OptionUIModel>,
) : BaseSheet<OptionsViewModel> {

    val options: List<OptionUIModel>

    @Composable
    public override fun Content()
}