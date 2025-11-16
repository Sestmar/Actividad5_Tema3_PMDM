package com.example.tarea5.crud

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tarea5.data.Curso
import com.example.tarea5.data.CursoCreateRequest
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class CrudUiState {
    object Loading : CrudUiState()
    data class Success(val cursos: List<Curso>) : CrudUiState()
    data class Error(val message: String) : CrudUiState()
}

@HiltViewModel
class CrudViewModel @Inject constructor(private val repository: CrudRepository) : ViewModel() {

    private val _uiState = MutableStateFlow<CrudUiState>(CrudUiState.Loading)
    val uiState: StateFlow<CrudUiState> = _uiState

    init {
        loadCursos()
    }

    private fun loadCursos() {
        viewModelScope.launch {
            _uiState.value = CrudUiState.Loading
            try {
                val cursos = repository.getCursos()
                _uiState.value = CrudUiState.Success(cursos)
            } catch (e: Exception) {
                _uiState.value = CrudUiState.Error("Error al cargar los cursos: ${e.message}")
            }
        }
    }

    fun createCurso(curso: CursoCreateRequest) { // <-- CAMBIO AQUÍ
        viewModelScope.launch {
            try {
                repository.createCurso(curso)
                loadCursos()
            } catch (e: Exception) {
                _uiState.value = CrudUiState.Error("Error al crear el curso: ${e.message}")
            }
        }
    }

    fun updateCurso(id: Long, curso: Curso) {
        viewModelScope.launch {
            try {
                repository.updateCurso(id, curso)
                loadCursos()
            } catch (e: Exception) {
                _uiState.value = CrudUiState.Error("Error al actualizar el curso: ${e.message}")
            }
        }
    }

    fun deleteCurso(id: Long) {
        viewModelScope.launch {
            try {
                repository.deleteCurso(id)
                loadCursos()
            } catch (e: Exception) {
                _uiState.value = CrudUiState.Error("Error al borrar el curso: ${e.message}")
            }
        }
    }
}