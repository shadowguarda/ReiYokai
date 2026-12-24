package eu.kanade.presentation.theme.colorscheme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/**
 * True-AMOLED Liquid Glass color scheme for ReiYokai.
 *
 * Uses `#000000` canvas with translucent white glass surface tokens (`6%-10%` alpha),
 * crisp hairline borders (`12%-18%` alpha), and restrained Purple (`#9D4EDD` / `#A855F7`)
 * + Electric Blue (`#00D4FF` / `#3B82F6`) neon accents.
 */
internal object LiquidGlassColorScheme : BaseColorScheme() {

    override val darkScheme = darkColorScheme(
        primary = Color(0xFFA855F7),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFF2D1847),
        onPrimaryContainer = Color(0xFFE9D5FF),
        secondary = Color(0xFF00D4FF),
        onSecondary = Color(0xFF001F29),
        secondaryContainer = Color(0xFF0B2938),
        onSecondaryContainer = Color(0xFFBAE6FD),
        tertiary = Color(0xFF9D4EDD),
        onTertiary = Color(0xFFFFFFFF),
        tertiaryContainer = Color(0xFF251238),
        onTertiaryContainer = Color(0xFFE9D5FF),
        error = Color(0xFFFF5C77),
        onError = Color(0xFF2B060D),
        errorContainer = Color(0xFF4D1420),
        onErrorContainer = Color(0xFFFFD6DC),
        background = Color(0xFF000000),
        onBackground = Color(0xFFF5F5FA),
        surface = Color(0xFF000000),
        onSurface = Color(0xFFF5F5FA),
        surfaceVariant = Color(0x14FFFFFF), // 8% frosted glass fill
        onSurfaceVariant = Color(0xFFA1A1B5),
        outline = Color(0x2EFFFFFF), // 18% strong hairline border
        outlineVariant = Color(0x1FFFFFFF), // 12% subtle hairline border
        scrim = Color(0xFF000000),
        inverseSurface = Color(0xFFF5F5FA),
        inverseOnSurface = Color(0xFF050508),
        inversePrimary = Color(0xFF7C3AED),
        surfaceContainerLowest = Color(0xFF000000),
        surfaceDim = Color(0xFF000000),
        surfaceContainerLow = Color(0xFF050508),
        surfaceContainer = Color(0xFF0F0F16),
        surfaceContainerHigh = Color(0xFF15151E),
        surfaceContainerHighest = Color(0xFF1C1C28),
        surfaceBright = Color(0xFF1A1A26),
    )

    override val lightScheme = lightColorScheme(
        primary = Color(0xFF7C3AED),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFE9D5FF),
        onPrimaryContainer = Color(0xFF2E1065),
        secondary = Color(0xFF0284C7),
        onSecondary = Color(0xFFFFFFFF),
        secondaryContainer = Color(0xFFE0F2FE),
        onSecondaryContainer = Color(0xFF0C4A6E),
        tertiary = Color(0xFF9D4EDD),
        onTertiary = Color(0xFFFFFFFF),
        tertiaryContainer = Color(0xFFF3E8FF),
        onTertiaryContainer = Color(0xFF3B0764),
        error = Color(0xFFDC2626),
        onError = Color(0xFFFFFFFF),
        errorContainer = Color(0xFFFEE2E2),
        onErrorContainer = Color(0xFF7F1D1D),
        background = Color(0xFFF6F7FB),
        onBackground = Color(0xFF11111A),
        surface = Color(0xFFF6F7FB),
        onSurface = Color(0xFF11111A),
        surfaceVariant = Color(0xFFE6E8F2),
        onSurfaceVariant = Color(0xFF4C4E63),
        outline = Color(0xFF7A7E96),
        outlineVariant = Color(0xFFD4D7E6),
        scrim = Color(0xFF000000),
        inverseSurface = Color(0xFF14141F),
        inverseOnSurface = Color(0xFFF5F5FA),
        inversePrimary = Color(0xFFC084FC),
        surfaceContainerLowest = Color(0xFFFFFFFF),
        surfaceDim = Color(0xFFDCDFE9),
        surfaceContainerLow = Color(0xFFF1F2F8),
        surfaceContainer = Color(0xFFE9EBF4),
        surfaceContainerHigh = Color(0xFFE1E4EF),
        surfaceContainerHighest = Color(0xFFD8DCE9),
        surfaceBright = Color(0xFFFFFFFF),
    )
}
