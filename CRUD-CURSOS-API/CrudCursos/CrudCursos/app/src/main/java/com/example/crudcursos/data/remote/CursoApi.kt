package com.example.crudcursos.data.remote

import com.example.crudcursos.data.model.Curso
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface CursoApi {
    @GET("cursos")
    suspend fun listar(): List<Curso>

    @GET("cursos/{id}")
    suspend fun obtener(@Path("id") id: Int): Curso

    @POST("cursos")
    suspend fun crear(@Body curso: Curso): Response<Unit>

    @PUT("cursos/{id}")
    suspend fun actualizar(@Path("id") id: Int, @Body curso: Curso): Response<Unit>

    @DELETE("cursos/{id}")
    suspend fun eliminar(@Path("id") id: Int): Response<Unit>
}
