package com.riyadm.wakenudge.ui.theme

import android.app.Activity
import android.graphics.Color.parseColor
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import com.riyadm.wakenudge.domain.model.ThemeMode

/**
 * Kalarm's theme system: three visual identities plus system/light/dark modes and an independent accent override.
 * with light, dark and pure-black AMOLED variants.
 */
@Composable
fun WakeNudgeTheme(
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    dynamicColor: Boolean = true,
    haptics: Boolean = true,
    accentHex: String = "",
    content: @Composable () -> Unit,
) {
    val systemDark = isSystemInDarkTheme()
    val dark = when (themeMode) {
        ThemeMode.SYSTEM -> systemDark
        ThemeMode.LIGHT -> false
        ThemeMode.DARK, ThemeMode.AMOLED, ThemeMode.EGIRL, ThemeMode.KAWAII -> true
        ThemeMode.MINIMALIST -> systemDark
    }
    val context = LocalContext.current
    val useDynamic = dynamicColor && themeMode in setOf(ThemeMode.SYSTEM, ThemeMode.LIGHT, ThemeMode.DARK, ThemeMode.AMOLED) && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S
    var scheme: ColorScheme = when {
        useDynamic && dark -> dynamicDarkColorScheme(context)
        useDynamic -> dynamicLightColorScheme(context)
        themeMode == ThemeMode.MINIMALIST && dark -> MinimalistDark
        themeMode == ThemeMode.MINIMALIST -> MinimalistLight
        themeMode == ThemeMode.EGIRL && dark -> EgirlDark
        themeMode == ThemeMode.EGIRL -> EgirlLight
        themeMode == ThemeMode.KAWAII && dark -> KawaiiDark
        themeMode == ThemeMode.KAWAII -> KawaiiLight
        dark -> DarkColors
        else -> LightColors
    }
    if (themeMode == ThemeMode.AMOLED) scheme = scheme.amoled()
    runCatching { parseColor(accentHex.trim()).let { scheme = scheme.copy(primary = androidx.compose.ui.graphics.Color(it), inversePrimary = androidx.compose.ui.graphics.Color(it)) } }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window ?: return@SideEffect
            val controller = WindowCompat.getInsetsController(window, view)
            controller.isAppearanceLightStatusBars = !dark
            controller.isAppearanceLightNavigationBars = !dark
        }
    }

    CompositionLocalProvider(LocalWakeHaptics provides rememberWakeHaptics(haptics)) {
        MaterialTheme(colorScheme = scheme, typography = WakeTypography, shapes = WakeShapes, content = content)
    }
}
