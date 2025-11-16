package com.example.tarea5.crud

import com.example.tarea5.data.Curso
import com.example.tarea5.data.CursoCreateRequest
import javax.inject.Inject

class CrudRepository @Inject constructor(private val apiService: ApiService) {

    suspend fun getCursos(): List<Curso> = apiService.getCursos()

    suspend fun createCurso(curso: CursoCreateRequest): Curso = apiService.createCurso(curso) // <-- CAMBIO AQUÍ

    suspend fun updateCurso(id: Long, curso: Curso): Curso = apiService.updateCurso(id, curso)

    suspend fun deleteCurso(id: Long) = apiService.deleteCurso(id)
}