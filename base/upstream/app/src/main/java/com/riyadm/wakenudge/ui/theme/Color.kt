package com.riyadm.wakenudge.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// Brand palette: night indigo, sunrise coral, sun yellow. Used when wallpaper colours are unavailable (Android < 12)
// or switched off.
internal val LightColors = lightColorScheme(
    primary = Color(0xFF5646C4),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFE5DFFF),
    onPrimaryContainer = Color(0xFF190068),
    inversePrimary = Color(0xFFC8BFFF),
    secondary = Color(0xFF605C72),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFE6DFF9),
    onSecondaryContainer = Color(0xFF1D192C),
    tertiary = Color(0xFF9A4524),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFFFDBCD),
    onTertiaryContainer = Color(0xFF390C00),
    background = Color(0xFFFCF8FF),
    onBackground = Color(0xFF1C1B20),
    surface = Color(0xFFFCF8FF),
    onSurface = Color(0xFF1C1B20),
    surfaceVariant = Color(0xFFE6E0EB),
    onSurfaceVariant = Color(0xFF48454F),
    surfaceTint = Color(0xFF5646C4),
    inverseSurface = Color(0xFF313036),
    inverseOnSurface = Color(0xFFF3EFF7),
    error = Color(0xFFBA1A1A),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF410002),
    outline = Color(0xFF79757F),
    outlineVariant = Color(0xFFC9C4D0),
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFFFCF8FF),
    surfaceDim = Color(0xFFDCD8E0),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFF6F2FA),
    surfaceContainer = Color(0xFFF0ECF4),
    surfaceContainerHigh = Color(0xFFEBE6EF),
    surfaceContainerHighest = Color(0xFFE5E1E9),
)

internal val DarkColors = darkColorScheme(
    primary = Color(0xFFC8BFFF),
    onPrimary = Color(0xFF2B1A96),
    primaryContainer = Color(0xFF402FAC),
    onPrimaryContainer = Color(0xFFE5DFFF),
    inversePrimary = Color(0xFF5646C4),
    secondary = Color(0xFFC9C3DC),
    onSecondary = Color(0xFF312E41),
    secondaryContainer = Color(0xFF484459),
    onSecondaryContainer = Color(0xFFE6DFF9),
    tertiary = Color(0xFFFFB59C),
    onTertiary = Color(0xFF5A1B00),
    tertiaryContainer = Color(0xFF7B2F0E),
    onTertiaryContainer = Color(0xFFFFDBCD),
    background = Color(0xFF141318),
    onBackground = Color(0xFFE5E1E9),
    surface = Color(0xFF141318),
    onSurface = Color(0xFFE5E1E9),
    surfaceVariant = Color(0xFF48454F),
    onSurfaceVariant = Color(0xFFC9C4D0),
    surfaceTint = Color(0xFFC8BFFF),
    inverseSurface = Color(0xFFE5E1E9),
    inverseOnSurface = Color(0xFF313036),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),
    outline = Color(0xFF938F99),
    outlineVariant = Color(0xFF48454F),
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFF3A383E),
    surfaceDim = Color(0xFF141318),
    surfaceContainerLowest = Color(0xFF0F0D13),
    surfaceContainerLow = Color(0xFF1C1B20),
    surfaceContainer = Color(0xFF201F25),
    surfaceContainerHigh = Color(0xFF2B292F),
    surfaceContainerHighest = Color(0xFF36343A),
)

internal val MinimalistLight = lightColorScheme(primary = Color(0xFF202124), onPrimary = Color.White, primaryContainer = Color(0xFFE8EAED), onPrimaryContainer = Color(0xFF171717), secondary = Color(0xFF5F6368), background = Color(0xFFF9FAFB), surface = Color(0xFFF9FAFB))
internal val MinimalistDark = darkColorScheme(primary = Color(0xFFE8EAED), onPrimary = Color(0xFF202124), primaryContainer = Color(0xFF3C4043), onPrimaryContainer = Color.White, secondary = Color(0xFFBDC1C6), background = Color(0xFF171717), surface = Color(0xFF171717))
internal val EgirlLight = lightColorScheme(primary = Color(0xFFB0005A), onPrimary = Color.White, primaryContainer = Color(0xFFFFD9EA), onPrimaryContainer = Color(0xFF3B001C), secondary = Color(0xFF6D3C92), tertiary = Color(0xFF5A4FCF), background = Color(0xFFFFF7FB), surface = Color(0xFFFFF7FB))
internal val EgirlDark = darkColorScheme(primary = Color(0xFFFFA9D0), onPrimary = Color(0xFF5B0030), primaryContainer = Color(0xFF840044), onPrimaryContainer = Color(0xFFFFD9EA), secondary = Color(0xFFE5B8FF), tertiary = Color(0xFFC9C2FF), background = Color(0xFF180F19), surface = Color(0xFF180F19))
internal val KawaiiLight = lightColorScheme(primary = Color(0xFF7C5CBE), onPrimary = Color.White, primaryContainer = Color(0xFFEBDDFF), onPrimaryContainer = Color(0xFF2A124F), secondary = Color(0xFF4F8C8D), tertiary = Color(0xFFE8879E), background = Color(0xFFFFFBFF), surface = Color(0xFFFFFBFF))
internal val KawaiiDark = darkColorScheme(primary = Color(0xFFD8BFFF), onPrimary = Color(0xFF422477), primaryContainer = Color(0xFF5C3D94), onPrimaryContainer = Color(0xFFEBDDFF), secondary = Color(0xFFA8DCDD), tertiary = Color(0xFFFFB1C5), background = Color(0xFF151219), surface = Color(0xFF151219))

/** Pure-black surfaces for OLED panels; accents stay as they are. */
internal fun ColorScheme.amoled(): ColorScheme = copy(
    background = Color.Black,
    surface = Color.Black,
    surfaceDim = Color.Black,
    surfaceBright = Color(0xFF1E1D22),
    surfaceContainerLowest = Color.Black,
    surfaceContainerLow = Color(0xFF0B0A0D),
    surfaceContainer = Color(0xFF111014),
    surfaceContainerHigh = Color(0xFF19181C),
    surfaceContainerHighest = Color(0xFF212025),
)
