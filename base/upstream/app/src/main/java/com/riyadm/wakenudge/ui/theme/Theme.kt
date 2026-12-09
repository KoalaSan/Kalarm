package com.riyadm.wakenudge.ui.theme

import android.app.Activity
import android.graphics.Color.parseColor
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import com.koalasa.kui.KuiMode
import com.koalasa.kui.KuiStyle
import com.koalasa.kui.KuiTheme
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
    val style = when (themeMode) {
        ThemeMode.EGIRL -> KuiStyle.EGIRL
        ThemeMode.KAWAII -> KuiStyle.KAWAII
        else -> KuiStyle.MINIMAL
    }
    val mode = when (themeMode) {
        ThemeMode.LIGHT -> KuiMode.LIGHT
        ThemeMode.DARK, ThemeMode.AMOLED, ThemeMode.EGIRL, ThemeMode.KAWAII -> KuiMode.DARK
        else -> KuiMode.SYSTEM
    }
    val accent = runCatching { Color(parseColor(accentHex.trim())) }.getOrNull()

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
        KuiTheme(
            style = style,
            mode = mode,
            content = content,
            accent = accent,
            dynamicColor = useDynamic,
            context = context,
            amoled = themeMode == ThemeMode.AMOLED,
            typography = WakeTypography,
            shapes = WakeShapes,
        )
    }
}
