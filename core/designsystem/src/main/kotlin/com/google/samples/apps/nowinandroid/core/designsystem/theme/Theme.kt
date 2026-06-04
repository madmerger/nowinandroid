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
 * Light Ocean theme color scheme
 */
@VisibleForTesting
val LightOceanColorScheme = lightColorScheme(
    primary = Cyan40,
    onPrimary = Color.White,
    primaryContainer = Cyan90,
    onPrimaryContainer = Cyan10,
    secondary = DeepBlue40,
    onSecondary = Color.White,
    secondaryContainer = DeepBlue90,
    onSecondaryContainer = DeepBlue10,
    tertiary = Teal40,
    onTertiary = Color.White,
    tertiaryContainer = Teal90,
    onTertiaryContainer = Teal10,
    error = Red40,
    onError = Color.White,
    errorContainer = Red90,
    onErrorContainer = Red10,
    background = CyanGray99,
    onBackground = CyanGray10,
    surface = CyanGray99,
    onSurface = CyanGray10,
    surfaceVariant = CyanGray90,
    onSurfaceVariant = CyanGray30,
    inverseSurface = CyanGray20,
    inverseOnSurface = CyanGray95,
    outline = CyanGray50,
)

/**
 * Dark Ocean theme color scheme
 */
@VisibleForTesting
val DarkOceanColorScheme = darkColorScheme(
    primary = Cyan80,
    onPrimary = Cyan20,
    primaryContainer = Cyan30,
    onPrimaryContainer = Cyan90,
    secondary = DeepBlue80,
    onSecondary = DeepBlue20,
    secondaryContainer = DeepBlue30,
    onSecondaryContainer = DeepBlue90,
    tertiary = Teal80,
    onTertiary = Teal20,
    tertiaryContainer = Teal30,
    onTertiaryContainer = Teal90,
    error = Red80,
    onError = Red20,
    errorContainer = Red30,
    onErrorContainer = Red90,
    background = CyanGray10,
    onBackground = CyanGray90,
    surface = CyanGray10,
    onSurface = CyanGray90,
    surfaceVariant = CyanGray30,
    onSurfaceVariant = CyanGray80,
    inverseSurface = CyanGray90,
    inverseOnSurface = CyanGray10,
    outline = CyanGray60,
)

val LightOceanGradientColors = GradientColors(container = CyanGray95)
val DarkOceanGradientColors = GradientColors(container = Color.Black)
val LightOceanBackgroundTheme = BackgroundTheme(color = CyanGray95)
val DarkOceanBackgroundTheme = BackgroundTheme(color = Color.Black)

/**
 * Light Sunset theme color scheme
 */
@VisibleForTesting
val LightSunsetColorScheme = lightColorScheme(
    primary = DeepOrange40,
    onPrimary = Color.White,
    primaryContainer = DeepOrange90,
    onPrimaryContainer = DeepOrange10,
    secondary = Amber40,
    onSecondary = Color.White,
    secondaryContainer = Amber90,
    onSecondaryContainer = Amber10,
    tertiary = Orange40,
    onTertiary = Color.White,
    tertiaryContainer = Orange90,
    onTertiaryContainer = Orange10,
    error = Red40,
    onError = Color.White,
    errorContainer = Red90,
    onErrorContainer = Red10,
    background = WarmGray99,
    onBackground = WarmGray10,
    surface = WarmGray99,
    onSurface = WarmGray10,
    surfaceVariant = WarmGray90,
    onSurfaceVariant = WarmGray30,
    inverseSurface = WarmGray20,
    inverseOnSurface = WarmGray95,
    outline = WarmGray50,
)

/**
 * Dark Sunset theme color scheme
 */
@VisibleForTesting
val DarkSunsetColorScheme = darkColorScheme(
    primary = DeepOrange80,
    onPrimary = DeepOrange20,
    primaryContainer = DeepOrange30,
    onPrimaryContainer = DeepOrange90,
    secondary = Amber80,
    onSecondary = Amber20,
    secondaryContainer = Amber30,
    onSecondaryContainer = Amber90,
    tertiary = Orange80,
    onTertiary = Orange20,
    tertiaryContainer = Orange30,
    onTertiaryContainer = Orange90,
    error = Red80,
    onError = Red20,
    errorContainer = Red30,
    onErrorContainer = Red90,
    background = WarmGray10,
    onBackground = WarmGray90,
    surface = WarmGray10,
    onSurface = WarmGray90,
    surfaceVariant = WarmGray30,
    onSurfaceVariant = WarmGray80,
    inverseSurface = WarmGray90,
    inverseOnSurface = WarmGray10,
    outline = WarmGray60,
)

val LightSunsetGradientColors = GradientColors(container = WarmGray95)
val DarkSunsetGradientColors = GradientColors(container = Color.Black)
val LightSunsetBackgroundTheme = BackgroundTheme(color = WarmGray95)
val DarkSunsetBackgroundTheme = BackgroundTheme(color = Color.Black)

/**
 * Light Monochrome theme color scheme
 */
@VisibleForTesting
val LightMonochromeColorScheme = lightColorScheme(
    primary = Gray40,
    onPrimary = Color.White,
    primaryContainer = Gray90,
    onPrimaryContainer = Gray10,
    secondary = CoolGray40,
    onSecondary = Color.White,
    secondaryContainer = CoolGray90,
    onSecondaryContainer = CoolGray10,
    tertiary = CoolGray40,
    onTertiary = Color.White,
    tertiaryContainer = CoolGray90,
    onTertiaryContainer = CoolGray10,
    error = Red40,
    onError = Color.White,
    errorContainer = Red90,
    onErrorContainer = Red10,
    background = CoolGray99,
    onBackground = CoolGray10,
    surface = CoolGray99,
    onSurface = CoolGray10,
    surfaceVariant = CoolGray90,
    onSurfaceVariant = CoolGray30,
    inverseSurface = CoolGray20,
    inverseOnSurface = CoolGray95,
    outline = CoolGray50,
)

/**
 * Dark Monochrome theme color scheme
 */
@VisibleForTesting
val DarkMonochromeColorScheme = darkColorScheme(
    primary = Gray80,
    onPrimary = Gray20,
    primaryContainer = Gray30,
    onPrimaryContainer = Gray90,
    secondary = CoolGray80,
    onSecondary = CoolGray20,
    secondaryContainer = CoolGray30,
    onSecondaryContainer = CoolGray90,
    tertiary = CoolGray80,
    onTertiary = CoolGray20,
    tertiaryContainer = CoolGray30,
    onTertiaryContainer = CoolGray90,
    error = Red80,
    onError = Red20,
    errorContainer = Red30,
    onErrorContainer = Red90,
    background = CoolGray10,
    onBackground = CoolGray90,
    surface = CoolGray10,
    onSurface = CoolGray90,
    surfaceVariant = CoolGray30,
    onSurfaceVariant = CoolGray80,
    inverseSurface = CoolGray90,
    inverseOnSurface = CoolGray10,
    outline = CoolGray60,
)

val LightMonochromeGradientColors = GradientColors(container = CoolGray95)
val DarkMonochromeGradientColors = GradientColors(container = Color.Black)
val LightMonochromeBackgroundTheme = BackgroundTheme(color = CoolGray95)
val DarkMonochromeBackgroundTheme = BackgroundTheme(color = Color.Black)

/**
 * Now in Android theme.
 *
 * @param darkTheme Whether the theme should use a dark color scheme (follows system by default).
 * @param themeBrand The theme brand to use. Dynamic Color is only available for [ThemeBrand.DEFAULT].
 * @param disableDynamicTheming If `true`, disables the use of dynamic theming, even when it is
 *        supported. This parameter has no effect if [themeBrand] is not [ThemeBrand.DEFAULT].
 */
@Composable
fun NiaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    themeBrand: ThemeBrand = ThemeBrand.DEFAULT,
    disableDynamicTheming: Boolean = true,
    content: @Composable () -> Unit,
) {
    // Color scheme
    val colorScheme = when (themeBrand) {
        ThemeBrand.ANDROID -> if (darkTheme) DarkAndroidColorScheme else LightAndroidColorScheme
        ThemeBrand.OCEAN -> if (darkTheme) DarkOceanColorScheme else LightOceanColorScheme
        ThemeBrand.SUNSET -> if (darkTheme) DarkSunsetColorScheme else LightSunsetColorScheme
        ThemeBrand.MONOCHROME -> if (darkTheme) DarkMonochromeColorScheme else LightMonochromeColorScheme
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
        ThemeBrand.MONOCHROME -> if (darkTheme) DarkMonochromeGradientColors else LightMonochromeGradientColors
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
        ThemeBrand.MONOCHROME -> if (darkTheme) DarkMonochromeBackgroundTheme else LightMonochromeBackgroundTheme
        ThemeBrand.DEFAULT -> defaultBackgroundTheme
    }
    val tintTheme = when (themeBrand) {
        ThemeBrand.DEFAULT -> when {
            !disableDynamicTheming && supportsDynamicTheming() -> TintTheme(colorScheme.primary)
            else -> TintTheme()
        }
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
