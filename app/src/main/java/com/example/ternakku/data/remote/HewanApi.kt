package com.example.ternakku.data.remote

import com.example.ternakku.data.model.HewanListResponse
import com.example.ternakku.data.model.HewanRequest
import com.example.ternakku.data.model.HewanResponse
import com.example.ternakku.data.model.MessageResponse
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface HewanApi {
    @GET("hewan/")
    suspend fun getAll(): HewanListResponse

    @GET("hewan/{id}")
    suspend fun getById(@Path("id") id: Int): HewanResponse

    @POST("hewan")
    suspend fun create(@Body request: HewanRequest): HewanResponse

    @PUT("hewan/{id}")
    suspend fun update(@Path("id") id: Int, @Body request: HewanRequest): HewanResponse

    @DELETE("hewan/{id}")
    suspend fun delete(@Path("id") id: Int): MessageResponse
}
