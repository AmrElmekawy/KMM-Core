package com.superCommerceCore.base.presentation.components.chips

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.superCommerceCore.base.presentation.components.shimmer.shimmerLoadingAnimation
import com.superCommerceCore.base.presentation.theme.CoreTheme
import com.superCommerceCore.util.extensions.noRippleClickable
import dev.icerock.moko.resources.ImageResource
import dev.icerock.moko.resources.compose.painterResource

@Composable
fun ChipCard(
    txtTitle: String,
    txtColor: Color,
    txtModifier: Modifier = Modifier,
    txtStyle: TextStyle,
    chipHeight: Dp = CoreTheme.spacings.chipsHeight,
    isLoading: Boolean = false,
    borderStroke: BorderStroke,
    maxLines: Int = 10,
    shape: RoundedCornerShape = RoundedCornerShape(50.dp),
    backgroundColor: Color,
    startIconVectorRes: ImageResource? = null,
    endIconVectorRes: ImageResource? = null,
    iconSize: Dp = CoreTheme.spacings.tagIconSize,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit) = {},
) {
    // init row modifier and handle the loading
    val rowModifier = Modifier
        .defaultMinSize(minHeight = chipHeight)
        .noRippleClickable(onClick = onClick)
        .border(border = borderStroke, shape = shape)
        .clip(shape)
        .background(if (isLoading) CoreTheme.colors.lightGray else backgroundColor)
        .shimmerLoadingAnimation(isLoadingCompleted = isLoading.not())
        .then(if (isLoading) Modifier.width(CoreTheme.spacings.shimmerTextDefaultWidth) else Modifier)
        .then(modifier)

    Row(
        modifier = rowModifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        // Start icon
        if (startIconVectorRes != null) {
            Image(
                painter = painterResource(startIconVectorRes),
                contentDescription = null,
                modifier = Modifier.size(iconSize)
            )
        }

        // Text
        Text(
            text = txtTitle,
            color = txtColor,
            textAlign = TextAlign.Center,
            style = txtStyle,
            modifier = txtModifier,
            maxLines = maxLines
        )

        // End icon
        if (endIconVectorRes != null) {
            Image(
                painter = painterResource(endIconVectorRes),
                contentDescription = null,
                modifier = Modifier.size(iconSize)
            )
        }
    }
}
