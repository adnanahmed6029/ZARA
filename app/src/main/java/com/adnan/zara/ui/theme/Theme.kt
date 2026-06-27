package com.adnan.zara.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = Indigo,
    onPrimary = Color.White,
    secondary = Violet,
    background = LightBackground,
    surface = LightSurface,
    onBackground = LightTextPrimary,
    onSurface = LightTextPrimary,
    surfaceVariant = LightSettingsCard,
    outline = LightDivider
)

private val DarkColorScheme = darkColorScheme(
    primary = IndigoLight,
    onPrimary = DarkBackground,
    secondary = VioletLight,
    background = DarkBackground,
    surface = DarkSurface,
    onBackground = DarkTextPrimary,
    onSurface = DarkTextPrimary,
    surfaceVariant = DarkSettingsCard,
    outline = DarkDivider
)

@Immutable
data class ZaraColors(
    val cardBackground: Color,
    val insetCardBackground: Color,
    val settingsCard: Color,
    val inputBackground: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val divider: Color,
    val navActive: Color,
    val navInactive: Color,
    val shadowDark: Color,
    val shadowLight: Color,
    val accentIndigo: Color,
    val accentViolet: Color,
    val headerBackground: Color,
    val navBarBackground: Color
)

val LightZaraColors = ZaraColors(
    cardBackground = LightCardBackground,
    insetCardBackground = Color(0xFFEDEEF4).copy(alpha = 0.3f),
    settingsCard = LightSettingsCard,
    inputBackground = LightInputBackground,
    textPrimary = LightTextPrimary,
    textSecondary = LightTextSecondary,
    divider = LightDivider,
    navActive = LightNavActive,
    navInactive = LightNavInactive,
    shadowDark = LightShadowDark,
    shadowLight = LightShadowLight,
    accentIndigo = Indigo,
    accentViolet = Violet,
    headerBackground = LightBackground,
    navBarBackground = LightBackground
)

val DarkZaraColors = ZaraColors(
    cardBackground = DarkCardBackground,
    insetCardBackground = Color(0xFF31394D).copy(alpha = 0.2f),
    settingsCard = DarkSettingsCard,
    inputBackground = DarkInputBackground,
    textPrimary = DarkTextPrimary,
    textSecondary = DarkTextSecondary,
    divider = DarkDivider,
    navActive = DarkNavActive,
    navInactive = DarkNavInactive,
    shadowDark = DarkShadowDark,
    shadowLight = DarkShadowLight,
    accentIndigo = IndigoLight,
    accentViolet = VioletLight,
    headerBackground = Color(0xCC0B1326),
    navBarBackground = Color(0xE60B1326)
)

val LocalZaraColors = staticCompositionLocalOf { LightZaraColors }

@Composable
fun ZaraTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val zaraColors = if (darkTheme) DarkZaraColors else LightZaraColors

    CompositionLocalProvider(LocalZaraColors provides zaraColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = ZaraTypography,
            content = content
        )
    }
}
