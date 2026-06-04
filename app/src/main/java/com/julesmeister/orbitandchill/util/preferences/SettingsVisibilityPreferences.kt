package com.julesmeister.orbitandchill.util.preferences

import android.content.Context

internal object SettingsVisibilityPreferences {
    private const val KEY_HIDE_EXPORT_PDF = "hide_export_pdf"
    private const val KEY_HIDE_EXPORT_CAREER_PDF = "hide_export_career_pdf"
    private const val KEY_HIDE_EXPORT_CAREER_IMAGE = "hide_export_career_image"
    private const val KEY_HIDE_ADS = "hide_ads"
    private const val KEY_NOTIFICATIONS_ENABLED = "notifications_enabled"
    private const val KEY_IS_ADMIN = "is_admin"
    private const val KEY_COPY_ENABLED = "copy_enabled"

    fun setHideExportPdf(context: Context, hide: Boolean) =
        PrefsStore.get(context).edit().putBoolean(KEY_HIDE_EXPORT_PDF, hide).apply().let {}

    fun getHideExportPdf(context: Context): Boolean =
        PrefsStore.get(context).getBoolean(KEY_HIDE_EXPORT_PDF, false)

    fun setHideExportCareerPdf(context: Context, hide: Boolean) =
        PrefsStore.get(context).edit().putBoolean(KEY_HIDE_EXPORT_CAREER_PDF, hide).apply().let {}

    fun getHideExportCareerPdf(context: Context): Boolean =
        PrefsStore.get(context).getBoolean(KEY_HIDE_EXPORT_CAREER_PDF, false)

    fun setHideExportCareerImage(context: Context, hide: Boolean) =
        PrefsStore.get(context).edit().putBoolean(KEY_HIDE_EXPORT_CAREER_IMAGE, hide).apply().let {}

    fun getHideExportCareerImage(context: Context): Boolean =
        PrefsStore.get(context).getBoolean(KEY_HIDE_EXPORT_CAREER_IMAGE, false)

    fun setHideAds(context: Context, hide: Boolean) =
        PrefsStore.get(context).edit().putBoolean(KEY_HIDE_ADS, hide).apply().let {}

    fun getHideAds(context: Context): Boolean =
        PrefsStore.get(context).getBoolean(KEY_HIDE_ADS, false)

    fun setNotificationsEnabled(context: Context, enabled: Boolean) =
        PrefsStore.get(context).edit().putBoolean(KEY_NOTIFICATIONS_ENABLED, enabled).apply().let {}

    fun getNotificationsEnabled(context: Context): Boolean =
        PrefsStore.get(context).getBoolean(KEY_NOTIFICATIONS_ENABLED, false)

    fun setIsAdmin(context: Context, isAdmin: Boolean) =
        PrefsStore.get(context).edit().putBoolean(KEY_IS_ADMIN, isAdmin).apply().let {}

    fun getIsAdmin(context: Context): Boolean =
        PrefsStore.get(context).getBoolean(KEY_IS_ADMIN, false)

    fun setCopyEnabled(context: Context, enabled: Boolean) =
        PrefsStore.get(context).edit().putBoolean(KEY_COPY_ENABLED, enabled).apply().let {}

    fun getCopyEnabled(context: Context): Boolean =
        PrefsStore.get(context).getBoolean(KEY_COPY_ENABLED, true)
}
