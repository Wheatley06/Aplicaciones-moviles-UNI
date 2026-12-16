package com.example.crudcursos.data.model

data class Curso(
    val id: Int? = null,
    val nombre: String,
    val docente: String,
    val costo: Double,
    val vacantes: Int
)
