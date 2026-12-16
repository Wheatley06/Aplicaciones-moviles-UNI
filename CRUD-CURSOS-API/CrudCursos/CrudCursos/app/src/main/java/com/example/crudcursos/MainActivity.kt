package com.example.crudcursos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.crudcursos.ui.screens.FormularioCursoScreen
import com.example.crudcursos.ui.screens.ListaCursosScreen
import com.example.crudcursos.viewmodel.CursoViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: CursoViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = "lista") {
                    composable("lista") {
                        ListaCursosScreen(
                            viewModel = viewModel,
                            onAgregar = { navController.navigate("formulario") },
                            onEditar = { navController.navigate("formulario") }
                        )
                    }
                    composable("formulario") {
                        FormularioCursoScreen(
                            viewModel = viewModel,
                            onVolver = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}
