package eu.kanade.presentation.theme

import android.content.Context
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import com.materialkolor.DynamicMaterialExpressiveTheme
import eu.kanade.domain.ui.model.AccentPalette
import eu.kanade.domain.ui.model.AppTheme
import eu.kanade.domain.ui.model.ThemeMode
import eu.kanade.presentation.theme.colorscheme.BaseColorScheme
import eu.kanade.presentation.theme.colorscheme.CatppuccinColorScheme
import eu.kanade.presentation.theme.colorscheme.GreenAppleColorScheme
import eu.kanade.presentation.theme.colorscheme.LavenderColorScheme
import eu.kanade.presentation.theme.colorscheme.LiquidGlassColorScheme
import eu.kanade.presentation.theme.colorscheme.MidnightDuskColorScheme
import eu.kanade.presentation.theme.colorscheme.MonetColorScheme
import eu.kanade.presentation.theme.colorscheme.MonochromeColorScheme
import eu.kanade.presentation.theme.colorscheme.NordColorScheme
import eu.kanade.presentation.theme.colorscheme.StrawberryColorScheme
import eu.kanade.presentation.theme.colorscheme.TachiyomiColorScheme
import eu.kanade.presentation.theme.colorscheme.TakoColorScheme
import eu.kanade.presentation.theme.colorscheme.TealTurqoiseColorScheme
import eu.kanade.presentation.theme.colorscheme.TidalWaveColorScheme
import eu.kanade.presentation.theme.colorscheme.TokyoNightColorScheme
import eu.kanade.presentation.theme.colorscheme.YinYangColorScheme
import eu.kanade.presentation.theme.colorscheme.YotsubaColorScheme
import mihon.app.di.appGraph
import reikai.presentation.theme.ProvideGlassColors

@Composable
fun TachiyomiTheme(
    appTheme: AppTheme? = null,
    amoled: Boolean? = null,
    content: @Composable () -> Unit,
) {
    val context = LocalContext.current
    val uiPreferences = remember { context.appGraph.uiPreferences }
    val themeMode = uiPreferences.themeMode.get()
    val resolvedDarkMode = when (themeMode) {
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
    }
    BaseTachiyomiTheme(
        appTheme = appTheme ?: uiPreferences.appTheme.get(),
        isAmoled = amoled ?: uiPreferences.themeDarkAmoled.get(),
        isDarkOverride = resolvedDarkMode,
        accentPalette = uiPreferences.accentPalette.get(),
        content = content,
    )
}

// RK --> cover-based theming: when a seed color is given, build a dynamic scheme from it,
// otherwise fall back to the normal app theme.
@Composable
fun TachiyomiTheme(
    seedColor: Color?,
    amoled: Boolean? = null,
    typography: Typography = MaterialTheme.typography,
    content: @Composable () -> Unit,
) {
    if (seedColor == null) {
        TachiyomiTheme(appTheme = null, amoled = amoled, content = content)
    } else {
        val context = LocalContext.current
        val uiPreferences = remember { context.appGraph.uiPreferences }
        DynamicMaterialExpressiveTheme(
            seedColor = seedColor,
            isAmoled = amoled ?: uiPreferences.themeDarkAmoled.get(),
            style = uiPreferences.themeCoverBasedStyle.get(),
            typography = typography,
            animate = true,
            content = content,
        )
    }
}
// RK <--

@Composable
fun TachiyomiPreviewTheme(
    appTheme: AppTheme = AppTheme.DEFAULT,
    isAmoled: Boolean = false,
    content: @Composable () -> Unit,
) = BaseTachiyomiTheme(appTheme, isAmoled, content = content)

@Composable
private fun BaseTachiyomiTheme(
    appTheme: AppTheme,
    isAmoled: Boolean,
    isDarkOverride: Boolean? = null,
    accentPalette: AccentPalette = AccentPalette.ELECTRIC_PURPLE_CYAN,
    content: @Composable () -> Unit,
) {
    val context = LocalContext.current
    val isDark = isDarkOverride ?: isSystemInDarkTheme()
    MaterialExpressiveTheme(
        colorScheme = remember(appTheme, isDark, isAmoled, accentPalette) {
            getThemeColorScheme(
                context = context,
                appTheme = appTheme,
                isDark = isDark,
                isAmoled = isAmoled,
                accentPalette = accentPalette,
            )
        },
        content = { ProvideGlassColors(content = content) },
    )
}

private fun getThemeColorScheme(
    context: Context,
    appTheme: AppTheme,
    isDark: Boolean,
    isAmoled: Boolean,
    accentPalette: AccentPalette,
): ColorScheme {
    val colorScheme = if (appTheme == AppTheme.MONET ||
        (appTheme == AppTheme.LIQUID_GLASS && accentPalette == AccentPalette.DYNAMIC_MATERIAL_YOU)
    ) {
        MonetColorScheme(context)
    } else {
        colorSchemes.getOrDefault(appTheme, TachiyomiColorScheme)
    }
    val base = colorScheme.getColorScheme(
        isDark = isDark,
        isAmoled = isAmoled,
        overrideDarkSurfaceContainers = appTheme != AppTheme.MONET,
    )
    if (appTheme != AppTheme.LIQUID_GLASS) return base
    return when (accentPalette) {
        AccentPalette.ELECTRIC_PURPLE_CYAN -> base.copy(
            primary = Color(0xFFA855F7),
            onPrimary = Color.White,
            primaryContainer = if (isDark) Color(0xFF2D1847) else Color(0xFFE9D5FF),
            onPrimaryContainer = if (isDark) Color(0xFFE9D5FF) else Color(0xFF2E1065),
            secondary = if (isDark) Color(0xFF00D4FF) else Color(0xFF0284C7),
            onSecondary = if (isDark) Color(0xFF001F29) else Color.White,
        )
        AccentPalette.CRIMSON_RED -> base.copy(
            primary = Color(0xFFDC2626),
            onPrimary = Color.White,
            primaryContainer = if (isDark) Color(0xFF4C1018) else Color(0xFFFEE2E2),
            onPrimaryContainer = if (isDark) Color(0xFFFFD6DC) else Color(0xFF7F1D1D),
            secondary = if (isDark) Color(0xFFFB7185) else Color(0xFFBE123C),
            onSecondary = Color.White,
        )
        AccentPalette.DYNAMIC_MATERIAL_YOU -> base
    }
}

private val colorSchemes: Map<AppTheme, BaseColorScheme> = mapOf(
    AppTheme.DEFAULT to TachiyomiColorScheme,
    AppTheme.CATPPUCCIN to CatppuccinColorScheme,
    AppTheme.TOKYONIGHT to TokyoNightColorScheme,
    AppTheme.GREEN_APPLE to GreenAppleColorScheme,
    AppTheme.LAVENDER to LavenderColorScheme,
    AppTheme.MIDNIGHT_DUSK to MidnightDuskColorScheme,
    AppTheme.MONOCHROME to MonochromeColorScheme,
    AppTheme.NORD to NordColorScheme,
    AppTheme.STRAWBERRY_DAIQUIRI to StrawberryColorScheme,
    AppTheme.TAKO to TakoColorScheme,
    AppTheme.TEALTURQUOISE to TealTurqoiseColorScheme,
    AppTheme.TIDAL_WAVE to TidalWaveColorScheme,
    AppTheme.YINYANG to YinYangColorScheme,
    AppTheme.YOTSUBA to YotsubaColorScheme,
    AppTheme.LIQUID_GLASS to LiquidGlassColorScheme,
)
