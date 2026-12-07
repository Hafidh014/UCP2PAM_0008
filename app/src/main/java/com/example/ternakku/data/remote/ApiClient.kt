package com.example.ternakku.data.remote

import com.example.ternakku.data.local.TokenStorage
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor

class ApiClient(tokenStorage: TokenStorage) {
    private val client = OkHttpClient.Builder()
        .addInterceptor(AuthInterceptor(tokenStorage))
        .addInterceptor(HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BASIC })
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(client)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val authApi: AuthApi = retrofit.create(AuthApi::class.java)
    val hewanApi: HewanApi = retrofit.create(HewanApi::class.java)

    private companion object {
        const val BASE_URL = "http://127.0.0.1:3000/api/v1/"
    }
}
