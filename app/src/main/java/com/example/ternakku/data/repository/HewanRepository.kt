package com.example.ternakku.data.repository

import com.example.ternakku.data.model.Hewan
import com.example.ternakku.data.model.HewanRequest
import com.example.ternakku.data.remote.HewanApi

class HewanRepository(private val api: HewanApi) {
    suspend fun getAll(): ApiResult<List<Hewan>> = runCatching { api.getAll().data }
        .fold({ ApiResult.Success(it) }, { ApiResult.Error(it.message ?: "Data gagal dimuat") })

    suspend fun getById(id: Int): ApiResult<Hewan> = runCatching { api.getById(id).data }
        .fold({ ApiResult.Success(it) }, { ApiResult.Error(it.message ?: "Detail gagal dimuat") })

    suspend fun create(request: HewanRequest): ApiResult<Hewan> = runCatching { api.create(request).data }
        .fold({ ApiResult.Success(it) }, { ApiResult.Error(it.message ?: "Data gagal ditambahkan") })

    suspend fun update(id: Int, request: HewanRequest): ApiResult<Hewan> = runCatching { api.update(id, request).data }
        .fold({ ApiResult.Success(it) }, { ApiResult.Error(it.message ?: "Data gagal diperbarui") })

    suspend fun delete(id: Int): ApiResult<String> = runCatching { api.delete(id).message }
        .fold({ ApiResult.Success(it) }, { ApiResult.Error(it.message ?: "Data gagal dihapus") })
}
