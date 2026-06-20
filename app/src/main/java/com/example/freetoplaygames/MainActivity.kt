package com.example.freetoplaygames

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()

            NavHost(navController = navController, startDestination = "GamesList") {

                composable("GamesList") {
                    GamesListScreen(
                        onGameClicked = { gameId ->
                            navController.navigate("GameDetails/$gameId")
                        }
                    )
                }

                composable(
                    route = "GameDetails/{gameId}",
                    arguments = listOf(navArgument("gameId") { type = NavType.IntType })
                ) { backStackEntry ->
                    val gameId = backStackEntry.arguments?.getInt("gameId") ?: 0
                    GameDetailsScreen(gameId = gameId)
                }
            }
        }
    }
}