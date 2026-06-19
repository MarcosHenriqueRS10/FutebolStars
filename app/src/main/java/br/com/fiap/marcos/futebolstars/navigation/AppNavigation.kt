package br.com.fiap.marcos.futebolstars.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import br.com.fiap.marcos.futebolstars.ui.DetailScreen
import br.com.fiap.marcos.futebolstars.ui.HomeScreen
import br.com.fiap.marcos.futebolstars.ui.IntroScreen
import br.com.fiap.marcos.futebolstars.ui.SplashScreen

object Routes {
    const val Splash = "splash"
    const val Intro = "intro"
    const val Home = "home"
    const val Detail = "detail"
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    var favoriteIds by rememberSaveable {
        mutableStateOf(listOf<Int>())
    }

    fun toggleFavorite(playerId: Int) {
        favoriteIds = if (playerId in favoriteIds) {
            favoriteIds.filter { id ->
                id != playerId
            }
        } else {
            favoriteIds + playerId
        }
    }

    NavHost(
        navController = navController,
        startDestination = Routes.Splash
    ) {
        composable(Routes.Splash) {
            SplashScreen(
                onFinish = {
                    navController.navigate(Routes.Intro) {
                        popUpTo(Routes.Splash) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable(Routes.Intro) {
            IntroScreen(
                onFinish = {
                    navController.navigate(Routes.Home) {
                        popUpTo(Routes.Intro) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable(Routes.Home) {
            HomeScreen(
                favoriteIds = favoriteIds,
                onItemClick = { playerId ->
                    navController.navigate("${Routes.Detail}/$playerId")
                }
            )
        }

        composable(
            route = "${Routes.Detail}/{playerId}",
            arguments = listOf(
                navArgument("playerId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val playerId = backStackEntry.arguments?.getInt("playerId") ?: 0

            DetailScreen(
                playerId = playerId,
                isFavorite = playerId in favoriteIds,
                onFavoriteClick = {
                    toggleFavorite(playerId)
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}