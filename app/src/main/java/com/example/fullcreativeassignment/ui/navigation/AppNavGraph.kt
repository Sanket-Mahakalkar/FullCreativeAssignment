package com.example.fullcreativeassignment.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.fullcreativeassignment.ui.CustomerDetailScreen
import com.example.fullcreativeassignment.ui.HomeScreen
import com.example.fullcreativeassignment.ui.SlotScreen


@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(
        navController,
        startDestination = Screen.HomeScreen.route
    ) {
        composable(Screen.HomeScreen.route) {
            HomeScreen(
                onBookClick = {navController.navigate(Screen.SlotScreen.route)}
            )
        }
        composable(Screen.SlotScreen.route) {
            SlotScreen { slot ->
                navController.navigate(
                    Screen.CustomerDetailsScreen.createRoute(
                        slot.slotId,
                        "${slot.startTime}-${slot.endTime}"
                    )
                )
            }
        }

        composable(
            Screen.CustomerDetailsScreen.route,
            arguments = listOf(
                navArgument("slotId") { type = NavType.StringType },
                navArgument("time") { type = NavType.StringType }
            )
        ) {
            CustomerDetailScreen(
                slotId = it.arguments?.getString("slotId")!!,
                time = it.arguments?.getString("time") ?: "-"
            )
        }
    }
}