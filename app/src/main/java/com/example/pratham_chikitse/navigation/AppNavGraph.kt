package com.example.pratham_chikitse.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.pratham_chikitse.ui.detail.DetailScreen
import com.example.pratham_chikitse.ui.home.HomeScreen
import com.example.pratham_chikitse.ui.hospital.HospitalScreen

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(onEmergencyClick = { id -> navController.navigate("detail/$id") })
        }
        composable(
            route = "detail/{emergencyId}",
            arguments = listOf(navArgument("emergencyId") { type = NavType.StringType })
        ) {
            DetailScreen(
                emergencyId = it.arguments?.getString("emergencyId").orEmpty(),
                onFindHospital = { navController.navigate("hospital") }
            )
        }
        composable("hospital") {
            HospitalScreen()
        }
    }
}
