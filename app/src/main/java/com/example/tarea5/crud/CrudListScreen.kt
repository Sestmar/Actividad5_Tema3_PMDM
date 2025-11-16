package com.example.tarea5.crud

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.tarea5.data.Curso
import com.example.tarea5.data.CursoCreateRequest

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CrudListScreen(
    viewModel: CrudViewModel = hiltViewModel(),
    onSignOut: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    var showDialog by remember { mutableStateOf(false) }
    var currentCurso by remember { mutableStateOf<Curso?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Listado de Cursos") },
                actions = {
                    IconButton(onClick = onSignOut) {
                        Icon(Icons.Default.ExitToApp, contentDescription = "Cerrar Sesión")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                currentCurso = null
                showDialog = true
            }) {
                Icon(Icons.Default.Add, contentDescription = "Añadir Curso")
            }
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)) {
            when (val state = uiState) {
                is CrudUiState.Loading -> CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                is CrudUiState.Success -> {
                    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        items(state.cursos) { curso ->
                            CursoCard(
                                curso = curso,
                                onEdit = {
                                    currentCurso = it
                                    showDialog = true
                                },
                                onDelete = { viewModel.deleteCurso(curso.id) }
                            )
                        }
                    }
                }
                is CrudUiState.Error -> Text(
                    text = state.message,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.align(Alignment.Center).padding(16.dp)
                )
            }
        }
    }

    if (showDialog) {
        CursoDialog(
            curso = currentCurso,
            onDismiss = { showDialog = false },
            onConfirm = { curso ->
                // --- LÓGICA DE CREACIÓN/ACTUALIZACIÓN ---
                if (curso.id == 0L) { // Es un curso nuevo
                    val cursoRequest = CursoCreateRequest(
                        nombre = curso.nombre,
                        descripcion = curso.descripcion,
                        instructor = curso.instructor,
                        duracionHoras = curso.duracionHoras,
                        precio = curso.precio,
                        nivel = curso.nivel
                    )
                    viewModel.createCurso(cursoRequest)
                } else { // Es una actualización
                    viewModel.updateCurso(curso.id, curso)
                }
                showDialog = false
            }
        )
    }
}

@Composable
fun CursoCard(curso: Curso, onEdit: (Curso) -> Unit, onDelete: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth(), elevation = CardDefaults.cardElevation(4.dp)) {
        ListItem(
            headlineContent = { Text(curso.nombre, fontWeight = FontWeight.Bold) },
            supportingContent = {
                Column {
                    Text(curso.descripcion)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("Instructor: ${curso.instructor}", fontSize = 12.sp, color = MaterialTheme.colorScheme.outline)
                }
            },
            trailingContent = {
                Row {
                    IconButton(onClick = { onEdit(curso) }) {
                        Icon(Icons.Default.Edit, contentDescription = "Editar")
                    }
                    IconButton(onClick = onDelete) {
                        Icon(Icons.Default.Delete, contentDescription = "Borrar")
                    }
                }
            }
        )
    }
}

@Composable
fun CursoDialog(curso: Curso?, onDismiss: () -> Unit, onConfirm: (Curso) -> Unit) {
    var nombre by remember { mutableStateOf(curso?.nombre ?: "") }
    var descripcion by remember { mutableStateOf(curso?.descripcion ?: "") }
    var instructor by remember { mutableStateOf(curso?.instructor ?: "") }
    var duracion by remember { mutableStateOf(curso?.duracionHoras?.toString() ?: "") }
    var precio by remember { mutableStateOf(curso?.precio?.toString() ?: "") }
    var nivel by remember { mutableStateOf(curso?.nivel ?: "") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (curso == null) "Nuevo Curso" else "Editar Curso") },
        text = {
            Column {
                OutlinedTextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre") })
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(value = descripcion, onValueChange = { descripcion = it }, label = { Text("Descripción") })
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(value = instructor, onValueChange = { instructor = it }, label = { Text("Instructor") })
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(value = duracion, onValueChange = { duracion = it }, label = { Text("Duración (Horas)") })
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(value = precio, onValueChange = { precio = it }, label = { Text("Precio") })
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(value = nivel, onValueChange = { nivel = it }, label = { Text("Nivel") })
            }
        },
        confirmButton = {
            Button(onClick = {
                val duracionInt = duracion.toIntOrNull() ?: 0
                val precioDouble = precio.toDoubleOrNull() ?: 0.0
                onConfirm(
                    Curso(
                        id = curso?.id ?: 0L,
                        nombre = nombre,
                        descripcion = descripcion,
                        instructor = instructor,
                        duracionHoras = duracionInt,
                        precio = precioDouble,
                        nivel = nivel
                    )
                )
            }) { Text("Guardar") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancelar") }
        }
    )
}