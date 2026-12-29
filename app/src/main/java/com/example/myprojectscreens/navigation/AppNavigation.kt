
package com.example.myprojectscreens.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myprojectscreens.screens.HomeScreen
import com.example.myprojectscreens.screens.LemonadeScreen
import com.example.myprojectscreens.screens.DiceRollerScreen
import com.example.myprojectscreens.screens.ProductsScreen
import com.example.myprojectscreens.screens.TaskManagerScreen
import com.example.myprojectscreens.screens.ComposeQuadrantScreen
import com.example.myprojectscreens.screens.PracticeComposeScreen


@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            HomeScreen(
                onProjectClick = { route ->
                    navController.navigate(route)
                }
            )
        }

        composable("lemonade") {
            LemonadeScreen(
                onBack = {
                    navController.popBackStack()
                }

            )
        }
        composable("dice") {
            DiceRollerScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
        composable("products") {
            ProductsScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable("taskmanager") {
            TaskManagerScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
        composable("quadrant") {
            ComposeQuadrantScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
        composable("practice") {
            PracticeComposeScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }}