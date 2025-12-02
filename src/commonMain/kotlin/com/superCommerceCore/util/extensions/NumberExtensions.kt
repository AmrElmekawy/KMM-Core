package com.superCommerceCore.util.extensions

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.pow
import kotlin.random.Random

fun Int.isOdd(): Boolean = this % 2 != 0

fun Double.round(decimals: Int = 2): Double {
    val factor = 10.0.pow(decimals)
    return kotlin.math.round(this * factor) / factor
}

fun Float.round(decimals: Int = 2): Float {
    val factor = 10f.pow(decimals)
    return kotlin.math.round(this * factor) / factor
}

fun Double?.equalZero() = this == 0.0

fun Int?.toBoolean() = this == 1

fun Int?.orZero() = this ?: 0

fun Int?.orRandom() = this ?: Random.nextInt()

fun Int?.orOne() = this ?: 1

fun Float?.orZero() = this ?: 0f

fun Double?.orZero() = this ?: 0.toDouble()

fun Long?.orZero() = this ?: 0L

fun Float.half() = this.div(2)

fun Float.quarter() = this.div(2)

fun Int.half() = this.div(2)

fun Int.quarter() = this.div(2)

fun Int.negative() = this.times(-1)

fun Float.negative() = this.times(-1)

fun Float.inRange(number: Float, tolerance: Int): Boolean {
    return this in (number - tolerance)..(number + tolerance)
}

fun Int.isPositive() = this > 0

fun Int.isNegative() = this < 0

fun Float.isPositive() = this > 0

fun Float.isNegative() = this < 0

fun Double.isPositive() = this > 0

fun Double.isNegative() = this < 0

fun Int.divOrZero(number: Int): Int {
    return if (number == 0) 0
    else this / number
}

fun Int.halfOrZero() = this.divOrZero(2)

fun Int.quarterOrZero() = this.divOrZero(4)

fun Int?.stringOrDash(): String {
    return if (this != null && this != 0) {
        this.toString()
    } else {
        "-"
    }
}

fun Int.isMoreThanOne() = this > 1

fun Dp?.orZero() = this ?: 0.dp

expect fun Double.formatToComma(): String

fun Double.truncate(decimalsCount: Int): Double {
    val multiplier = 10.0.pow(decimalsCount.toDouble())
    return (this * multiplier).toInt() / multiplier
}

fun Float.truncate(decimalsCount: Int): Float {
    val multiplier = 10.0.pow(decimalsCount.toDouble())
    return (this * multiplier).toInt() / multiplier.toFloat()
}

fun Float.formatToCurrency(currency: String = "$", addSpace: Boolean = true): String {
    return this.toDouble().formatToCurrency(
        currency = currency,
        addSpace = addSpace
    )
}

fun Double.formatToCurrency(currency: String = "$", addSpace: Boolean = true): String {
    val formattedAmount = this.formatToMaxTwoDecimals()
    return if (addSpace) {
        "$currency $formattedAmount"
    } else {
        "$currency$formattedAmount"
    }
}

fun Double.formatToMaxTwoDecimals(): String {
    return this.format(decimalsCount = 2)
}

expect fun Double.format(decimalsCount: Int): String

fun Double?.toFormattedString(): String {
    val value = this.orZero()
    return if (value % 1.0 == 0.0) {
        value.toInt().toString()
    } else {
        value.toString()
    }
}
