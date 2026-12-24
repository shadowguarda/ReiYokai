package reikai.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance

/**
 * Theme-derived colors for lightweight glass surfaces.
 *
 * Values are resolved from MaterialTheme so the same component remains legible in
 * Light, standard Dark, and AMOLED Dark themes without local hardcoded colors.
 */
@Immutable
data class GlassColors(
    val surface: Color,
    val elevatedSurface: Color,
    val border: Color,
    val highlight: Color,
    val primaryText: Color,
    val secondaryText: Color,
    val accent: Color,
    val accentSecondary: Color,
)

val LocalGlassColors = staticCompositionLocalOf<GlassColors> {
    error("LocalGlassColors was not provided by TachiyomiTheme")
}

@Composable
fun ProvideGlassColors(content: @Composable () -> Unit) {
    val scheme = MaterialTheme.colorScheme
    val isDark = scheme.background.luminance() < 0.5f
    val colors = GlassColors(
        surface = scheme.surface.copy(alpha = if (isDark) 0.76f else 0.88f),
        elevatedSurface = scheme.surfaceContainerHigh.copy(alpha = if (isDark) 0.84f else 0.94f),
        border = if (isDark) {
            Color.White.copy(alpha = 0.14f)
        } else {
            Color.Black.copy(alpha = 0.09f)
        },
        highlight = if (isDark) {
            Color.White.copy(alpha = 0.10f)
        } else {
            Color.White.copy(alpha = 0.72f)
        },
        primaryText = scheme.onSurface,
        secondaryText = scheme.onSurfaceVariant,
        accent = scheme.primary,
        accentSecondary = scheme.secondary,
    )
    androidx.compose.runtime.CompositionLocalProvider(LocalGlassColors provides colors, content = content)
}
