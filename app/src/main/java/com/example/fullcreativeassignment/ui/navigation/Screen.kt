package com.example.fullcreativeassignment.ui.navigation

sealed class Screen(val route: String) {
    object HomeScreen : Screen("homeScreen")
    object SlotScreen: Screen("slotsScreen")
    object CustomerDetailsScreen: Screen("customerDetailsScreen/{slotId}/{time}") {
        fun createRoute(slotId: String, time: String) = "customerDetailsScreen/$slotId/$time"
    }
}