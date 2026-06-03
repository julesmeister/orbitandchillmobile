package com.julesmeister.orbitandchill.auth

import android.content.Context
import com.google.gson.Gson

object UserSession {
    private const val PREFS_NAME = "user_session"
    private const val KEY_JWT_TOKEN = "jwt_token"
    private const val KEY_USER_DATA = "user_data_json"
    private const val KEY_IS_SIGNED_IN = "is_signed_in"
    private const val KEY_DISPLAY_NAME = "display_name"
    private const val KEY_EMAIL = "email"
    private const val KEY_PHOTO_URL = "photo_url"
    private const val KEY_USER_ID = "user_id"

    private val gson = Gson()

    fun saveSession(context: Context, response: AuthResponse) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().apply {
            putString(KEY_JWT_TOKEN, response.token)
            putBoolean(KEY_IS_SIGNED_IN, true)
            response.user?.let { user ->
                putString(KEY_USER_ID, user.id)
                putString(KEY_EMAIL, user.email)
                putString(KEY_DISPLAY_NAME, user.username)
                putString(KEY_PHOTO_URL, user.profilePictureUrl)
            }
            if (response.user != null) {
                putString(KEY_USER_DATA, gson.toJson(response.user))
            }
            apply()
        }
    }

    fun getJwtToken(context: Context): String? {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getString(KEY_JWT_TOKEN, null)
    }

    fun isSignedIn(context: Context): Boolean {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getBoolean(KEY_IS_SIGNED_IN, false) && getJwtToken(context) != null
    }

    fun getDisplayName(context: Context): String? {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getString(KEY_DISPLAY_NAME, null)
    }

    fun getEmail(context: Context): String? {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getString(KEY_EMAIL, null)
    }

    fun getPhotoUrl(context: Context): String? {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getString(KEY_PHOTO_URL, null)
    }

    fun getUserId(context: Context): String? {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getString(KEY_USER_ID, null)
    }

    fun clearSession(context: Context) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit().clear().apply()
    }
}
