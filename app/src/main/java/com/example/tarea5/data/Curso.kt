package com.example.tarea5.data

import com.google.gson.annotations.SerializedName

// Objeto para LEER y ACTUALIZAR (tiene ID)
data class Curso(
    @SerializedName("id")
    val id: Long,
    @SerializedName("nombre")
    val nombre: String,
    @SerializedName("descripcion")
    val descripcion: String,
    @SerializedName("instructor")
    val instructor: String,
    @SerializedName("duracionHoras")
    val duracionHoras: Int,
    @SerializedName("precio")
    val precio: Double,
    @SerializedName("nivel")
    val nivel: String
)

// Objeto SOLO PARA CREAR (NO tiene ID)
data class CursoCreateRequest(
    @SerializedName("nombre")
    val nombre: String,
    @SerializedName("descripcion")
    val descripcion: String,
    @SerializedName("instructor")
    val instructor: String,
    @SerializedName("duracionHoras")
    val duracionHoras: Int,
    @SerializedName("precio")
    val precio: Double,
    @SerializedName("nivel")
    val nivel: String
)