package com.julesmeister.orbitandchill.data.turso

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.julesmeister.orbitandchill.data.RegionPricing
import com.julesmeister.orbitandchill.util.UserPreferences

class AppConfigRepositoryTurso {
    private val tursoClient = TursoHttpClient()
    private val gson = Gson()

    private val regionPricingType = object : TypeToken<List<RegionPricing>>() {}.type
    private var tableChecked = false

    private suspend fun ensureTable() {
        if (!tableChecked) {
            val sql = """
                CREATE TABLE IF NOT EXISTS app_config (
                    key TEXT PRIMARY KEY,
                    value TEXT NOT NULL,
                    updated_at TEXT DEFAULT CURRENT_TIMESTAMP
                )
            """.trimIndent()
            try {
                tursoClient.executeQuery(sql)
                tableChecked = true
            } catch (_: Exception) {
            }
        }
    }

    suspend fun getConfig(key: String): String? {
        ensureTable()
        val sql = "SELECT value FROM app_config WHERE key = ?"
        val response = tursoClient.executeQuery(sql, listOf(key))
        return response.results.firstOrNull()?.let { result ->
            if (result.type == "ok") {
                result.response?.result?.rows?.firstOrNull()?.firstOrNull()?.value
            } else null
        }
    }

    suspend fun setConfig(key: String, value: String) {
        ensureTable()
        val sql = """
            INSERT INTO app_config (key, value, updated_at)
            VALUES (?, ?, CURRENT_TIMESTAMP)
            ON CONFLICT(key) DO UPDATE SET value = excluded.value, updated_at = CURRENT_TIMESTAMP
        """.trimIndent()
        tursoClient.executeQuery(sql, listOf(key, value))
    }

    suspend fun deleteConfig(key: String) {
        ensureTable()
        val sql = "DELETE FROM app_config WHERE key = ?"
        tursoClient.executeQuery(sql, listOf(key))
    }

    suspend fun getAllConfigs(): Map<String, String> {
        ensureTable()
        val sql = "SELECT key, value FROM app_config"
        val response = tursoClient.executeQuery(sql)
        val configs = mutableMapOf<String, String>()
        response.results.firstOrNull()?.let { result ->
            if (result.type == "ok") {
                result.response?.result?.let { qr ->
                    qr.rows.forEach { row ->
                        val key = row.getOrNull(0)?.value
                        val value = row.getOrNull(1)?.value
                        if (key != null && value != null) configs[key] = value
                    }
                }
            }
        }
        return configs
    }

    suspend fun getBoolean(key: String, default: Boolean = false): Boolean {
        return getConfig(key)?.toBoolean() ?: default
    }

    suspend fun setBoolean(key: String, value: Boolean) {
        setConfig(key, value.toString())
    }

    suspend fun getInt(key: String, default: Int = 0): Int {
        return getConfig(key)?.toIntOrNull() ?: default
    }

    suspend fun setInt(key: String, value: Int) {
        setConfig(key, value.toString())
    }

    suspend fun getRegionPricingList(): List<RegionPricing> {
        val json = getConfig("pricing_json") ?: return defaultRegionPricing()
        return try {
            gson.fromJson(json, regionPricingType)
        } catch (_: Exception) {
            defaultRegionPricing()
        }
    }

    suspend fun setRegionPricingList(pricing: List<RegionPricing>) {
        setConfig("pricing_json", gson.toJson(pricing))
    }

    suspend fun syncAllToPreferences(context: Context) {
        val configs = getAllConfigs()
        configs.forEach { (key, value) ->
            when (key) {
                "pricing_json" -> try {
                    val pricing = gson.fromJson<List<RegionPricing>>(value, regionPricingType)
                    UserPreferences.setRegionPricingList(context, pricing)
                } catch (_: Exception) {}
                "hide_ads" -> UserPreferences.setHideAds(context, value.toBoolean())
                "hide_export_pdf" -> UserPreferences.setHideExportPdf(context, value.toBoolean())
                "hide_export_career_pdf" -> UserPreferences.setHideExportCareerPdf(context, value.toBoolean())
                "hide_export_career_image" -> UserPreferences.setHideExportCareerImage(context, value.toBoolean())
                "copy_enabled" -> UserPreferences.setCopyEnabled(context, value.toBoolean())
                "ad_banner_enabled" -> UserPreferences.setAdBannerEnabled(context, value.toBoolean())
                "ad_interstitial_enabled" -> UserPreferences.setAdInterstitialEnabled(context, value.toBoolean())
                "ad_reward_enabled" -> UserPreferences.setAdRewardEnabled(context, value.toBoolean())
                "ad_test_mode" -> UserPreferences.setAdTestMode(context, value.toBoolean())
            }
        }
    }

    private fun defaultRegionPricing() = listOf(
        RegionPricing(
            regionName = "Global Default",
            basePrice = 100,
            additionalPrice = 50,
            currency = "PHP",
            isDefault = true
        )
    )
}
