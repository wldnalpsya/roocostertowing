package com.example.rocostertowing.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.NavType
import com.example.rocostertowing.ui.screens.*

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {
        composable("splash") {
            SplashScreen(navController)
        }
        composable("login") {
            LoginScreen(navController)
        }
        composable("home") {
            HomeScreen(navController)
        }
        composable("price_calc") {
            PriceCalcScreen(navController)
        }
        composable("tracking") {
            TrackingScreen(navController)
        }
        composable("chat") {
            ChatScreen(navController)
        }
        composable(
            route = "payment/{price}",
            arguments = listOf(navArgument("price") { type = NavType.StringType })
        ) { backStackEntry ->
            val price = backStackEntry.arguments?.getString("price") ?: "0"
            PaymentScreen(navController, price)
        }
    }
}
