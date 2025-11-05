package com.superCommerceCore.sharedresources

import androidx.compose.material3.ColorScheme
import androidx.compose.ui.graphics.Color
import com.superCommerceCore.base.constants.SharedConstants.ALMUJTAMA
import com.superCommerceCore.base.constants.SharedConstants.ALNAHHAS
import com.superCommerceCore.base.constants.SharedConstants.MEDICINA
import com.superCommerceCore.base.constants.SharedConstants.MPC
import com.superCommerceCore.base.constants.SharedConstants.NAHDETMISR
import com.superCommerceCore.base.constants.SharedConstants.OTE
import com.superCommerceCore.base.constants.SharedConstants.SEIF
import com.superCommerceCore.base.constants.SharedConstants.SHAMS
import com.superCommerceCore.base.constants.SharedConstants.TARSHOUBY
import com.superCommerceCore.sharedresources.flavors.almujtama.AlmujtamaDarkColorPalette
import com.superCommerceCore.sharedresources.flavors.almujtama.AlmujtamaLightColorPalette
import com.superCommerceCore.sharedresources.flavors.alnahhas.AlNahhasDarkColorPalette
import com.superCommerceCore.sharedresources.flavors.alnahhas.AlnahhasLightColorPalette
import com.superCommerceCore.sharedresources.flavors.medicina.MedicinaDarkColorPalette
import com.superCommerceCore.sharedresources.flavors.medicina.MedicinaLightColorPalette
import com.superCommerceCore.sharedresources.flavors.mpc.MpcDarkColorPalette
import com.superCommerceCore.sharedresources.flavors.mpc.MpcLightColorPalette
import com.superCommerceCore.sharedresources.flavors.nahdetmisr.NahdetMisrDarkColorPalette
import com.superCommerceCore.sharedresources.flavors.nahdetmisr.NahdetMisrLightColorPalette
import com.superCommerceCore.sharedresources.flavors.ote.OteDarkColorPalette
import com.superCommerceCore.sharedresources.flavors.ote.OteLightColorPalette
import com.superCommerceCore.sharedresources.flavors.seif.SeifDarkColorPalette
import com.superCommerceCore.sharedresources.flavors.seif.SeifLightColorPalette
import com.superCommerceCore.sharedresources.flavors.shams.ShamsDarkColorPalette
import com.superCommerceCore.sharedresources.flavors.shams.ShamsLightColorPalette

data object ColorsUtil {
    fun getColor(flavor: String, darkTheme: Boolean): Any {
        println("getColor: $flavor, $darkTheme")

        // Get the color palette based on the flavor and theme
        val colorsPalette: ColorsPalette = when {

            flavor.contains(ALMUJTAMA) -> if (darkTheme) {
                AlmujtamaDarkColorPalette
            } else {
                AlmujtamaLightColorPalette
            }

            flavor.contains(SEIF) -> if (darkTheme) {
                SeifDarkColorPalette
            } else {
                SeifLightColorPalette
            }

            flavor.contains(MPC) -> if (darkTheme) {
                MpcDarkColorPalette
            } else {
                MpcLightColorPalette
            }

            flavor.contains(MEDICINA) -> if (darkTheme) {
                MedicinaDarkColorPalette
            } else {
                MedicinaLightColorPalette
            }

            flavor.contains(ALNAHHAS) -> if (darkTheme) {
                AlNahhasDarkColorPalette
            } else {
                AlnahhasLightColorPalette
            }

            flavor.contains(NAHDETMISR) -> if (darkTheme) {
                NahdetMisrDarkColorPalette
            } else {
                NahdetMisrLightColorPalette
            }

            flavor.contains(SHAMS) -> if (darkTheme) {
                ShamsDarkColorPalette
            } else {
                ShamsLightColorPalette
            }

            flavor.contains(TARSHOUBY) -> if (darkTheme) {
                MedicinaDarkColorPalette
            } else {
                MedicinaLightColorPalette
            }

            flavor.contains(OTE) -> if (darkTheme) {
                OteDarkColorPalette
            } else {
                OteLightColorPalette
            }

            else -> if (darkTheme) {
                AlmujtamaDarkColorPalette
            } else {
                AlmujtamaLightColorPalette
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