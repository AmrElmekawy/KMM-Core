package com.superCommerceCore.sharedresources

import androidx.compose.ui.graphics.Color


interface ColorsPalette {

    val primary: Color
    val onPrimary: Color
    val primaryContainer: Color
    val onPrimaryContainer: Color

    val secondary: Color
    val onSecondary: Color
    val secondaryContainer: Color
    val onSecondaryContainer: Color

    val tertiary: Color
    val onTertiary: Color
    val tertiaryContainer: Color
    val onTertiaryContainer: Color

    val error: Color
    val errorContainer: Color
    val onError: Color
    val onErrorContainer: Color

    val surface: Color
    val onSurface: Color
    val surfaceContainer: Color
    val onSurfaceContainer: Color

    val neutral: Color
    val onNeutral: Color
    val neutralContainer: Color
    val onNeutralContainer: Color

    val info: Color
    val infoContainer: Color
    val onInfo: Color
    val onInfoContainer: Color

    val warning: Color
    val warningContainer: Color
    val onWarning: Color
    val onWarningContainer: Color

    val success: Color
    val successContainer: Color
    val onSuccess: Color
    val onSuccessContainer: Color

    val outline: Color
    val outlineVariant: Color

    val background: Color

    val splashBackground: Color get() = Color(0xFFFFFFFF)
}



