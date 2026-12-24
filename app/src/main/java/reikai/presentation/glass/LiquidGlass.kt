package reikai.presentation.glass

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

/**
 * Lightweight optical-glass fallback.
 *
 * This deliberately does not pretend to be a backdrop blur: Compose's ordinary
 * draw modifier cannot sample sibling content behind a composable. It provides
 * layered tint, a directional specular wash and a dual rim without allocating
 * per-frame bitmaps or forcing expensive RenderEffect passes on low-memory devices.
 */
@Composable
fun Modifier.liquidGlass(shape: Shape, fill: Color? = null): Modifier {
    val palette = glassPalette()
    return this
        .clip(shape)
        .background(fill ?: palette.surface)
        .background(
            Brush.linearGradient(
                colors = listOf(
                    palette.sheen,
                    palette.sheen.copy(alpha = palette.sheen.alpha * 0.24f),
                    Color.Transparent,
                    palette.shadow.copy(alpha = palette.shadow.alpha * 0.12f),
                ),
            ),
        )
        // Outer low-contrast rim.
        .border(
            width = 1.dp,
            color = palette.border,
            shape = shape,
        )
        // Inner top-left specular edge. A second inset rim creates optical depth.
        .border(
            width = 0.55.dp,
            brush = Brush.linearGradient(
                colors = listOf(
                    palette.borderHighlight,
                    palette.border.copy(alpha = palette.border.alpha * 0.68f),
                    Color.Transparent,
                ),
            ),
            shape = shape,
        )
}
