package com.example.crudcursos.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.crudcursos.data.model.Curso
import com.example.crudcursos.viewmodel.CursoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaCursosScreen(
    viewModel: CursoViewModel,
    onAgregar: () -> Unit,
    onEditar: () -> Unit
) {
    val cursos by viewModel.cursos.collectAsState()
    val cargando by viewModel.cargando.collectAsState()
    val mensaje by viewModel.mensaje.collectAsState()

    val snackbarHostState = remember { SnackbarHostState() }
    var cursoAEliminar by remember { mutableStateOf<Curso?>(null) }

    LaunchedEffect(mensaje) {
        mensaje?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.limpiarMensaje()
        }
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Cursos") }) },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                viewModel.seleccionar(null)
                onAgregar()
            }) {
                Text("+", style = MaterialTheme.typography.headlineMedium)
            }
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)) {
            if (cargando) {
                CircularProgressIndicator(Modifier.align(Alignment.Center))
            } else if (cursos.isEmpty()) {
                Text("No hay cursos registrados", modifier = Modifier.align(Alignment.Center))
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(cursos, key = { it.id ?: it.hashCode() }) { curso ->
                        CursoItem(
                            curso = curso,
                            onEditar = {
                                viewModel.seleccionar(curso)
                                onEditar()
                            },
                            onEliminar = { cursoAEliminar = curso }
                        )
                    }
                }
            }
        }
    }

    cursoAEliminar?.let { curso ->
        AlertDialog(
            onDismissRequest = { cursoAEliminar = null },
            title = { Text("Eliminar curso") },
            text = { Text("¿Está seguro de eliminar el curso \"${curso.nombre}\"?") },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.eliminar(curso)
                    cursoAEliminar = null
                }) { Text("Eliminar") }
            },
            dismissButton = {
                TextButton(onClick = { cursoAEliminar = null }) { Text("Cancelar") }
            }
        )
    }
}

@Composable
private fun CursoItem(curso: Curso, onEditar: () -> Unit, onEliminar: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = curso.nombre,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text("Docente: ${curso.docente}")
            Text("Costo: S/ ${"%.2f".format(curso.costo)}")
            Text("Vacantes: ${curso.vacantes}")

            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(onClick = onEditar) { Text("Editar") }
                OutlinedButton(onClick = onEliminar) { Text("Eliminar") }
            }
        }
    }
}
