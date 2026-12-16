package com.example.crudcursos.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    // Emulador Android:
    private const val BASE_URL = "http://10.0.2.2:8080/api/"
    // Celular físico (reemplaza por la IP de tu PC):
    // private const val BASE_URL = "http://192.168.1.X:8080/api/"

    val api: CursoApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(CursoApi::class.java)
    }
}
