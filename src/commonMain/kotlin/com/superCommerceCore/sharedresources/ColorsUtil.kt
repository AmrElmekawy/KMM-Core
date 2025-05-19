package com.superCommerceCore.sharedresources

import androidx.compose.material3.ColorScheme
import androidx.compose.ui.graphics.Color
import com.superCommerceCore.base.constants.SharedConstants.ALMUJTAMA
import com.superCommerceCore.base.constants.SharedConstants.ALSADHAN
import com.superCommerceCore.base.constants.SharedConstants.MEDICINA
import com.superCommerceCore.base.constants.SharedConstants.NABDA
import com.superCommerceCore.base.constants.SharedConstants.TARSHOUBY
import com.superCommerceCore.sharedresources.flavors.almujtama.AlmujtamaDarkColorPalette
import com.superCommerceCore.sharedresources.flavors.almujtama.AlmujtamaLightColorPalette
import com.superCommerceCore.sharedresources.flavors.medicina.MedicinaDarkColorPalette
import com.superCommerceCore.sharedresources.flavors.medicina.MedicinaLightColorPalette
import com.superCommerceCore.sharedresources.flavors.nabda.NabdaDarkColorPalette
import com.superCommerceCore.sharedresources.flavors.nabda.NabdaLightColorPalette
import com.superCommerceCore.sharedresources.flavors.sadhan.SadhanDarkColorPalette
import com.superCommerceCore.sharedresources.flavors.sadhan.SadhanLightColorPalette

data object ColorsUtil {
    fun getColor(flavor: String, darkTheme: Boolean): Any {
        println("getColor: $flavor, $darkTheme")

        // Get the color palette based on the flavor and theme
        val colorsPalette: ColorsPalette = when {
            flavor.contains(ALSADHAN) -> if (darkTheme) {
                SadhanDarkColorPalette
            } else {
                SadhanLightColorPalette
            }

            flavor.contains(NABDA) -> if (darkTheme) {
                NabdaDarkColorPalette
            } else {
                NabdaLightColorPalette
            }

            flavor.contains(MEDICINA) -> if (darkTheme) {
                MedicinaDarkColorPalette
            } else {
                MedicinaLightColorPalette
            }

            flavor.contains(ALMUJTAMA) -> if (darkTheme) {
                AlmujtamaDarkColorPalette
            } else {
                AlmujtamaLightColorPalette
            }

            flavor.contains(TARSHOUBY) -> if (darkTheme) {
                MedicinaDarkColorPalette
            } else {
                MedicinaLightColorPalette
            }

            else -> if (darkTheme) {
                SadhanDarkColorPalette
            } else {
                SadhanLightColorPalette
            }
        }

        return ColorScheme(
            primary = colorsPalette.primary as Color,
            onPrimary = colorsPalette.onPrimary as Color,
            primaryContainer = colorsPalette.primaryContainer as Color,
            onPrimaryContainer = colorsPalette.onPrimaryContainer as Color,

            secondary = colorsPalette.secondary as Color,
            onSecondary = colorsPalette.onSecondary as Color,
            secondaryContainer = colorsPalette.secondaryContainer as Color,
            onSecondaryContainer = colorsPalette.onSecondaryContainer as Color,

            tertiary = colorsPalette.tertiary as Color,
            onTertiary = colorsPalette.onTertiary as Color,
            tertiaryContainer = colorsPalette.tertiaryContainer as Color,
            onTertiaryContainer = colorsPalette.onTertiaryContainer as Color,

            error = colorsPalette.error as Color,
            errorContainer = colorsPalette.errorContainer as Color,
            onError = colorsPalette.onError as Color,
            onErrorContainer = colorsPalette.onErrorContainer as Color,

            surface = colorsPalette.surface as Color,
            onSurface = colorsPalette.onSurface as Color,
            surfaceVariant = colorsPalette.surfaceContainer as Color,
            onSurfaceVariant = colorsPalette.onSurfaceContainer as Color,

            outline = colorsPalette.outline as Color,
            outlineVariant = colorsPalette.outlineVariant as Color,

            background = colorsPalette.background as Color,

            //unused
            onBackground = colorsPalette.primary as Color,
            inverseSurface = colorsPalette.primary as Color,
            inverseOnSurface = colorsPalette.primary as Color,
            inversePrimary = colorsPalette.primary as Color,
            surfaceTint = colorsPalette.primary as Color,
            scrim = colorsPalette.primary as Color,
        )
    }
}