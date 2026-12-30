package com.example.myprojectscreens.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myprojectscreens.screens.HomeScreen
import com.example.myprojectscreens.screens.PracticeComposeScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(
                onProjectClick = { route ->
                    if (navController.graph.findNode(route) != null) {
                        navController.navigate(route)
                    }
                }
            )}
            composable("practice") {
                PracticeComposeScreen(
                    onBack = {
                        navController.popBackStack()
                    }
                )
            }

        }
    }
