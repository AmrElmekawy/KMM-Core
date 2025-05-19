package com.superCommerceCore.base.presentation.components.tagsList

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import com.superCommerceCore.base.presentation.components.chips.ChipCard
import com.superCommerceCore.base.presentation.theme.CoreTheme
import com.superCommerceCore.util.extensions.animateTextStyleAsState
import com.superCommerceCore.util.extensions.sizeIfNotNull

@Composable
fun TagItem(
    modifier: Modifier = Modifier,
    item: TagUIModel,
    itemSize: Dp? = null,
    onClick: (() -> Unit) = { },
    isLoading: Boolean = false,
    textColor: Color = CoreTheme.colors.gray,
    selectedTextColor: Color = CoreTheme.colors.white,
    borderStrokeColor: Color = CoreTheme.colors.gray,
    selectedBorderStrokeColor: Color = CoreTheme.colors.black,
    backgroundColor: Color = CoreTheme.colors.white,
    selectedBackgroundColor: Color = CoreTheme.colors.white,
    textStyle: TextStyle = CoreTheme.typography.tabText,
    selectedTextStyle: TextStyle = CoreTheme.typography.tabText,
    borderStrokeWidth: Dp = CoreTheme.spacings.stroke,
    shape: RoundedCornerShape = CoreTheme.shapes.xSmall,
    iconSize: Dp = CoreTheme.spacings.tagIconSize,
    cardPadding: PaddingValues = PaddingValues(CoreTheme.spacings.paddingXSmall),
    textPadding: PaddingValues = PaddingValues(
        horizontal = CoreTheme.spacings.paddingXLarge,
        vertical = CoreTheme.spacings.paddingXSmall
    ),
) {
    val itemTextColor by animateColorAsState(
        if (item.isSelected) selectedTextColor else textColor,
    )

    val itemTextStyle by animateTextStyleAsState(
        if (item.isSelected) selectedTextStyle else textStyle
    )

    val itemBorderStrokeColor by animateColorAsState(
        if (item.isSelected) selectedBorderStrokeColor else borderStrokeColor,
    )

    val itemBackgroundColor by animateColorAsState(
        if (item.isSelected) selectedBackgroundColor else backgroundColor,
    )

    val borderStroke = BorderStroke(
        width = borderStrokeWidth,
        color = if (isLoading) CoreTheme.colors.transparent else itemBorderStrokeColor
    )

    ChipCard(
        txtTitle = item.title.orEmpty(),
        txtColor = itemTextColor,
        onClick = onClick,
        isLoading = isLoading,
        shape = shape,
        txtStyle = itemTextStyle,
        borderStroke = borderStroke,
        backgroundColor = itemBackgroundColor,
        startIconVectorRes = item.startIconVectorRes,
        endIconVectorRes = item.endIconVectorRes,
        iconSize = iconSize,
        modifier = modifier.padding(cardPadding),
        txtModifier = Modifier
            .wrapContentHeight()
            .sizeIfNotNull(itemSize)
            .padding(textPadding)
    )
}