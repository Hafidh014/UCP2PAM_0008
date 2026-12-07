package com.example.ternakku.data.repository

import com.example.ternakku.data.local.TokenStorage
import com.example.ternakku.data.model.LoginRequest
import com.example.ternakku.data.model.LoginResponse
import com.example.ternakku.data.model.RegisterRequest
import com.example.ternakku.data.model.RegisterResponse
import com.example.ternakku.data.remote.AuthApi
import retrofit2.HttpException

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
        onFailure = { ApiResult.Error(errorMessage(it, "Login gagal"), (it as? HttpException)?.code()) }
    )

    suspend fun register(username: String, email: String, password: String): ApiResult<RegisterResponse> = runCatching {
        api.register(RegisterRequest(username, email, password))
    }.fold(
        onSuccess = { ApiResult.Success(it) },
        onFailure = { ApiResult.Error(errorMessage(it, "Registrasi gagal"), (it as? HttpException)?.code()) }
    )

    private fun errorMessage(error: Throwable, fallback: String): String {
        if (error is HttpException) {
            val body = error.response()?.errorBody()?.string()
            if (!body.isNullOrBlank()) return body
        }
        return error.message ?: fallback
    }

    fun logout() = tokenStorage.clearToken()
    fun hasSession() = tokenStorage.hasSession()
}
