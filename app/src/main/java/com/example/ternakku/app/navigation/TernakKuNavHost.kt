package com.example.ternakku.app.navigation

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ternakku.core.ui.components.BottomBar
import com.example.ternakku.ui.screens.auth.LoginScreen
import com.example.ternakku.ui.screens.auth.RegisterScreen
import com.example.ternakku.ui.screens.dashboard.DashboardScreen
import com.example.ternakku.ui.screens.hewan.HewanDetailScreen
import com.example.ternakku.ui.screens.hewan.HewanFormScreen
import com.example.ternakku.ui.screens.hewan.HewanListScreen
import com.example.ternakku.ui.screens.profile.ProfileScreen
import com.example.ternakku.ui.screens.splash.SplashScreen

@Composable
        /** Menjalankan fungsi TernakKuNavHost untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
fun TernakKuNavHost() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showBottomBar =
        currentRoute == Routes.DASHBOARD || currentRoute == Routes.HEWAN || currentRoute == Routes.PROFILE

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                BottomBar(
                    selectedRoute = currentRoute ?: Routes.DASHBOARD,
                    onRouteSelected = { route ->
                        navController.navigate(route) {
                            launchSingleTop = true; restoreState = true
                        }
                    }
                )
            }
        }
    ) { padding ->
        NavHost(navController = navController, startDestination = Routes.SPLASH) {
            composable(Routes.SPLASH) {
                SplashScreen(onDestination = { destination ->
                    navController.navigate(destination) {
                        popUpTo(Routes.SPLASH) {
                            inclusive = true
                        }
                    }
                })
            }
            composable(Routes.LOGIN) {
                LoginScreen(
                    onLoginSuccess = {
                        navController.navigate(Routes.DASHBOARD) {
                            popUpTo(Routes.LOGIN) {
                                inclusive = true
                            }
                        }
                    },
                    onRegister = { navController.navigate("register") },
                    contentPadding = padding
                )
            }
            composable("register") {
                RegisterScreen(
                    onRegistered = { navController.popBackStack() },
                    contentPadding = padding
                )
            }
            composable(Routes.DASHBOARD) { DashboardScreen(contentPadding = padding) }
            composable(Routes.HEWAN) {
                HewanListScreen(
                    onHewanClick = { navController.navigate(Routes.detail(it)) },
                    onAdd = { navController.navigate(Routes.form()) },
                    contentPadding = padding
                )
            }
            composable(
                Routes.HEWAN_DETAIL,
                arguments = listOf(navArgument("id") { type = NavType.IntType })
            ) { entry ->
                val id = entry.arguments?.getInt("id") ?: return@composable
                HewanDetailScreen(
                    id = id,
                    onEdit = { navController.navigate(Routes.form(id)) },
                    onDeleted = { navController.popBackStack() },
                    contentPadding = padding
                )
            }
            composable(Routes.HEWAN_FORM) { entry ->
                HewanFormScreen(
                    entry.arguments?.getString("editId")?.toIntOrNull(),
                    onSaved = { navController.popBackStack() },
                    contentPadding = padding
                )
            }
            composable(Routes.PROFILE) {
                ProfileScreen(onLogout = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(
                            0
                        )
                    }
                }, contentPadding = padding)
            }
        }
    }
}

