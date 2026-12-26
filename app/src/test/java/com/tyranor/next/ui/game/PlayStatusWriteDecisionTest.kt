package com.tyranor.next.ui.game

import com.tyranor.next.core.auth.BangumiAuthService
import com.tyranor.next.core.auth.BangumiAuthStore
import com.tyranor.next.core.auth.NextMoeAuthError
import com.tyranor.next.core.auth.NextMoeAuthService
import com.tyranor.next.core.auth.NextMoeAuthStore
import com.tyranor.next.core.auth.VndbAuthStore
import com.tyranor.next.core.engine.EngineType
import com.tyranor.next.core.game.model.ScanGame
import com.tyranor.next.core.settings.AppSettingsStore
import com.tyranor.next.core.status.BangumiCollectTypes
import com.tyranor.next.core.status.NextMoeWorkStates
import com.tyranor.next.core.status.PlayStatusError
import com.tyranor.next.core.status.PlayStatusException
import com.tyranor.next.core.status.PlayStatusService
import com.tyranor.next.core.status.VndbLabels
import com.tyranor.next.testing.AuthAndCoverTestStubsRule
import com.tyranor.next.testing.InMemoryPreferencesContext
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

/**
 * 游玩状态写后 UI 决策回归：
 * 1. 同账号刷新令牌仅递增 credentialEpoch，不改变 sessionEpoch —— Bangumi / Hikarinagi 写入成功后
 *    仍应应用乐观结果并关闭选择弹窗；
 * 2. Hikarinagi 写入期间若发生后台刷新（可能伴随中间回读返回旧状态），写后应额外触发确认回读；
 * 3. 若发生显式重登、登出或换绑（sessionEpoch / boundId 变化），写入结果不得污染新状态。
 */
class PlayStatusWriteDecisionTest {

    @get:Rule
    val stubsRule = AuthAndCoverTestStubsRule(installInMemoryCipher = true)

    private lateinit var context: InMemoryPreferencesContext

    private val baseGame = ScanGame(
        title = "Demo",
        uri = "content://games/demo",
        engine = EngineType.KIRIKIRI,
        launchTarget = "/games/demo",
        bangumiId = "4154",
        hikarinagiId = "hkn-1",
    )

    @Before
    fun setUp() {
        context = InMemoryPreferencesContext()
    }

    @Test
    fun bangumiSameSessionRefreshKeepsSessionEpochAndAppliesWriteResult() {
        assertTrue(BangumiAuthStore.saveTokens(context, "bgm_a1", "bgm_r1", 100L))
        val (refreshToken, startCredEpoch) = BangumiAuthStore.readRefreshSnapshot(context)
        val startSessionEpoch = BangumiAuthStore.sessionEpoch.value

        // 模拟写入在途期间 Bangumi 同账号刷新令牌：credentialEpoch 递增，sessionEpoch 保持不变
        assertTrue(
            BangumiAuthStore.saveTokensIfMatching(
                context,
                startCredEpoch,
                refreshToken,
                "bgm_a2",
                "bgm_r2",
                999_999L,
            ),
        )
        assertTrue(BangumiAuthStore.credentialEpoch.value > startCredEpoch)
        assertEquals(startSessionEpoch, BangumiAuthStore.sessionEpoch.value)

        val decision = evaluatePlayStatusWriteDecision(
            source = AppSettingsStore.COVER_SOURCE_BANGUMI,
            targetUri = baseGame.uri,
            boundId = "4154",
            sourceSessionEpoch = startSessionEpoch,
            sourceCredentialEpoch = startCredEpoch,
            latestGame = baseGame,
        )
        assertTrue(decision.applyOptimisticResult)

        // 若期间完成了显式重新登录或登出（sessionEpoch 变更），必须拒绝提交旧写入结果
        BangumiAuthStore.clear(context)
        assertTrue(BangumiAuthStore.sessionEpoch.value > startSessionEpoch)
        val superseded = evaluatePlayStatusWriteDecision(
            source = AppSettingsStore.COVER_SOURCE_BANGUMI,
            targetUri = baseGame.uri,
            boundId = "4154",
            sourceSessionEpoch = startSessionEpoch,
            sourceCredentialEpoch = startCredEpoch,
            latestGame = baseGame,
        )
        assertFalse(superseded.applyOptimisticResult)
    }

    @Test
    fun bangumiSameSessionTokenRotationRequestsConfirmationReread() {
        // Bangumi 读回接入后与 Hikarinagi/NextMoe 同构：写入在途期间发生同账号令牌刷新
        // （credentialEpoch 递增、sessionEpoch 不变）→ 提交乐观结果并追加一次写后确认回读，
        // 覆盖在途旧读；换号/解绑则既不提交也不触发回读
        assertTrue(BangumiAuthStore.saveTokens(context, "bgm_a1", "bgm_r1", 100L))
        val (refreshToken, startCredEpoch) = BangumiAuthStore.readRefreshSnapshot(context)
        val startSessionEpoch = BangumiAuthStore.sessionEpoch.value
        assertTrue(
            BangumiAuthStore.saveTokensIfMatching(
                context,
                startCredEpoch,
                refreshToken,
                "bgm_a2",
                "bgm_r2",
                999_999L,
            ),
        )
        val decision = evaluatePlayStatusWriteDecision(
            source = AppSettingsStore.COVER_SOURCE_BANGUMI,
            targetUri = baseGame.uri,
            boundId = "4154",
            sourceSessionEpoch = startSessionEpoch,
            sourceCredentialEpoch = startCredEpoch,
            latestGame = baseGame,
        )
        assertTrue(decision.applyOptimisticResult)
        assertTrue(decision.triggerBangumiReread)

        val unboundDecision = evaluatePlayStatusWriteDecision(
            source = AppSettingsStore.COVER_SOURCE_BANGUMI,
            targetUri = baseGame.uri,
            boundId = "4154",
            sourceSessionEpoch = startSessionEpoch,
            sourceCredentialEpoch = startCredEpoch,
            latestGame = baseGame.copy(bangumiId = null),
        )
        assertFalse(unboundDecision.applyOptimisticResult)
        assertFalse(unboundDecision.triggerBangumiReread)
    }

    @Test
    fun writeNextMoeStatusRejectsSupersededSessionEpochBeforeHttpAndMidRefresh() {
        assertTrue(NextMoeAuthStore.saveTokens(context, "nm_a1", "nm_r1", 3600L))
        val nmEpoch = NextMoeAuthStore.sessionEpoch.value
        assertTrue(NextMoeAuthStore.saveTokens(context, "nm_a2", "nm_r2", 3600L))
        val preHttpEx = assertThrows(PlayStatusException::class.java) {
            PlayStatusService.writeNextMoeStatus(
                context,
                "207379",
                NextMoeWorkStates.DOING,
                expectedSessionEpoch = nmEpoch,
            )
        }
        assertEquals(PlayStatusError.AUTH_SESSION_CHANGED, preHttpEx.error)

        assertTrue(NextMoeAuthStore.saveTokens(context, "nm_old_a", "nm_old_r", 1L))
        val startEpoch = NextMoeAuthStore.sessionEpoch.value
        NextMoeAuthService.testClientId = "nm_cid"
        NextMoeAuthService.testRefreshHttpRoundTrip = { _, _ ->
            NextMoeAuthStore.saveTokens(context, "nm_new_a", "nm_new_r", 3600L)
            200 to """{"access_token":"stale_refreshed","refresh_token":"stale_r2","expires_in":900}"""
        }
        val midRefreshEx = assertThrows(PlayStatusException::class.java) {
            PlayStatusService.writeNextMoeStatus(
                context,
                "207379",
                NextMoeWorkStates.DONE,
                preservedCompletion = "main",
                expectedSessionEpoch = startEpoch,
            )
        }
        assertEquals(PlayStatusError.AUTH_SESSION_CHANGED, midRefreshEx.error)
    }

    @Test
    fun finishNextMoeStatusReadGuardsErrorClearsByAccessToken() {
        assertTrue(NextMoeAuthStore.saveTokens(context, "nm_tok_new", "nm_ref_new", System.currentTimeMillis() + 3_600_000L))
        NextMoeAuthStore.markNeedsReauth(context, NextMoeAuthError.EXPIRED.name)
        NextMoeAuthStore.markPermissionDenied(context, NextMoeAuthError.PERMISSION.name)

        val okJson = JSONObject().put("state", NextMoeWorkStates.DOING).put("completion", "one_route")
        PlayStatusService.finishNextMoeStatusRead(context, "nm_tok_old", okJson)
        assertTrue(NextMoeAuthStore.getStatus(context).needsReauth)
        assertTrue(NextMoeAuthStore.getStatus(context).permissionDenied)

        PlayStatusService.finishNextMoeStatusRead(context, "nm_tok_old", null)
        assertTrue(NextMoeAuthStore.getStatus(context).needsReauth)
        assertTrue(NextMoeAuthStore.getStatus(context).permissionDenied)

        val notFound = PlayStatusService.finishNextMoeStatusRead(context, "nm_tok_new", null)
        assertFalse(notFound.exists)
        assertFalse(NextMoeAuthStore.getStatus(context).needsReauth)
        assertFalse(NextMoeAuthStore.getStatus(context).permissionDenied)

        NextMoeAuthStore.markNeedsReauth(context, NextMoeAuthError.EXPIRED.name)
        NextMoeAuthStore.markPermissionDenied(context, NextMoeAuthError.PERMISSION.name)
        val loaded = PlayStatusService.finishNextMoeStatusRead(context, "nm_tok_new", okJson)
        assertTrue(loaded.exists)
        assertEquals(NextMoeWorkStates.DOING, loaded.state)
        assertEquals("one_route", loaded.completion)
        assertFalse(NextMoeAuthStore.getStatus(context).needsReauth)
        assertFalse(NextMoeAuthStore.getStatus(context).permissionDenied)
    }

    @Test
    fun reconcilePlayStatusSubDialogSourcesDropsStalePickAndBindSourcesAfterRotation() {
        val boundGame = baseGame.copy(bangumiId = "4154", vndbId = null)
        assertEquals(
            AppSettingsStore.COVER_SOURCE_BANGUMI to AppSettingsStore.COVER_SOURCE_VNDB,
            reconcilePlayStatusSubDialogSources(
                boundGame,
                pickSource = AppSettingsStore.COVER_SOURCE_BANGUMI,
                bindSource = AppSettingsStore.COVER_SOURCE_VNDB,
            ),
        )
        // 异步解绑落库并旋转后，bangumiId 已清空 -> 状态选择子窗必须自动关闭
        // 异步绑定落库并旋转后，vndbId 已存在 -> 搜索绑定子窗必须自动关闭
        val afterMutation = baseGame.copy(bangumiId = null, vndbId = "v562")
        assertEquals(
            null to null,
            reconcilePlayStatusSubDialogSources(
                afterMutation,
                pickSource = AppSettingsStore.COVER_SOURCE_BANGUMI,
                bindSource = AppSettingsStore.COVER_SOURCE_VNDB,
            ),
        )
    }
}
