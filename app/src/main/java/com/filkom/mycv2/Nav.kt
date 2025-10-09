package com.filkom.mycv2

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.filkom.mycv2.screen.Detail
import com.filkom.mycv2.screen.Daftar
import com.filkom.mycv2.screen.Login

@Composable
fun Nav() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            Login(
                onLogin = { navController.navigate("detail") },
                onDaftar = { navController.navigate("daftar") }
            )
        }
        composable("detail") {
            Detail(
                onDaftar = { navController.navigate("daftar") }
            )
        }
        composable("daftar") {
            Daftar(
                onSimpan = { navController.navigate("detail") }
            )
        }
    }
}