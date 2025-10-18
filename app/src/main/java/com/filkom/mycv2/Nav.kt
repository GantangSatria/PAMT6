package com.filkom.mycv2

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.filkom.mycv2.screen.Detail
import com.filkom.mycv2.screen.Daftar
import com.filkom.mycv2.screen.Login
import com.filkom.mycv2.viewmodel.UserViewModel

@Composable
fun Nav() {
    val navController = rememberNavController()
    val userViewModel: UserViewModel = viewModel()

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            Login(
                onLogin = { navController.navigate("detail") },
                onDaftar = { navController.navigate("daftar") },
                viewModel = userViewModel
            )
        }
        composable("detail") {
            Detail(
                onDaftar = { navController.navigate("daftar") },
                viewModel = userViewModel
            )
        }
        composable("daftar") {
            Daftar(
                onSimpan = { navController.navigate("detail") },
                viewModel = userViewModel
            )
        }
    }
}