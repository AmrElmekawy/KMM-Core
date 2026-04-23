package com.superCommerceCore.sharedresources

import androidx.compose.material3.ColorScheme
import androidx.compose.ui.graphics.Color
import com.superCommerceCore.base.constants.SharedConstants.ADAMONLINE
import com.superCommerceCore.base.constants.SharedConstants.ALMUJTAMA
import com.superCommerceCore.base.constants.SharedConstants.ALNAHHAS
import com.superCommerceCore.base.constants.SharedConstants.ETISAL
import com.superCommerceCore.base.constants.SharedConstants.KAREEM
import com.superCommerceCore.base.constants.SharedConstants.KHALIL
import com.superCommerceCore.base.constants.SharedConstants.MEDICINA
import com.superCommerceCore.base.constants.SharedConstants.MPC
import com.superCommerceCore.base.constants.SharedConstants.NAHDETMISR
import com.superCommerceCore.base.constants.SharedConstants.OTE
import com.superCommerceCore.base.constants.SharedConstants.SEIF
import com.superCommerceCore.base.constants.SharedConstants.SHAMS
import com.superCommerceCore.base.constants.SharedConstants.TARSHOUBY
import com.superCommerceCore.base.constants.SharedConstants.SALLY
import com.superCommerceCore.base.constants.SharedConstants.WALEED_TARSHOUBY
import com.superCommerceCore.sharedresources.flavors.adamonline.AdamOnlineDarkColorPalette
import com.superCommerceCore.sharedresources.flavors.adamonline.AdamOnlineLightColorPalette
import com.superCommerceCore.sharedresources.flavors.almujtama.AlmujtamaDarkColorPalette
import com.superCommerceCore.sharedresources.flavors.almujtama.AlmujtamaLightColorPalette
import com.superCommerceCore.sharedresources.flavors.alnahhas.AlNahhasDarkColorPalette
import com.superCommerceCore.sharedresources.flavors.alnahhas.AlnahhasLightColorPalette
import com.superCommerceCore.sharedresources.flavors.etisal.EtisalDarkColorPalette
import com.superCommerceCore.sharedresources.flavors.etisal.EtisalLightColorPalette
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
import com.superCommerceCore.sharedresources.flavors.khalil.KhalilDarkColorPalette
import com.superCommerceCore.sharedresources.flavors.khalil.KhalilLightColorPalette
import com.superCommerceCore.sharedresources.flavors.waleedtarshouby.WaleedTarshoubyDarkColorPalette
import com.superCommerceCore.sharedresources.flavors.sally.SallyDarkColorPalette
import com.superCommerceCore.sharedresources.flavors.sally.SallyLightColorPalette
import com.superCommerceCore.sharedresources.flavors.waleedtarshouby.WaleedTarshoubyLightColorPalette
import com.superCommerceCore.util.extensions.toColor

/**
 * Wrapper class that overrides primary and onPrimaryContainer colors with a dynamic brand color
 * while delegating all other color properties to the base palette.
 */
private class DynamicColorsPaletteWrapper(
    private val basePalette: ColorsPalette,
    private val brandColor: Color,
) : ColorsPalette {
    override val primary: Color get() = brandColor
    override val onPrimary: Color get() = basePalette.onPrimary
    override val primaryContainer: Color get() = basePalette.primaryContainer
    override val onPrimaryContainer: Color get() = brandColor

    override val secondary: Color get() = basePalette.secondary
    override val onSecondary: Color get() = basePalette.onSecondary
    override val secondaryContainer: Color get() = basePalette.secondaryContainer
    override val onSecondaryContainer: Color get() = basePalette.onSecondaryContainer

    override val tertiary: Color get() = basePalette.tertiary
    override val onTertiary: Color get() = basePalette.onTertiary
    override val tertiaryContainer: Color get() = basePalette.tertiaryContainer
    override val onTertiaryContainer: Color get() = basePalette.onTertiaryContainer

    override val error: Color get() = basePalette.error
    override val errorContainer: Color get() = basePalette.errorContainer
    override val onError: Color get() = basePalette.onError
    override val onErrorContainer: Color get() = basePalette.onErrorContainer

    override val surface: Color get() = basePalette.surface
    override val onSurface: Color get() = basePalette.onSurface
    override val surfaceContainer: Color get() = basePalette.surfaceContainer
    override val onSurfaceContainer: Color get() = basePalette.onSurfaceContainer

    override val neutral: Color get() = basePalette.neutral
    override val onNeutral: Color get() = basePalette.onNeutral
    override val neutralContainer: Color get() = basePalette.neutralContainer
    override val onNeutralContainer: Color get() = basePalette.onNeutralContainer

    override val info: Color get() = basePalette.info
    override val infoContainer: Color get() = basePalette.infoContainer
    override val onInfo: Color get() = basePalette.onInfo
    override val onInfoContainer: Color get() = basePalette.onInfoContainer

    override val warning: Color get() = basePalette.warning
    override val warningContainer: Color get() = basePalette.warningContainer
    override val onWarning: Color get() = basePalette.onWarning
    override val onWarningContainer: Color get() = basePalette.onWarningContainer

    override val success: Color get() = basePalette.success
    override val successContainer: Color get() = basePalette.successContainer
    override val onSuccess: Color get() = basePalette.onSuccess
    override val onSuccessContainer: Color get() = basePalette.onSuccessContainer

    override val outline: Color get() = basePalette.outline
    override val outlineVariant: Color get() = basePalette.outlineVariant

    override val background: Color get() = basePalette.background

    override val splashBackground: Color get() = basePalette.splashBackground
}

/**
 * Safely parses a hex color string to Color.
 * Returns null if the string is null, empty, or cannot be parsed.
 */
private fun String?.toColorOrNull(): Color? {
    if (this.isNullOrBlank()) return null
    return try {
        this.toColor()
    } catch (e: Exception) {
        null
    }
}

data object ColorsUtil {
    fun getColor(flavor: String, darkTheme: Boolean, brandColorHex: String? = null): Any {
        println("getColor: $flavor, $darkTheme, brandColor: $brandColorHex")

        // Get the color palette based on the flavor and theme

        val colorsPalette = getColorPalate(flavor, darkTheme, brandColorHex)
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

    fun getColorPalate(
        flavor: String,
        darkTheme: Boolean,
        brandColorHex: String? = null
    ): ColorsPalette {
        val basePalette = when {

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

            flavor.contains(WALEED_TARSHOUBY) -> if (darkTheme) {
                WaleedTarshoubyDarkColorPalette
            } else {
                WaleedTarshoubyLightColorPalette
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

            flavor.contains(ETISAL) -> if (darkTheme) {
                EtisalDarkColorPalette
            } else {
                EtisalLightColorPalette
            }

            flavor.contains(KHALIL) -> if (darkTheme) {
                KhalilDarkColorPalette
            } else {
                KhalilLightColorPalette
            }

            flavor.contains(SALLY) -> if (darkTheme) {
                SallyDarkColorPalette
            } else {
                SallyLightColorPalette
            }

            else -> if (darkTheme) {
                AlmujtamaDarkColorPalette
            } else {
                AlmujtamaLightColorPalette
            }
        }

        // Apply brand color override if available
        val brandColor = brandColorHex.toColorOrNull()
        return if (brandColor != null) {
            DynamicColorsPaletteWrapper(basePalette, brandColor)
        } else {
            basePalette
        }
    }
}