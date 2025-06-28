package com.superCommerceCore.base.presentation.components.list

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.ui.unit.Dp
import com.superCommerceApp.app.CoreMR
import dev.icerock.moko.resources.ImageResource
import dev.icerock.moko.resources.StringResource

data class GenericListEmptyParams(
    // TODO will need to add the missing resources
    val icon: ImageResource = CoreMR.images.ic_empty_search_icon,
    val title: StringResource = CoreMR.strings.no_results,
    val subTitle: StringResource? = null,
    val actionTitle: StringResource? = CoreMR.strings.try_again,
    val onActionClick: (() -> Unit)? = null,
    val actionBtnWidth: Dp? = null,
    val errorViewPadding: PaddingValues = PaddingValues(),
    val subTitleText: String? = null,
    val isActionBtnFullWidth: Boolean = false,
    val emptyViewPadding: PaddingValues = PaddingValues(),
)
