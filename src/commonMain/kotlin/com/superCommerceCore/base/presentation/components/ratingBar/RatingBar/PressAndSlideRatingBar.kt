package com.superCommerceCore.base.presentation.components.ratingBar.RatingBar

import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.drag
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

@Composable
internal fun PressAndSlideRatingBar(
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
            .pointerInput(Unit) {
                awaitEachGesture {
                    // Wait for the first touch down event
                    val down = awaitFirstDown()

                    // If in indicator mode or inactive stars are hidden, do not allow interaction
                    if (isIndicator || hideInactiveStars) return@awaitEachGesture

                    // Helper function to convert touch position to star rating
                    fun positionToStars(positionX: Float): Float {
                        val clampedX =
                            positionX.coerceIn(0f, rowSize.width) // Clamp touch within row width

                        var stars = RatingBarUtils.calculateStars(
                            clampedX,
                            paddingInPx,
                            numOfStars,
                            stepSize,
                            starSizeInPx
                        )

                        // Handle RTL layout by reversing star calculation
                        if (direction == LayoutDirection.Rtl) {
                            stars = numOfStars - stars
                        }

                        return stars
                    }

                    // Handle initial touch (tap)
                    lastDraggedValue = positionToStars(down.position.x)
                    onValueChange?.invoke(lastDraggedValue)

                    // Handle drag gesture after the initial touch
                    drag(down.id) { change ->
                        change.consume() // Consume the touch event to prevent propagation

                        lastDraggedValue = positionToStars(change.position.x)
                        onValueChange?.invoke(lastDraggedValue)
                    }

                    // Invoke final callback when the gesture (tap or drag) ends
                    onRatingChanged?.invoke(lastDraggedValue)
                }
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