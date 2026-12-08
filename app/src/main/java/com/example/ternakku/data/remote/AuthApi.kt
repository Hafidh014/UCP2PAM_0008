package com.example.ternakku.data.remote

import com.example.ternakku.data.model.LoginRequest
import com.example.ternakku.data.model.LoginResponse
import com.example.ternakku.data.model.RegisterRequest
import com.example.ternakku.data.model.RegisterResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {
    @POST("auth/login")
    /** Menjalankan fungsi login untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    suspend fun login(@Body request: LoginRequest): LoginResponse

    @POST("auth/register")
    /** Menjalankan fungsi register untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    suspend fun register(@Body request: RegisterRequest): RegisterResponse
}

