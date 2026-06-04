/*
 * Copyright 2022 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.google.samples.apps.nowinandroid.core.designsystem.theme

import android.os.Build
import androidx.annotation.ChecksSdkIntAtLeast
import androidx.annotation.VisibleForTesting
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.surfaceColorAtElevation
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.google.samples.apps.nowinandroid.core.model.data.ThemeBrand

/**
 * Light default theme color scheme
 */
@VisibleForTesting
val LightDefaultColorScheme = lightColorScheme(
    primary = Purple40,
    onPrimary = Color.White,
    primaryContainer = Purple90,
    onPrimaryContainer = Purple10,
    secondary = Orange40,
    onSecondary = Color.White,
    secondaryContainer = Orange90,
    onSecondaryContainer = Orange10,
    tertiary = Blue40,
    onTertiary = Color.White,
    tertiaryContainer = Blue90,
    onTertiaryContainer = Blue10,
    error = Red40,
    onError = Color.White,
    errorContainer = Red90,
    onErrorContainer = Red10,
    background = DarkPurpleGray99,
    onBackground = DarkPurpleGray10,
    surface = DarkPurpleGray99,
    onSurface = DarkPurpleGray10,
    surfaceVariant = PurpleGray90,
    onSurfaceVariant = PurpleGray30,
    inverseSurface = DarkPurpleGray20,
    inverseOnSurface = DarkPurpleGray95,
    outline = PurpleGray50,
)

/**
 * Dark default theme color scheme
 */
@VisibleForTesting
val DarkDefaultColorScheme = darkColorScheme(
    primary = Purple80,
    onPrimary = Purple20,
    primaryContainer = Purple30,
    onPrimaryContainer = Purple90,
    secondary = Orange80,
    onSecondary = Orange20,
    secondaryContainer = Orange30,
    onSecondaryContainer = Orange90,
    tertiary = Blue80,
    onTertiary = Blue20,
    tertiaryContainer = Blue30,
    onTertiaryContainer = Blue90,
    error = Red80,
    onError = Red20,
    errorContainer = Red30,
    onErrorContainer = Red90,
    background = DarkPurpleGray10,
    onBackground = DarkPurpleGray90,
    surface = DarkPurpleGray10,
    onSurface = DarkPurpleGray90,
    surfaceVariant = PurpleGray30,
    onSurfaceVariant = PurpleGray80,
    inverseSurface = DarkPurpleGray90,
    inverseOnSurface = DarkPurpleGray10,
    outline = PurpleGray60,
)

/**
 * Light Android theme color scheme
 */
@VisibleForTesting
val LightAndroidColorScheme = lightColorScheme(
    primary = Green40,
    onPrimary = Color.White,
    primaryContainer = Green90,
    onPrimaryContainer = Green10,
    secondary = DarkGreen40,
    onSecondary = Color.White,
    secondaryContainer = DarkGreen90,
    onSecondaryContainer = DarkGreen10,
    tertiary = Teal40,
    onTertiary = Color.White,
    tertiaryContainer = Teal90,
    onTertiaryContainer = Teal10,
    error = Red40,
    onError = Color.White,
    errorContainer = Red90,
    onErrorContainer = Red10,
    background = DarkGreenGray99,
    onBackground = DarkGreenGray10,
    surface = DarkGreenGray99,
    onSurface = DarkGreenGray10,
    surfaceVariant = GreenGray90,
    onSurfaceVariant = GreenGray30,
    inverseSurface = DarkGreenGray20,
    inverseOnSurface = DarkGreenGray95,
    outline = GreenGray50,
)

/**
 * Dark Android theme color scheme
 */
@VisibleForTesting
val DarkAndroidColorScheme = darkColorScheme(
    primary = Green80,
    onPrimary = Green20,
    primaryContainer = Green30,
    onPrimaryContainer = Green90,
    secondary = DarkGreen80,
    onSecondary = DarkGreen20,
    secondaryContainer = DarkGreen30,
    onSecondaryContainer = DarkGreen90,
    tertiary = Teal80,
    onTertiary = Teal20,
    tertiaryContainer = Teal30,
    onTertiaryContainer = Teal90,
    error = Red80,
    onError = Red20,
    errorContainer = Red30,
    onErrorContainer = Red90,
    background = DarkGreenGray10,
    onBackground = DarkGreenGray90,
    surface = DarkGreenGray10,
    onSurface = DarkGreenGray90,
    surfaceVariant = GreenGray30,
    onSurfaceVariant = GreenGray80,
    inverseSurface = DarkGreenGray90,
    inverseOnSurface = DarkGreenGray10,
    outline = GreenGray60,
)

/**
 * Light Ocean theme color scheme
 */
@VisibleForTesting
val LightOceanColorScheme = lightColorScheme(
    primary = Ocean40,
    onPrimary = Color.White,
    primaryContainer = Ocean90,
    onPrimaryContainer = Ocean10,
    secondary = DarkOcean40,
    onSecondary = Color.White,
    secondaryContainer = DarkOcean90,
    onSecondaryContainer = DarkOcean10,
    tertiary = Cyan40,
    onTertiary = Color.White,
    tertiaryContainer = Cyan90,
    onTertiaryContainer = Cyan10,
    error = Red40,
    onError = Color.White,
    errorContainer = Red90,
    onErrorContainer = Red10,
    background = DarkOceanGray99,
    onBackground = DarkOceanGray10,
    surface = DarkOceanGray99,
    onSurface = DarkOceanGray10,
    surfaceVariant = OceanGray90,
    onSurfaceVariant = OceanGray30,
    inverseSurface = DarkOceanGray20,
    inverseOnSurface = DarkOceanGray95,
    outline = OceanGray50,
)

/**
 * Dark Ocean theme color scheme
 */
@VisibleForTesting
val DarkOceanColorScheme = darkColorScheme(
    primary = Ocean80,
    onPrimary = Ocean20,
    primaryContainer = Ocean30,
    onPrimaryContainer = Ocean90,
    secondary = DarkOcean80,
    onSecondary = DarkOcean20,
    secondaryContainer = DarkOcean30,
    onSecondaryContainer = DarkOcean90,
    tertiary = Cyan80,
    onTertiary = Cyan20,
    tertiaryContainer = Cyan30,
    onTertiaryContainer = Cyan90,
    error = Red80,
    onError = Red20,
    errorContainer = Red30,
    onErrorContainer = Red90,
    background = DarkOceanGray10,
    onBackground = DarkOceanGray90,
    surface = DarkOceanGray10,
    onSurface = DarkOceanGray90,
    surfaceVariant = OceanGray30,
    onSurfaceVariant = OceanGray80,
    inverseSurface = DarkOceanGray90,
    inverseOnSurface = DarkOceanGray10,
    outline = OceanGray60,
)

/**
 * Light Sunset theme color scheme
 */
@VisibleForTesting
val LightSunsetColorScheme = lightColorScheme(
    primary = SunsetOrange40,
    onPrimary = Color.White,
    primaryContainer = SunsetOrange90,
    onPrimaryContainer = SunsetOrange10,
    secondary = SunsetRed40,
    onSecondary = Color.White,
    secondaryContainer = SunsetRed90,
    onSecondaryContainer = SunsetRed10,
    tertiary = Amber40,
    onTertiary = Color.White,
    tertiaryContainer = Amber90,
    onTertiaryContainer = Amber10,
    error = Red40,
    onError = Color.White,
    errorContainer = Red90,
    onErrorContainer = Red10,
    background = DarkSunsetGray99,
    onBackground = DarkSunsetGray10,
    surface = DarkSunsetGray99,
    onSurface = DarkSunsetGray10,
    surfaceVariant = SunsetGray90,
    onSurfaceVariant = SunsetGray30,
    inverseSurface = DarkSunsetGray20,
    inverseOnSurface = DarkSunsetGray95,
    outline = SunsetGray50,
)

/**
 * Dark Sunset theme color scheme
 */
@VisibleForTesting
val DarkSunsetColorScheme = darkColorScheme(
    primary = SunsetOrange80,
    onPrimary = SunsetOrange20,
    primaryContainer = SunsetOrange30,
    onPrimaryContainer = SunsetOrange90,
    secondary = SunsetRed80,
    onSecondary = SunsetRed20,
    secondaryContainer = SunsetRed30,
    onSecondaryContainer = SunsetRed90,
    tertiary = Amber80,
    onTertiary = Amber20,
    tertiaryContainer = Amber30,
    onTertiaryContainer = Amber90,
    error = Red80,
    onError = Red20,
    errorContainer = Red30,
    onErrorContainer = Red90,
    background = DarkSunsetGray10,
    onBackground = DarkSunsetGray90,
    surface = DarkSunsetGray10,
    onSurface = DarkSunsetGray90,
    surfaceVariant = SunsetGray30,
    onSurfaceVariant = SunsetGray80,
    inverseSurface = DarkSunsetGray90,
    inverseOnSurface = DarkSunsetGray10,
    outline = SunsetGray60,
)

/**
 * Light Android gradient colors
 */
val LightAndroidGradientColors = GradientColors(container = DarkGreenGray95)

/**
 * Dark Android gradient colors
 */
val DarkAndroidGradientColors = GradientColors(container = Color.Black)

/**
 * Light Android background theme
 */
val LightAndroidBackgroundTheme = BackgroundTheme(color = DarkGreenGray95)

/**
 * Dark Android background theme
 */
val DarkAndroidBackgroundTheme = BackgroundTheme(color = Color.Black)

/**
 * Light Ocean gradient colors
 */
val LightOceanGradientColors = GradientColors(container = DarkOceanGray95)

/**
 * Dark Ocean gradient colors
 */
val DarkOceanGradientColors = GradientColors(container = Color.Black)

/**
 * Light Ocean background theme
 */
val LightOceanBackgroundTheme = BackgroundTheme(color = DarkOceanGray95)

/**
 * Dark Ocean background theme
 */
val DarkOceanBackgroundTheme = BackgroundTheme(color = Color.Black)

/**
 * Light Sunset gradient colors
 */
val LightSunsetGradientColors = GradientColors(container = DarkSunsetGray95)

/**
 * Dark Sunset gradient colors
 */
val DarkSunsetGradientColors = GradientColors(container = Color.Black)

/**
 * Light Sunset background theme
 */
val LightSunsetBackgroundTheme = BackgroundTheme(color = DarkSunsetGray95)

/**
 * Dark Sunset background theme
 */
val DarkSunsetBackgroundTheme = BackgroundTheme(color = Color.Black)

/**
 * Now in Android theme.
 *
 * @param darkTheme Whether the theme should use a dark color scheme (follows system by default).
 * @param androidTheme Whether the theme should use the Android theme color scheme instead of the
 *        default theme. Kept for backward compatibility; prefer [themeBrand].
 * @param themeBrand The theme brand to use. Takes precedence over [androidTheme] when set to a
 *        non-default value.
 * @param disableDynamicTheming If `true`, disables the use of dynamic theming, even when it is
 *        supported. This parameter has no effect if a custom theme brand is selected.
 */
@Composable
fun NiaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    androidTheme: Boolean = false,
    themeBrand: ThemeBrand = if (androidTheme) ThemeBrand.ANDROID else ThemeBrand.DEFAULT,
    disableDynamicTheming: Boolean = true,
    content: @Composable () -> Unit,
) {
    val isCustomTheme = themeBrand != ThemeBrand.DEFAULT
    // Color scheme
    val colorScheme = when (themeBrand) {
        ThemeBrand.ANDROID -> if (darkTheme) DarkAndroidColorScheme else LightAndroidColorScheme
        ThemeBrand.OCEAN -> if (darkTheme) DarkOceanColorScheme else LightOceanColorScheme
        ThemeBrand.SUNSET -> if (darkTheme) DarkSunsetColorScheme else LightSunsetColorScheme
        ThemeBrand.DEFAULT -> when {
            !disableDynamicTheming && supportsDynamicTheming() -> {
                val context = LocalContext.current
                if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
            }
            else -> if (darkTheme) DarkDefaultColorScheme else LightDefaultColorScheme
        }
    }
    // Gradient colors
    val emptyGradientColors = GradientColors(container = colorScheme.surfaceColorAtElevation(2.dp))
    val defaultGradientColors = GradientColors(
        top = colorScheme.inverseOnSurface,
        bottom = colorScheme.primaryContainer,
        container = colorScheme.surface,
    )
    val gradientColors = when (themeBrand) {
        ThemeBrand.ANDROID -> if (darkTheme) DarkAndroidGradientColors else LightAndroidGradientColors
        ThemeBrand.OCEAN -> if (darkTheme) DarkOceanGradientColors else LightOceanGradientColors
        ThemeBrand.SUNSET -> if (darkTheme) DarkSunsetGradientColors else LightSunsetGradientColors
        ThemeBrand.DEFAULT -> when {
            !disableDynamicTheming && supportsDynamicTheming() -> emptyGradientColors
            else -> defaultGradientColors
        }
    }
    // Background theme
    val defaultBackgroundTheme = BackgroundTheme(
        color = colorScheme.surface,
        tonalElevation = 2.dp,
    )
    val backgroundTheme = when (themeBrand) {
        ThemeBrand.ANDROID -> if (darkTheme) DarkAndroidBackgroundTheme else LightAndroidBackgroundTheme
        ThemeBrand.OCEAN -> if (darkTheme) DarkOceanBackgroundTheme else LightOceanBackgroundTheme
        ThemeBrand.SUNSET -> if (darkTheme) DarkSunsetBackgroundTheme else LightSunsetBackgroundTheme
        ThemeBrand.DEFAULT -> defaultBackgroundTheme
    }
    val tintTheme = when {
        isCustomTheme -> TintTheme()
        !disableDynamicTheming && supportsDynamicTheming() -> TintTheme(colorScheme.primary)
        else -> TintTheme()
    }
    // Composition locals
    CompositionLocalProvider(
        LocalGradientColors provides gradientColors,
        LocalBackgroundTheme provides backgroundTheme,
        LocalTintTheme provides tintTheme,
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = NiaTypography,
            content = content,
        )
    }
}

@ChecksSdkIntAtLeast(api = Build.VERSION_CODES.S)
fun supportsDynamicTheming() = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S
