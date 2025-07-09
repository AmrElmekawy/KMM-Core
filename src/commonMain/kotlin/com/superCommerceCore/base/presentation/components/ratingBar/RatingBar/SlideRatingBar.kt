package com.superCommerceCore.base.presentation.components.ratingBar.RatingBar

import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.toSize
import com.superCommerceCore.base.presentation.components.ratingBar.ComposeStars
import com.superCommerceCore.base.presentation.components.ratingBar.RatingBarStyle
import com.superCommerceCore.base.presentation.components.ratingBar.RatingBarUtils
import com.superCommerceCore.base.presentation.components.ratingBar.StepSize

/**
 * @param value is current selected rating count
 * @param numOfStars count of stars to be shown.
 * @param size size for each star
 * @param spaceBetween padding between each star.
 * @param isIndicator isIndicator Whether this rating bar is only an indicator or the value is changeable on user interaction.
 * @param stepSize Can be [StepSize.ONE] or [StepSize.HALF]
 * @param hideInactiveStars Whether the inactive stars should be hidden.
 * @param style the different style applied to the Rating Bar.
 * @param onRatingChanged A function to be called when the click or drag is released and rating value is passed
 */
@Composable
internal fun SlideRatingBar(
    value: Float,
    modifier: Modifier = Modifier,
    numOfStars: Int = 5,
    size: Dp = 32.dp,
    spaceBetween: Dp = 6.dp,
    isIndicator: Boolean = false,
    stepSize: StepSize = StepSize.ONE,
    hideInactiveStars: Boolean = false,
    style: RatingBarStyle = RatingBarStyle.Default,
    painterEmpty: Painter? = null,
    painterFilled: Painter? = null,
    onValueChange: ((Float) -> Unit)? = null,
    onRatingChanged: ((Float) -> Unit)? = null
) {
    var rowSize by remember { mutableStateOf(Size.Zero) }
    var lastDraggedValue by remember { mutableStateOf(0f) }
    val direction = LocalLayoutDirection.current
    val density = LocalDensity.current


    val paddingInPx = remember {
        with(density) { spaceBetween.toPx() }
    }
    val starSizeInPx = remember {
        with(density) { size.toPx() }
    }

    Row(
        modifier = modifier
        .onSizeChanged { rowSize = it.toSize() }
        .pointerInput(
            Unit
        ) {
            //handling dragging events
            detectHorizontalDragGestures(
                onDragEnd = {
                    if (isIndicator || hideInactiveStars)
                        return@detectHorizontalDragGestures
                    onRatingChanged?.invoke(lastDraggedValue)
                },
                onDragCancel = {

                },
                onDragStart = {

                },
                onHorizontalDrag = { change, _ ->
                    if (isIndicator || hideInactiveStars)
                        return@detectHorizontalDragGestures
                    change.consume()
                    val dragX = change.position.x.coerceIn(-1f, rowSize.width)
                    var calculatedStars =
                        RatingBarUtils.calculateStars(
                            dragX,
                            paddingInPx,
                            numOfStars, stepSize, starSizeInPx
                        )

                    if (direction == LayoutDirection.Rtl)
                        calculatedStars = numOfStars - calculatedStars
                    onValueChange?.invoke(calculatedStars)
                    lastDraggedValue = calculatedStars
                }
            )
        }
    ) {
        ComposeStars(
            value,
            numOfStars,
            size,
            spaceBetween,
            hideInactiveStars,
            style = style,
            painterEmpty,
            painterFilled
        )
    }
}