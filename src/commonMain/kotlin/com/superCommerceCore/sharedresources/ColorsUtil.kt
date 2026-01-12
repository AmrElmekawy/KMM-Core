package com.superCommerceCore.sharedresources

import androidx.compose.material3.ColorScheme
import com.superCommerceCore.base.constants.SharedConstants.ADAMONLINE
import com.superCommerceCore.base.constants.SharedConstants.ALMUJTAMA
import com.superCommerceCore.base.constants.SharedConstants.ALNAHHAS
import com.superCommerceCore.base.constants.SharedConstants.KAREEM
import com.superCommerceCore.base.constants.SharedConstants.MEDICINA
import com.superCommerceCore.base.constants.SharedConstants.MPC
import com.superCommerceCore.base.constants.SharedConstants.NAHDETMISR
import com.superCommerceCore.base.constants.SharedConstants.OTE
import com.superCommerceCore.base.constants.SharedConstants.SEIF
import com.superCommerceCore.base.constants.SharedConstants.SHAMS
import com.superCommerceCore.base.constants.SharedConstants.TARSHOUBY
import com.superCommerceCore.sharedresources.flavors.adamonline.AdamOnlineDarkColorPalette
import com.superCommerceCore.sharedresources.flavors.adamonline.AdamOnlineLightColorPalette
import com.superCommerceCore.sharedresources.flavors.almujtama.AlmujtamaDarkColorPalette
import com.superCommerceCore.sharedresources.flavors.almujtama.AlmujtamaLightColorPalette
import com.superCommerceCore.sharedresources.flavors.alnahhas.AlNahhasDarkColorPalette
import com.superCommerceCore.sharedresources.flavors.alnahhas.AlnahhasLightColorPalette
import com.superCommerceCore.sharedresources.flavors.kareem.KareemDarkColorPalette
import com.superCommerceCore.sharedresources.flavors.kareem.KareemLightColorPalette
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

        val colorsPalette = getColorPalate(flavor, darkTheme)
        return ColorScheme(
            primary = colorsPalette.primary,
            onPrimary = colorsPalette.onPrimary,
            primaryContainer = colorsPalette.primaryContainer,
            onPrimaryContainer = colorsPalette.onPrimaryContainer,

            secondary = colorsPalette.secondary,
            onSecondary = colorsPalette.onSecondary,
            secondaryContainer = colorsPalette.secondaryContainer,
            onSecondaryContainer = colorsPalette.onSecondaryContainer,

            tertiary = colorsPalette.tertiary,
            onTertiary = colorsPalette.onTertiary,
            tertiaryContainer = colorsPalette.tertiaryContainer,
            onTertiaryContainer = colorsPalette.onTertiaryContainer,

            error = colorsPalette.error,
            errorContainer = colorsPalette.errorContainer,
            onError = colorsPalette.onError,
            onErrorContainer = colorsPalette.onErrorContainer,

            surface = colorsPalette.surface,
            onSurface = colorsPalette.onSurface,
            surfaceVariant = colorsPalette.surfaceContainer,
            onSurfaceVariant = colorsPalette.onSurfaceContainer,

            outline = colorsPalette.outline,
            outlineVariant = colorsPalette.outlineVariant,

            background = colorsPalette.background,

            //unused
            onBackground = colorsPalette.primary,
            inverseSurface = colorsPalette.primary,
            inverseOnSurface = colorsPalette.primary,
            inversePrimary = colorsPalette.primary,
            surfaceTint = colorsPalette.primary,
            scrim = colorsPalette.primary,
        )
    }

    fun getColorPalate(flavor: String, darkTheme: Boolean): ColorsPalette {
        return when {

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

            flavor.contains(ADAMONLINE) -> if (darkTheme) {
                AdamOnlineDarkColorPalette
            } else {
                AdamOnlineLightColorPalette
            }

            flavor.contains(KAREEM) -> if (darkTheme) {
                KareemDarkColorPalette
            } else {
                KareemLightColorPalette
            }

            else -> if (darkTheme) {
                AlmujtamaDarkColorPalette
            } else {
                AlmujtamaLightColorPalette
            }
        }
    }
}