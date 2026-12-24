package reikai.presentation.glass

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance

/**
 * Semantic tokens shared by all ReiYokai glass surfaces.
 *
 * Values are selected from the active Material color scheme so the same components
 * remain legible in AMOLED and light themes. Keep UI components dependent on these
 * tokens rather than defining their own surface/text colours.
 */
data class GlassPalette(
    val surface: Color,
    val surfaceElevated: Color,
    val border: Color,
    val borderHighlight: Color,
    val divider: Color,
    val content: Color,
    val contentSecondary: Color,
    val sheen: Color,
    val shadow: Color,
    val isDark: Boolean,
)

@Composable
@ReadOnlyComposable
fun glassPalette(): GlassPalette {
    val scheme = MaterialTheme.colorScheme
    val dark = scheme.surface.luminance() < 0.5f
    return if (dark) {
        GlassPalette(
            surface = Color(0xFF101014).copy(alpha = 0.82f),
            surfaceElevated = Color(0xFF19191F).copy(alpha = 0.91f),
            border = Color.White.copy(alpha = 0.105f),
            borderHighlight = Color.White.copy(alpha = 0.24f),
            divider = Color.White.copy(alpha = 0.075f),
            content = Color(0xFFF7F7FA),
            contentSecondary = Color(0xFFB7B7C2),
            sheen = Color.White.copy(alpha = 0.075f),
            shadow = Color.Black.copy(alpha = 0.42f),
            isDark = true,
        )
    } else {
        GlassPalette(
            surface = Color(0xFFFDFDFF).copy(alpha = 0.88f),
            surfaceElevated = Color.White.copy(alpha = 0.96f),
            border = Color(0xFF343440).copy(alpha = 0.105f),
            borderHighlight = Color.White.copy(alpha = 0.96f),
            divider = Color(0xFF343440).copy(alpha = 0.075f),
            content = Color(0xFF111114),
            contentSecondary = Color(0xFF5E5E69),
            sheen = Color.White.copy(alpha = 0.78f),
            shadow = Color(0xFF252535).copy(alpha = 0.12f),
            isDark = false,
        )
    }
}
