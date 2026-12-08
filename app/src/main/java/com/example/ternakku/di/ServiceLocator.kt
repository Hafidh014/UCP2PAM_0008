package com.example.ternakku.di

import android.content.Context
import com.example.ternakku.data.local.TokenStorage
import com.example.ternakku.data.remote.ApiClient
import com.example.ternakku.data.repository.AuthRepository
import com.example.ternakku.data.repository.HewanRepository

object ServiceLocator {
    private lateinit var tokenStorage: TokenStorage
    private lateinit var apiClient: ApiClient

    lateinit var authRepository: AuthRepository
        private set
    lateinit var hewanRepository: HewanRepository
        private set

    /** Menjalankan fungsi initialize untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    fun initialize(context: Context) {
        tokenStorage = TokenStorage(context.applicationContext)
        apiClient = ApiClient(tokenStorage)
        authRepository = AuthRepository(apiClient.authApi, tokenStorage)
        hewanRepository = HewanRepository(apiClient.hewanApi)
    }
}

