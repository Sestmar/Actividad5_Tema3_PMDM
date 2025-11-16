package com.example.tarea5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tarea5.auth.AuthViewModel
import com.example.tarea5.auth.LoginScreen
import com.example.tarea5.crud.CrudListScreen
import com.example.tarea5.ui.theme.Tarea5Theme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val authViewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Tarea5Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    val startDestination = "login"

                    NavHost(navController = navController, startDestination = startDestination) {
                        composable("login") {
                            LoginScreen(
                                onLoginSuccess = {
                                    navController.navigate("crud_list") {
                                        popUpTo("login") { inclusive = true }
                                    }
                                }
                            )
                        }
                        composable("crud_list") {
                            CrudListScreen(
                                onSignOut = {
                                    authViewModel.signOut() // Llamamos al ViewModel real
                                    navController.navigate("login") {
                                        popUpTo("crud_list") { inclusive = true } // Corregido el popUpTo
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}