package com.example.ternakku.data.remote

import com.example.ternakku.data.local.TokenStorage
import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor(private val tokenStorage: TokenStorage) : Interceptor {
    /** Menjalankan fungsi intercept untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    override fun intercept(chain: Interceptor.Chain): Response {
        val token = tokenStorage.getToken()
        val request = chain.request().newBuilder().apply {
            if (!token.isNullOrBlank()) addHeader("Authorization", "Bearer $token")
        }.build()
        val response = chain.proceed(request)
        if (response.code == 401) tokenStorage.clearToken()
        return response
    }
}

