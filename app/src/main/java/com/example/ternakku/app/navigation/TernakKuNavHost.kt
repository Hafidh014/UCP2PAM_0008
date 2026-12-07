package com.example.ternakku.app.navigation

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ternakku.ui.screens.auth.LoginScreen
import com.example.ternakku.ui.screens.hewan.HewanDetailScreen
import com.example.ternakku.ui.screens.hewan.HewanFormScreen
import com.example.ternakku.ui.screens.dashboard.DashboardScreen
import com.example.ternakku.ui.screens.hewan.HewanListScreen
import com.example.ternakku.ui.screens.profile.ProfileScreen
import com.example.ternakku.ui.screens.splash.SplashScreen
import com.example.ternakku.core.ui.components.BottomBar

@Composable
fun TernakKuNavHost() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Routes.SPLASH) {
        composable(Routes.SPLASH) {
            SplashScreen(onDestination = { destination ->
                navController.navigate(destination) { popUpTo(Routes.SPLASH) { inclusive = true } }
            })
        }
        composable(Routes.LOGIN) {
            LoginScreen(onLoginSuccess = {
                navController.navigate(Routes.DASHBOARD) { popUpTo(Routes.LOGIN) { inclusive = true } }
            })
        }
        composable(Routes.DASHBOARD) { DashboardScreen() }
        composable(Routes.HEWAN) { HewanListScreen(onHewanClick = { navController.navigate(Routes.detail(it)) }) }
        composable(
            route = Routes.HEWAN_DETAIL,
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { entry ->
            HewanDetailScreen(
                id = entry.arguments?.getInt("id") ?: return@composable,
                onDeleted = { navController.popBackStack() }
            )
        }
        composable(Routes.HEWAN_FORM) { entry ->
            val editId = entry.arguments?.getString("editId")?.toIntOrNull()
            HewanFormScreen(editId = editId, onSaved = { navController.popBackStack() })
        }
        composable(Routes.PROFILE) {
            ProfileScreen(onLogout = {
                navController.navigate(Routes.LOGIN) { popUpTo(0) }
            })
        }
    }
}

@Composable
private fun PlaceholderScreen(route: String) {
    androidx.compose.material3.Text(route)
}
