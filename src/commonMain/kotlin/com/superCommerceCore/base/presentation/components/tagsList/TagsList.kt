package com.superCommerceCore.base.presentation.components.tagsList

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import com.superCommerceCore.base.presentation.theme.CoreTheme

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TagsList(
    modifier: Modifier = Modifier,
    tags: List<TagUIModel>,
    isLoading: Boolean = false,
    onItemClick: ((Int, TagUIModel) -> Unit)? = null,
    horizontalArrangement: Arrangement.Horizontal,
    verticalArrangement: Arrangement.Vertical,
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
    itemSize: Dp? = null,
    iconSize: Dp = CoreTheme.spacings.tagIconSize,
    cardPadding: PaddingValues = PaddingValues(CoreTheme.spacings.paddingSmall),
    textPadding: PaddingValues = PaddingValues(
        horizontal = CoreTheme.spacings.paddingXLarge,
        vertical = CoreTheme.spacings.paddingXSmall
    ),
) {
    FlowRow(
        modifier = Modifier
            .then(modifier),
        verticalArrangement = verticalArrangement,
        horizontalArrangement = horizontalArrangement
    ) {
        tags.forEachIndexed { index, item ->
            TagItem(
                item = item,
                itemSize = itemSize,
                textColor = textColor,
                selectedTextColor = selectedTextColor,
                borderStrokeColor = borderStrokeColor,
                selectedBorderStrokeColor = selectedBorderStrokeColor,
                backgroundColor = backgroundColor,
                selectedBackgroundColor = selectedBackgroundColor,
                textStyle = textStyle,
                isLoading = isLoading,
                selectedTextStyle = selectedTextStyle,
                borderStrokeWidth = borderStrokeWidth,
                shape = shape,
                iconSize = iconSize,
                cardPadding = cardPadding,
                textPadding = textPadding,
                onClick = {
                    onItemClick?.invoke(index, item)
                },
            )
        }
    }
}