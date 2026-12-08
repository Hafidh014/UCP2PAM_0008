package com.example.ternakku.data.local

import android.content.Context

class TokenStorage(context: Context) {
    private val preferences = context.getSharedPreferences(PREFERENCES_NAME, Context.MODE_PRIVATE)

    /** Menjalankan fungsi getToken untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    fun getToken(): String? = preferences.getString(KEY_TOKEN, null)

    /** Menjalankan fungsi saveToken untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    fun saveToken(token: String) {
        preferences.edit().putString(KEY_TOKEN, token).apply()
    }

    /** Menjalankan fungsi clearToken untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    fun clearToken() {
        preferences.edit().remove(KEY_TOKEN).apply()
    }

    /** Menjalankan fungsi hasSession untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    fun hasSession(): Boolean = !getToken().isNullOrBlank()

    private companion object {
        const val PREFERENCES_NAME = "ternakku_session"
        const val KEY_TOKEN = "jwt_token"
    }
}

