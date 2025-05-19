package com.superCommerceCore.base.presentation.components.tagsList

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import com.superCommerceCore.base.presentation.components.shimmer.shimmerLoadingAnimation
import com.superCommerceCore.base.presentation.components.texts.SingleLineText
import com.superCommerceCore.base.presentation.theme.CoreTheme

@Composable
fun TagsListSection(
    modifier: Modifier = Modifier,
    sectionTitle: String? = null,
    tags: List<TagUIModel> = emptyList(),
    isLoading: Boolean = false,
    onTagClick: ((Int, TagUIModel) -> Unit)? = null,
    titleStyle: TextStyle = CoreTheme.typography.tabText,
    horizontalArrangement: Arrangement.Horizontal = Arrangement.spacedBy(CoreTheme.spacings.paddingMedium),
    verticalArrangement: Arrangement.Vertical = Arrangement.spacedBy(CoreTheme.spacings.paddingMedium),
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
) {
    // Container column
    Column(
        verticalArrangement = Arrangement.spacedBy(CoreTheme.spacings.paddingXLarge),
        modifier = modifier.fillMaxWidth(),
    ) {
        // Section title modifier
        val sectionTitleModifier =
            if (isLoading) Modifier.width(CoreTheme.spacings.shimmerTextDefaultWidth) else Modifier
        // Section title
        SingleLineText(
            text = sectionTitle.orEmpty(),
            style = titleStyle,
            color = CoreTheme.colors.black,
            modifier = sectionTitleModifier.shimmerLoadingAnimation(isLoadingCompleted = isLoading.not()),
        )

        // Tags list
        TagsList(
            tags = tags,
            isLoading = isLoading,
            horizontalArrangement = horizontalArrangement,
            verticalArrangement = verticalArrangement,
            textColor = textColor,
            selectedTextColor = selectedTextColor,
            borderStrokeColor = borderStrokeColor,
            selectedBorderStrokeColor = selectedBorderStrokeColor,
            backgroundColor = backgroundColor,
            selectedBackgroundColor = selectedBackgroundColor,
            textStyle = textStyle,
            selectedTextStyle = selectedTextStyle,
            borderStrokeWidth = borderStrokeWidth,
            shape = shape,
            onItemClick = onTagClick,
        )
    }
}