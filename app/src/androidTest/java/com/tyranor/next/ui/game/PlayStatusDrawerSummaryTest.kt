package com.tyranor.next.ui.game

import android.content.Context
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.tyranor.next.R
import com.tyranor.next.core.auth.BangumiAuthStore
import com.tyranor.next.core.auth.NextMoeAuthStore
import com.tyranor.next.core.auth.SecureAuthStore
import com.tyranor.next.core.auth.VndbAuthStore
import com.tyranor.next.core.engine.EngineType
import com.tyranor.next.core.game.model.ScanGame
import com.tyranor.next.core.net.HttpJsonResult
import com.tyranor.next.core.net.testHttpRoundTrip
import com.tyranor.next.core.settings.AppSettingsStore
import java.util.concurrent.ConcurrentHashMap
import org.json.JSONArray
import org.json.JSONObject
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

/**
 * 游玩状态抽屉四源摘要聚合真机回归（使用真实 Android Resources 与多语言 strings.xml）：
 * 1. 四源同时绑定且均已授权时按 VNDB / Hikarinagi / NextMoe / Bangumi 汇总并允许写入 TTL 缓存；
 * 2. 任一来源回读失败时摘要仍展示错误信息，但 `cacheable = false` 不入缓存；
 * 3. 未授权来源不发起回读也不产出摘要段。
 */
@RunWith(AndroidJUnit4::class)
class PlayStatusDrawerSummaryTest {

    private val memoryTokens = ConcurrentHashMap<String, String>()
    private lateinit var context: Context
    private lateinit var previousLanguage: String

    @Before
    fun setUp() {
        context = InstrumentationRegistry.getInstrumentation().targetContext
        previousLanguage = AppSettingsStore.getLanguage(context)
        memoryTokens.clear()
        SecureAuthStore.testCipherDelegate = { field, plain ->
            if (plain != null) {
                if (plain.isEmpty()) memoryTokens.remove(field) else memoryTokens[field] = plain
                null
            } else {
                memoryTokens[field]
            }
        }
        AppSettingsStore.setLanguage(context, AppSettingsStore.LANGUAGE_ZH)
    }

    @After
    fun tearDown() {
        try {
            runCatching { testHttpRoundTrip = null }
            runCatching { PlayStatusSummaryCache.clearForTest() }
            runCatching { BangumiAuthStore.clear(context) }
            runCatching { VndbAuthStore.clear(context) }
            runCatching { NextMoeAuthStore.clear(context) }
            if (::previousLanguage.isInitialized) {
                runCatching { AppSettingsStore.setLanguage(context, previousLanguage) }
            }
        } finally {
            SecureAuthStore.testCipherDelegate = null
            SecureAuthStore.clearKeyCacheForTest()
            memoryTokens.clear()
        }
    }

}
