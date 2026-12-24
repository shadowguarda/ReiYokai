package eu.kanade.presentation.library.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import eu.kanade.presentation.theme.TachiyomiPreviewTheme
import mihon.icons.materialsymbols.MaterialSymbols
import mihon.icons.materialsymbols.rounded.Folder

private val LibraryBadgeShape = RoundedCornerShape(50)

/** Small translucent badge shared by the library's unread, download and source-language indicators. */
@Composable
private fun LibraryGlassBadge(
    text: String? = null,
    icon: ImageVector? = null,
    accent: Color = MaterialTheme.colorScheme.primary,
) {
    val shape = LibraryBadgeShape
    val contentColor = accent
    Row(
        modifier = Modifier
            .clip(shape)
            .background(accent.copy(alpha = 0.18f))
            .border(1.dp, Color.White.copy(alpha = 0.14f), shape)
            .padding(horizontal = 6.dp, vertical = 3.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (icon != null) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = contentColor,
                modifier = Modifier.size(14.dp),
            )
        }
        if (text != null) {
            Text(
                text = text,
                color = contentColor,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                style = MaterialTheme.typography.labelSmall,
            )
        }
    }
}

@Composable
internal fun DownloadsBadge(count: Int) {
    if (count > 0) {
        LibraryGlassBadge(text = "$count", accent = MaterialTheme.colorScheme.tertiary)
    }
}

@Composable
internal fun UnreadBadge(count: Long) {
    if (count > 0) {
        LibraryGlassBadge(text = "$count", accent = MaterialTheme.colorScheme.primary)
    }
}

@Composable
internal fun LanguageBadge(
    isLocal: Boolean,
    sourceLanguage: String,
) {
    if (isLocal) {
        LibraryGlassBadge(icon = MaterialSymbols.Rounded.Folder, accent = MaterialTheme.colorScheme.tertiary)
    } else if (sourceLanguage.isNotEmpty()) {
        LibraryGlassBadge(text = sourceLanguage.uppercase(), accent = MaterialTheme.colorScheme.tertiary)
    }
}

@PreviewLightDark
@Composable
private fun BadgePreview() {
    TachiyomiPreviewTheme {
        Row {
            DownloadsBadge(count = 10)
            UnreadBadge(count = 10)
            LanguageBadge(isLocal = true, sourceLanguage = "EN")
            LanguageBadge(isLocal = false, sourceLanguage = "EN")
        }
    }
}
