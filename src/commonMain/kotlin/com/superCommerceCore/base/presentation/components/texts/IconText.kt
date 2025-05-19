package com.superCommerceCore.base.presentation.components.texts

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import com.superCommerceCore.base.presentation.components.dividers.VerticalDivider
import com.superCommerceCore.base.presentation.theme.CoreTheme
import com.superCommerceCore.util.extensions.tintIfNotNull

@Composable
fun IconText(
    modifier: Modifier = Modifier,
    text: String,
    startIconPainter: Painter? = null,
    endIconPainter: Painter? = null,
    showDivider: Boolean = false,
    singleLine: Boolean = false,
    color: Color = CoreTheme.colors.iconText.color,
    dividerColor: Color = CoreTheme.colors.natural300,
    iconSize: Dp = CoreTheme.spacings.iconTextIconSize,
    style: TextStyle = CoreTheme.typography.iconTextTextStyle,
    itemSpacing: Dp = CoreTheme.spacings.paddingMedium,
) {
    // Container row
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(itemSpacing),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(itemSpacing),
            modifier = Modifier.fillMaxWidth()
        ) {
            // Render start icon if possible
            if (startIconPainter != null) {
                Image(
                    painter = startIconPainter,
                    colorFilter = tintIfNotNull(color),
                    contentDescription = text,
                    modifier = Modifier.size(iconSize)
                )
            }

            // Render text
            Text(
                text = text,
                style = style,
                color = color,
                maxLines = if (singleLine) 1 else Int.MAX_VALUE,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(weight = 1f, fill = false)
            )

            // Render end icon if possible
            if (endIconPainter != null) {
                Image(
                    painter = endIconPainter,
                    colorFilter = tintIfNotNull(color),
                    contentDescription = text,
                    modifier = Modifier.size(iconSize)
                )
            }
        }
        // show divider if needed
        if (showDivider) {
            VerticalDivider(
                modifier = Modifier.fillMaxWidth(),
                color = dividerColor
            )
        }
    }
}