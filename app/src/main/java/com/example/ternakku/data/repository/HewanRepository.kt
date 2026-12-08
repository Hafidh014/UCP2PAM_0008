package com.example.ternakku.data.repository

import com.example.ternakku.data.model.Hewan
import com.example.ternakku.data.model.HewanRequest
import com.example.ternakku.data.remote.HewanApi

class HewanRepository(private val api: HewanApi) {
    /** Menjalankan fungsi getAll untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    suspend fun getAll(): ApiResult<List<Hewan>> = runCatching { api.getAll().data }
        .fold({ ApiResult.Success(it) }, { ApiResult.Error(it.message ?: "Data gagal dimuat") })

    /** Menjalankan fungsi getById untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    suspend fun getById(id: Int): ApiResult<Hewan> = runCatching { api.getById(id).data }
        .fold({ ApiResult.Success(it) }, { ApiResult.Error(it.message ?: "Detail gagal dimuat") })

    /** Menjalankan fungsi create untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    suspend fun create(request: HewanRequest): ApiResult<Hewan> = runCatching { api.create(request).data }
        .fold({ ApiResult.Success(it) }, { ApiResult.Error(it.message ?: "Data gagal ditambahkan") })

    /** Menjalankan fungsi update untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    suspend fun update(id: Int, request: HewanRequest): ApiResult<Hewan> = runCatching { api.update(id, request).data }
        .fold({ ApiResult.Success(it) }, { ApiResult.Error(it.message ?: "Data gagal diperbarui") })

    /** Menjalankan fungsi delete untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    suspend fun delete(id: Int): ApiResult<String> = runCatching { api.delete(id).message }
        .fold({ ApiResult.Success(it) }, { ApiResult.Error(it.message ?: "Data gagal dihapus") })
}

