package reikai.presentation.glass

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp
import dev.chrisbanes.haze.HazeInput
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.glass.GlassStyle
import dev.chrisbanes.haze.glass.hazeGlass

/**
 * A source-backed optical glass surface when [hazeState] is available, with a
 * layered tint/specular fallback otherwise. Haze handles platform capability and
 * renderer fallback; the local rim keeps the app's visual language consistent.
 */
@Composable
fun Modifier.liquidGlass(
    shape: Shape,
    fill: Color? = null,
    hazeState: HazeState? = null,
): Modifier {
    val palette = glassPalette()
    val tint = fill ?: palette.surface
    val glassShape = shape as? RoundedCornerShape ?: RoundedCornerShape(24.dp)

    val material = if (hazeState != null) {
        Modifier.hazeGlass(
            input = HazeInput.Sources(hazeState),
            style = GlassStyle.regular.then {
                tint(tint)
                shape(glassShape)
            },
        )
    } else {
        Modifier.background(tint)
    }

    return this
        .clip(shape)
        .then(material)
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
        .border(width = 1.dp, color = palette.border, shape = shape)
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
