package com.example.ternakku.data.local

import android.content.Context

class TokenStorage(context: Context) {
    private val preferences = context.getSharedPreferences(PREFERENCES_NAME, Context.MODE_PRIVATE)

    fun getToken(): String? = preferences.getString(KEY_TOKEN, null)

    fun saveToken(token: String) {
        preferences.edit().putString(KEY_TOKEN, token).apply()
    }

    fun clearToken() {
        preferences.edit().remove(KEY_TOKEN).apply()
    }

    fun hasSession(): Boolean = !getToken().isNullOrBlank()

    private companion object {
        const val PREFERENCES_NAME = "ternakku_session"
        const val KEY_TOKEN = "jwt_token"
    }
}
