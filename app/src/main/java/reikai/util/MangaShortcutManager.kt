package reikai.util

import android.content.Context
import android.content.Intent
import android.content.pm.ShortcutInfo
import android.content.pm.ShortcutManager
import android.graphics.Bitmap
import android.graphics.drawable.Icon
import android.os.Build
import coil3.imageLoader
import coil3.request.ImageRequest
import coil3.request.allowHardware
import coil3.toBitmap
import eu.kanade.tachiyomi.R
import eu.kanade.tachiyomi.ui.reader.ReaderActivity
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import logcat.LogPriority
import mihon.app.di.appGraph
import tachiyomi.core.common.i18n.stringResource
import tachiyomi.core.common.util.system.logcat
import tachiyomi.i18n.MR
import kotlin.math.min

/**
 * Publishes dynamic homescreen shortcuts for recently read manga so users can jump straight back
 * to their last-read chapter from the launcher (ported from Yōkai's MangaShortcutManager).
 */
object MangaShortcutManager {

    private const val MAX_SHORTCUTS_FALLBACK = 4

    suspend fun updateShortcuts(context: Context) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.N_MR1) return

        val appContext = context.applicationContext
        withContext(Dispatchers.IO) {
            try {
                val shortcutManager = appContext.getSystemService(ShortcutManager::class.java) ?: return@withContext
                val maxCount = shortcutManager.maxShortcutCountPerActivity.coerceAtMost(MAX_SHORTCUTS_FALLBACK)
                if (maxCount <= 0) return@withContext

                val recentHistory = appContext.appGraph.getHistory.subscribe("").first()
                    .distinctBy { it.mangaId }
                    .take(maxCount)

                val shortcuts = recentHistory.map { history ->
                    val label = history.title.takeUnless { it.isBlank() }
                        ?: appContext.stringResource(MR.strings.manga)

                    val bitmap = runCatching {
                        val request = ImageRequest.Builder(appContext)
                            .data(history.coverData)
                            .size(256)
                            .allowHardware(false)
                            .build()
                        appContext.imageLoader.execute(request).image?.toBitmap()
                    }.getOrNull()

                    val icon = if (bitmap != null) {
                        val square = bitmap.toSquare()
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                            Icon.createWithAdaptiveBitmap(square)
                        } else {
                            Icon.createWithBitmap(square)
                        }
                    } else {
                        Icon.createWithResource(appContext, R.drawable.sc_collections_bookmark_48dp)
                    }

                    val intent = ReaderActivity.newIntent(
                        context = appContext,
                        mangaId = history.mangaId,
                        chapterId = history.chapterId,
                    ).apply {
                        action = Intent.ACTION_VIEW
                        addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
                    }

                    ShortcutInfo.Builder(appContext, "manga-${history.mangaId}")
                        .setShortLabel(label.take(25))
                        .setLongLabel(label)
                        .setIcon(icon)
                        .setIntent(intent)
                        .build()
                }

                shortcutManager.dynamicShortcuts = shortcuts
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                logcat(LogPriority.WARN, e) { "Failed to update dynamic shortcuts" }
            }
        }
    }

    private fun Bitmap.toSquare(): Bitmap {
        if (width == height) return this
        val side = min(width, height)
        val xOffset = (width - side) / 2
        // Slightly bias toward the top third where cover subjects usually sit.
        val yOffset = ((height - side) * 0.25f).toInt().coerceIn(0, height - side)
        return Bitmap.createBitmap(this, xOffset, yOffset, side, side)
    }
}
