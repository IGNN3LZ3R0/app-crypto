package com.epn.criptoapi.ui.navigation


import androidx.compose.material.icons.filled.Favorite
import com.epn.criptoapi.ui.screens.FavoritesScreen


import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import com.epn.criptoapi.ui.screens.CryptoListScreen
import com.epn.criptoapi.ui.screens.CryptoDetailScreen
import com.epn.criptoapi.ui.screens.TrendingScreen
import com.epn.criptoapi.ui.viewmodel.CryptoDetailViewModel
import com.epn.criptoapi.ui.viewmodel.CryptoViewModel
import com.epn.criptoapi.ui.viewmodel.TrendingViewModel

sealed class Screen(val route: String, val label: String, val icon: ImageVector) {
    object List : Screen("list", "Criptos", Icons.Default.List)
    object Trending : Screen("trending", "Trending", Icons.Default.TrendingUp)
    object Favorites : Screen("favorites", "Favoritos", Icons.Default.Favorite)
    object Detail : Screen("detail/{cryptoId}", "Detalle", Icons.Default.Info) {
        fun createRoute(cryptoId: String) = "detail/$cryptoId"
    }
}

@Composable
fun MainScreen() {
    val navController = rememberNavController()
    val bottomBarScreens = listOf(Screen.List, Screen.Trending, Screen.Favorites)

    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route
                bottomBarScreens.forEach { screen ->
                    NavigationBarItem(
                        icon = { Icon(screen.icon, contentDescription = screen.label) },
                        label = { Text(screen.label) },
                        selected = currentRoute?.startsWith(screen.route) == true,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.startDestinationId) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.List.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.List.route) {
                val viewModel: CryptoViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
                CryptoListScreen(
                    viewModel = viewModel,
                    onCryptoClick = { cryptoId ->
                        navController.navigate(Screen.Detail.createRoute(cryptoId))
                    }
                )
            }
            composable(Screen.Trending.route) {
                val viewModel: TrendingViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
                TrendingScreen(
                    viewModel = viewModel,
                    onCryptoClick = { cryptoId ->
                        navController.navigate(Screen.Detail.createRoute(cryptoId))
                    }
                )
            }
            composable(Screen.Favorites.route) {
                val viewModel: CryptoViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
                FavoritesScreen(
                    viewModel = viewModel,
                    onCryptoClick = { cryptoId ->
                        navController.navigate(Screen.Detail.createRoute(cryptoId))
                    }
                )
            }
            composable(
                route = Screen.Detail.route,
                arguments = listOf(navArgument("cryptoId") { type = NavType.StringType })
            ) { backStackEntry ->
                val cryptoId = backStackEntry.arguments?.getString("cryptoId") ?: return@composable
                val viewModel: CryptoDetailViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
                CryptoDetailScreen(
                    cryptoId = cryptoId,
                    viewModel = viewModel,
                    onBackClick = { navController.popBackStack() }
                )
            }
        }
    }
}