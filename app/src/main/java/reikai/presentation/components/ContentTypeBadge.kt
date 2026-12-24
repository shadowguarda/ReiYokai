package reikai.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import reikai.domain.library.ContentType
import reikai.domain.library.labelRes
import tachiyomi.presentation.core.i18n.stringResource

/**
 * Says which content type a row belongs to, beside its name. Drawn only where the list holds both
 * types interleaved, since nothing else on the row can say. Manga and novels use distinct glass tints.
 */
@Composable
fun ContentTypeBadge(
    contentType: ContentType,
    modifier: Modifier = Modifier,
) {
    if (contentType == ContentType.ALL) return
    val accent = when (contentType) {
        ContentType.MANGA -> Color(0xFFB56BFF)
        ContentType.NOVELS -> Color(0xFF42D9F5)
        ContentType.ALL -> return
    }
    TypeBadge(stringResource(contentType.labelRes), modifier, accent)
}

/** The badge's frosted pill around any label, for a row that names more than its content type. */
@Composable
fun TypeBadge(
    text: String,
    modifier: Modifier = Modifier,
    accent: Color = MaterialTheme.colorScheme.primary,
) {
    val shape = RoundedCornerShape(50)
    Text(
        text = text,
        modifier = modifier
            .clip(shape)
            .background(accent.copy(alpha = 0.16f))
            .border(1.dp, accent.copy(alpha = 0.32f), shape)
            .padding(horizontal = 7.dp, vertical = 3.dp),
        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, lineHeight = 12.sp),
        color = accent,
    )
}
