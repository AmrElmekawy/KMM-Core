package com.superCommerceCore.base.presentation.components.ratingBar

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.SemanticsPropertyKey
import androidx.compose.ui.semantics.SemanticsPropertyReceiver
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.superCommerceCore.base.presentation.components.ratingBar.RatingBar.PressAndSlideRatingBar

sealed interface StepSize {
    data object ONE : StepSize
    data object HALF : StepSize
}

sealed class RatingBarStyle(open val activeColor: Color) {
    companion object {
        val Default = Stroke()
        val fill = Fill()
    }

    open class Fill(
        override val activeColor: Color = Color(0xFFFFD700),
        val inActiveColor: Color = Color(0xFFE8E8E8),
    ) : RatingBarStyle(activeColor)

    /**
     * @param width width for each star
     * @param color A border [Color] shown on inactive star.
     */
    class Stroke(
        val width: Float = 1f,
        override val activeColor: Color = Color(0xFFFFD700),
        val strokeColor: Color = Color(0xFF888888)
    ) : RatingBarStyle(activeColor)
}

//For ui testing
val StarRatingKey = SemanticsPropertyKey<Float>("StarRating")
var SemanticsPropertyReceiver.starRating by StarRatingKey

@Composable
fun RatingBar(
    value: Float,
    modifier: Modifier = Modifier,
    numOfStars: Int = 5,
    size: Dp = 32.dp,
    spaceBetween: Dp = 6.dp,
    isIndicator: Boolean = false,
    stepSize: StepSize = StepSize.ONE,
    hideInactiveStars: Boolean = false,
    style: RatingBarStyle = RatingBarStyle.fill,
    onValueChange: ((Float) -> Unit)? = null,
) {
    PressAndSlideRatingBar(
        value = value,
        modifier = modifier,
        numOfStars = numOfStars,
        size = size,
        spaceBetween = spaceBetween,
        isIndicator = isIndicator,
        stepSize = stepSize,
        hideInactiveStars = hideInactiveStars,
        style = style,
        painterEmpty = null,
        painterFilled = null,
        onRatingChanged = {
            onValueChange?.invoke(it)
        },
        onValueChange = {
            onValueChange?.invoke(it)
        },
    )
}

@Composable
fun RatingBar(
    value: Float,
    modifier: Modifier = Modifier,
    numOfStars: Int = 5,
    size: Dp = 32.dp,
    spaceBetween: Dp = 6.dp,
    isIndicator: Boolean = false,
    stepSize: StepSize = StepSize.ONE,
    hideInactiveStars: Boolean = false,
    painterEmpty: Painter,
    painterFilled: Painter,
    onValueChange: ((Float) -> Unit)? = null,
    onRatingChanged: ((Float) -> Unit)? = null
) {
    PressAndSlideRatingBar(
        value = value,
        modifier = modifier,
        numOfStars = numOfStars,
        size = size,
        spaceBetween = spaceBetween,
        isIndicator = isIndicator,
        stepSize = stepSize,
        hideInactiveStars = hideInactiveStars,
        style = RatingBarStyle.Default,
        painterEmpty = painterEmpty,
        painterFilled = painterFilled,
        onValueChange = onValueChange,
        onRatingChanged = onRatingChanged
    )
}

@Composable
fun ComposeStars(
    value: Float,
    numOfStars: Int,
    size: Dp,
    spaceBetween: Dp,
    hideInactiveStars: Boolean,
    style: RatingBarStyle,
    painterEmpty: Painter?,
    painterFilled: Painter?
) {

    val ratingPerStar = 1f
    var remainingRating = value

    Row(modifier = Modifier
        .semantics { starRating = value }) {
        for (i in 1..numOfStars) {
            val starRating = when {
                remainingRating == 0f -> {
                    0f
                }

                remainingRating >= ratingPerStar -> {
                    remainingRating -= ratingPerStar
                    1f
                }

                else -> {
                    val fraction = remainingRating / ratingPerStar
                    remainingRating = 0f
                    fraction
                }
            }
            if (hideInactiveStars && starRating == 0.0f)
                break

            RatingStar(
                fraction = starRating,
                style = style,
                modifier = Modifier
                    .padding(
                        start = if (i > 1) spaceBetween else 0.dp,
                        end = if (i < numOfStars) spaceBetween else 0.dp
                    )
                    .size(size = size)
                    .testTag("RatingStar"),
                painterEmpty = painterEmpty, painterFilled = painterFilled
            )
        }
    }
}