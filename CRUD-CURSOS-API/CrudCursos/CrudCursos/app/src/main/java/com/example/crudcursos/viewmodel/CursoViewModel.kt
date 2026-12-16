package com.example.crudcursos.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.crudcursos.data.model.Curso
import com.example.crudcursos.data.repository.CursoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CursoViewModel(
    private val repository: CursoRepository = CursoRepository()
) : ViewModel() {

    private val _cursos = MutableStateFlow<List<Curso>>(emptyList())
    val cursos: StateFlow<List<Curso>> = _cursos.asStateFlow()

    private val _cargando = MutableStateFlow(false)
    val cargando: StateFlow<Boolean> = _cargando.asStateFlow()

    private val _mensaje = MutableStateFlow<String?>(null)
    val mensaje: StateFlow<String?> = _mensaje.asStateFlow()

    private val _seleccionado = MutableStateFlow<Curso?>(null)
    val seleccionado: StateFlow<Curso?> = _seleccionado.asStateFlow()

    init { listar() }

    fun seleccionar(curso: Curso?) { _seleccionado.value = curso }
    fun limpiarMensaje() { _mensaje.value = null }
    fun mostrarMensaje(texto: String) { _mensaje.value = texto }

    fun listar() {
        viewModelScope.launch {
            _cargando.value = true
            repository.listar()
                .onSuccess { _cursos.value = it }
                .onFailure { _mensaje.value = "Error al cargar cursos: ${it.message}" }
            _cargando.value = false
        }
    }

    fun guardar(curso: Curso, onExito: () -> Unit) {
        viewModelScope.launch {
            val id = curso.id
            val resultado = if (id == null) repository.crear(curso)
            else repository.actualizar(id, curso)

            resultado
                .onSuccess {
                    _mensaje.value = if (id == null) "Curso registrado correctamente"
                    else "Curso actualizado correctamente"
                    listar()
                    onExito()
                }
                .onFailure { _mensaje.value = "Error al guardar: ${it.message}" }
        }
    }

    fun eliminar(curso: Curso) {
        val id = curso.id ?: return
        viewModelScope.launch {
            repository.eliminar(id)
                .onSuccess {
                    _mensaje.value = "Curso eliminado correctamente"
                    listar()
                }
                .onFailure { _mensaje.value = "Error al eliminar: ${it.message}" }
        }
    }
}
