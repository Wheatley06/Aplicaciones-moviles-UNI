package com.example.crudcursos.data.repository

import com.example.crudcursos.data.model.Curso
import com.example.crudcursos.data.remote.CursoApi
import com.example.crudcursos.data.remote.RetrofitClient
import retrofit2.Response

class CursoRepository(private val api: CursoApi = RetrofitClient.api) {

    private fun verificar(r: Response<Unit>) {
        if (!r.isSuccessful) error("Código HTTP ${r.code()}")
    }

    suspend fun listar(): Result<List<Curso>> = runCatching { api.listar() }
    suspend fun obtener(id: Int): Result<Curso> = runCatching { api.obtener(id) }
    suspend fun crear(curso: Curso): Result<Unit> = runCatching { verificar(api.crear(curso)) }
    suspend fun actualizar(id: Int, curso: Curso): Result<Unit> =
        runCatching { verificar(api.actualizar(id, curso)) }
    suspend fun eliminar(id: Int): Result<Unit> = runCatching { verificar(api.eliminar(id)) }
}
