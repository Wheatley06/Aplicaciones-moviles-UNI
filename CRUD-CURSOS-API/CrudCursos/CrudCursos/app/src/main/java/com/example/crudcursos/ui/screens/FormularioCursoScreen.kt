package com.example.crudcursos.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.crudcursos.data.model.Curso
import com.example.crudcursos.viewmodel.CursoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormularioCursoScreen(viewModel: CursoViewModel, onVolver: () -> Unit) {
    val seleccionado by viewModel.seleccionado.collectAsState()
    val mensaje by viewModel.mensaje.collectAsState()

    var nombre by remember { mutableStateOf(seleccionado?.nombre ?: "") }
    var docente by remember { mutableStateOf(seleccionado?.docente ?: "") }
    var costo by remember { mutableStateOf(seleccionado?.costo?.toString() ?: "") }
    var vacantes by remember { mutableStateOf(seleccionado?.vacantes?.toString() ?: "") }

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(mensaje) {
        mensaje?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.limpiarMensaje()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text(if (seleccionado == null) "Registrar curso" else "Editar curso") })
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = nombre, onValueChange = { nombre = it },
                label = { Text("Nombre del curso") }, singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = docente, onValueChange = { docente = it },
                label = { Text("Docente") }, singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = costo, onValueChange = { costo = it },
                label = { Text("Costo") }, singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = vacantes, onValueChange = { vacantes = it },
                label = { Text("Vacantes") }, singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = {
                    val costoNum = costo.replace(',', '.').toDoubleOrNull()
                    val vacantesNum = vacantes.toIntOrNull()

                    if (nombre.isBlank() || docente.isBlank() || costoNum == null || vacantesNum == null) {
                        viewModel.mostrarMensaje("Complete todos los campos correctamente")
                    } else {
                        viewModel.guardar(
                            Curso(
                                id = seleccionado?.id,
                                nombre = nombre.trim(),
                                docente = docente.trim(),
                                costo = costoNum,
                                vacantes = vacantesNum
                            ),
                            onExito = onVolver
                        )
                    }
                }) {
                    Text(if (seleccionado == null) "Registrar" else "Guardar cambios")
                }
                OutlinedButton(onClick = onVolver) { Text("Cancelar") }
            }
        }
    }
}
