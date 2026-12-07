package com.example.ternakku.data.repository

import com.example.ternakku.data.local.TokenStorage
import com.example.ternakku.data.model.LoginRequest
import com.example.ternakku.data.model.LoginResponse
import com.example.ternakku.data.model.RegisterRequest
import com.example.ternakku.data.model.RegisterResponse
import com.example.ternakku.data.remote.AuthApi

class AuthRepository(
    private val api: AuthApi,
    private val tokenStorage: TokenStorage
) {
    suspend fun login(email: String, password: String): ApiResult<LoginResponse> = runCatching {
        api.login(LoginRequest(email, password))
    }.fold(
        onSuccess = { response ->
            tokenStorage.saveToken(response.token)
            ApiResult.Success(response)
        },
        onFailure = { ApiResult.Error(it.message ?: "Login gagal") }
    )

    suspend fun register(username: String, email: String, password: String): ApiResult<RegisterResponse> = runCatching {
        api.register(RegisterRequest(username, email, password))
    }.fold(
        onSuccess = { ApiResult.Success(it) },
        onFailure = { ApiResult.Error(it.message ?: "Registrasi gagal") }
    )

    fun logout() = tokenStorage.clearToken()
    fun hasSession() = tokenStorage.hasSession()
}
