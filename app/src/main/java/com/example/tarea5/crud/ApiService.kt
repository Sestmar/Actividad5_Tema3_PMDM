package com.example.tarea5.crud

import com.example.tarea5.data.Curso
import com.example.tarea5.data.CursoCreateRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiService {
    @GET("cursos")
    suspend fun getCursos(): List<Curso>

    @POST("cursos")
    suspend fun createCurso(@Body curso: CursoCreateRequest): Curso // <-- CAMBIO AQUÍ

    @PUT("cursos/{id}")
    suspend fun updateCurso(@Path("id") id: Long, @Body curso: Curso): Curso

    @DELETE("cursos/{id}")
    suspend fun deleteCurso(@Path("id") id: Long): Response<Unit>
}