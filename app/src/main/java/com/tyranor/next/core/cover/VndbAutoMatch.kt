package com.tyranor.next.core.cover

import android.content.Context
import android.util.Log
import com.tyranor.next.core.game.model.ScanGame
import com.tyranor.next.core.settings.AppSettingsStore
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import kotlin.coroutines.coroutineContext

/**
 * 新增条目时自动从 vndb.org 补全信息（VNDB ID、标题、封面）。
 *
 * 只处理尚未绑定 VNDB 的条目；仅在标题严格一致（见 [LocalizedTitleResolver.match]）时绑定，
 * 不会因为搜索排名第一就误绑。已有封面的条目保留原封面，只补 ID 与标题。
 * 不依赖 VNDB 来源是否在封面刮削设置中启用，也不需要 VNDB 令牌（公开只读接口）。
 */
internal object VndbAutoMatch {
    private const val TAG = "VndbAutoMatch"
    private const val SEARCH_LIMIT = 5

    suspend fun matchGames(context: Context, games: List<ScanGame>) {
        val appContext = context.applicationContext
        for (game in games) {
            coroutineContext.ensureActive()
            if (!game.vndbId.isNullOrBlank() || game.title.isBlank()) continue
            withContext(Dispatchers.IO) { matchOne(appContext, game) }
        }
    }

    private fun matchOne(context: Context, game: ScanGame): Boolean = try {
        val hits = CoverScraperService.searchCandidatesForBinding(
            context,
            AppSettingsStore.COVER_SOURCE_VNDB,
            game.title,
            SEARCH_LIMIT,
        )
        val match = LocalizedTitleResolver.match(game, hits)
        if (match == null) {
            false
        } else {
            CoverScraperService.bindCoverCandidate(
                context,
                game,
                match,
                replaceCover = game.coverUri.isNullOrBlank(),
            ) != null
        }
    } catch (cancelled: CancellationException) {
        throw cancelled
    } catch (failure: Exception) {
        // 网络或存储失败只影响这一条，不中断其余新增条目；不记录标题等用户内容。
        Log.w(TAG, "vndb auto match failed", failure)
        false
    }
}
