package com.superCommerceCore.base.presentation.components.bottomSheets

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import com.superCommerceCore.base.presentation.components.dividers.VerticalDivider
import com.superCommerceCore.base.presentation.theme.CoreTheme
import com.superCommerceCore.util.extensions.noRippleClickable

@Composable
fun BottomSheetToolbar(
    modifier: Modifier = Modifier,
    title: String? = null,
    titleStyle: TextStyle = CoreTheme.typography.sheetTitle,
    startIcon: ImageVector? = null,
    onStartIconClick: (() -> Unit)? = null,
    endIcon: ImageVector? = null,
    endText: String? = null,
    onEndIconClick: (() -> Unit)? = null,
    onEndTextClick: (() -> Unit)? = null,
    startIconColor: Color = CoreTheme.colors.bottomSheetToolbar.startIconColor,
    endIconColor: Color = CoreTheme.colors.bottomSheetToolbar.endIconColor,
    titleColor: Color = CoreTheme.colors.bottomSheetToolbar.titleColor,
    iconSize: Dp = CoreTheme.spacings.bottomSheetToolbarIconSize,
    boxPadding: Dp = CoreTheme.spacings.bottomSheetToolbarBoxPadding,
    startIconPadding: Dp = CoreTheme.spacings.bottomSheetToolbarStartIconPadding,
    endIconPadding: Dp = CoreTheme.spacings.bottomSheetToolbarEndIconPadding,
    showDivider: Boolean = true
) {

    // set the title padding
    val titlePadding = if (startIcon == null) {
        CoreTheme.spacings.noSpacing
    } else {
        iconSize
    }

    // Container column
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .then(modifier)
    ) {
        // Toolbar box
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(boxPadding)
        ) {
            // Render start icon if required
            if (startIcon != null) {
                Image(
                    imageVector = startIcon,
                    contentDescription = null,
                    colorFilter = ColorFilter.tint(startIconColor),
                    modifier = Modifier
                        .size(iconSize)
                        .padding(startIconPadding)
                        .align(Alignment.CenterStart)
                        .noRippleClickable(onClick = onStartIconClick)
                )
            }

            // Render title if required
            if (title != null) {
                Text(
                    text = title,
                    style = titleStyle,
                    color = titleColor,
                    textAlign = TextAlign.Start,
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.CenterStart)
                        .padding(horizontal = titlePadding)
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(CoreTheme.spacings.spacing2),
                modifier = Modifier.align(Alignment.CenterEnd)
            ) {
                if (endText != null) {
                    Text(
                        text = endText,
                        style = titleStyle,
                        color = endIconColor,
                        textAlign = TextAlign.Start,
                        modifier = Modifier
                            .padding(endIconPadding)
                            .noRippleClickable(onClick = onEndTextClick)
                    )
                }

                // Render end icon if required
                if (endIcon != null) {
                    Image(
                        imageVector = endIcon,
                        contentDescription = null,
                        colorFilter = ColorFilter.tint(endIconColor),
                        modifier = Modifier
                            .size(iconSize)
                            .padding(endIconPadding)
                            .noRippleClickable(onClick = onEndIconClick)
                    )
                }
            }
        }

        // Vertical divider if required
        if (showDivider) {
            VerticalDivider()
        }
    }
}