package reikai.presentation.theme

import android.os.Build
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Cached AMOLED Liquid Glass design tokens & lightweight modifiers tuned for mid-range devices.
 *
 * Avoids per-frame full-screen blur passes inside scrolling lists; favors translucent alpha layers,
 * cached gradient brushes, hairline borders, and spring-damper animation specs.
 */
object AmoledGlassTokens {
    val Background = Color(0xFF000000)
    val Obsidian = Color(0xFF050508)
    val GlassFillLow = Color(0x0FFFFFFF)      // 6% white
    val GlassFillMid = Color(0x14FFFFFF)      // 8% white
    val GlassFillHigh = Color(0x1AFFFFFF)     // 10% white
    val GlassBorderSubtle = Color(0x1FFFFFFF) // 12% white
    val GlassBorderStrong = Color(0x2EFFFFFF) // 18% white
    val AccentPurple = Color(0xFF9D4EDD)
    val AccentPurpleBright = Color(0xFFA855F7)
    val AccentBlue = Color(0xFF00D4FF)
    val AccentBlueDeep = Color(0xFF3B82F6)
    val TextPrimary = Color(0xFFF5F5FA)
    val TextSecondary = Color(0xFFA1A1B5)

    val CardShape: Shape = RoundedCornerShape(24.dp)
    val NavBarShape: Shape = RoundedCornerShape(28.dp)

    val SubtleSheen: Brush = Brush.verticalGradient(
        colors = listOf(Color(0x1AFFFFFF), Color(0x0AFFFFFF)),
    )
    val BorderBrush: Brush = Brush.linearGradient(
        colors = listOf(GlassBorderStrong, GlassBorderSubtle),
    )
    val AccentBrush: Brush = Brush.linearGradient(
        colors = listOf(AccentPurple, AccentBlue),
    )

    val SpringBouncy = spring<Float>(
        dampingRatio = Spring.DampingRatioMediumBouncy,
        stiffness = Spring.StiffnessMedium,
    )
    val SpringSnappy = spring<Float>(
        dampingRatio = 0.82f,
        stiffness = Spring.StiffnessMediumLow,
    )
}

@Immutable
data class GlassCardStyle(
    val shape: Shape = AmoledGlassTokens.CardShape,
    val borderWidth: Dp = 1.dp,
    val borderStroke: BorderStroke = BorderStroke(1.dp, AmoledGlassTokens.BorderBrush),
)

/**
 * Lightweight translucent frosted-glass surface backed by cached brushes and a crisp hairline rim.
 */
fun Modifier.amoledGlassSurface(
    shape: Shape = AmoledGlassTokens.CardShape,
    useStrongBorder: Boolean = false,
): Modifier = this
    .clip(shape)
    .background(AmoledGlassTokens.SubtleSheen)
    .border(
        width = 1.dp,
        color = if (useStrongBorder) AmoledGlassTokens.GlassBorderStrong else AmoledGlassTokens.GlassBorderSubtle,
        shape = shape,
    )

/** Gates optional RenderEffect blur strictly to API 31+ hardware-accelerated anchored chrome. */
fun supportsNativeBlur(): Boolean = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S
