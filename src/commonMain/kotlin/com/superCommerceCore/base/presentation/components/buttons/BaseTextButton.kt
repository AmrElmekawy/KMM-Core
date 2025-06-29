package com.superCommerceCore.base.presentation.components.buttons

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import com.superCommerceCore.util.extensions.noRippleClickable
import com.superCommerceCore.util.extensions.tintIfNotNull

@Composable
fun BaseTextButton(
    modifier: Modifier,
    text: String? = null,
    isEnabled: Boolean,
    color: Color,
    disabledColor: Color,
    textStyle: TextStyle,
    iconSize: Dp,
    iconColor: Color?,
    spacing: Dp,
    padding: PaddingValues,
    startIconPainter: Painter?,
    startIconVector: ImageVector?,
    endIconPainter: Painter?,
    endIconVector: ImageVector?,
    onClick: (() -> Unit)?,
) {
    // Prepare color
    val colorState by animateColorAsState(
        if (isEnabled) color else disabledColor,
        label = "Text Color State"
    )

    // init direction
    val layoutDirection = LocalLayoutDirection.current
    val isRtl = layoutDirection == LayoutDirection.Rtl


    // Content row
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(
            space = spacing,
            alignment = Alignment.CenterHorizontally
        ),
        modifier = modifier
            .padding(padding)
            .noRippleClickable {
                if (isEnabled) onClick?.invoke()
            }
    ) {
        // Render start icon if required
        if (startIconVector != null) {
            Image(
                imageVector = startIconVector,
                colorFilter = tintIfNotNull(iconColor),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .size(iconSize)
                    .graphicsLayer(scaleX = if (isRtl) -1f else 1f) // Flip in RTL mode
            )
        } else if (startIconPainter != null) {
            Image(
                painter = startIconPainter,
                colorFilter = tintIfNotNull(iconColor),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .size(iconSize)
                    .graphicsLayer(scaleX = if (isRtl) -1f else 1f) // Flip in RTL mode
            )
        }

        // Render the text
        Text(
            text = text.orEmpty(),
            style = textStyle,
            color = colorState,
            textAlign = TextAlign.Center
        )

        // Render end icon if required
        if (endIconVector != null) {
            Image(
                imageVector = endIconVector,
                colorFilter = tintIfNotNull(iconColor),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .size(iconSize)
                    .graphicsLayer(scaleX = if (isRtl) -1f else 1f) // Flip in RTL mode
            )
        } else if (endIconPainter != null) {
            Image(
                painter = endIconPainter,
                colorFilter = tintIfNotNull(iconColor),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .size(iconSize)
                    .graphicsLayer(scaleX = if (isRtl) -1f else 1f) // Flip in RTL mode
            )
        }
    }
}