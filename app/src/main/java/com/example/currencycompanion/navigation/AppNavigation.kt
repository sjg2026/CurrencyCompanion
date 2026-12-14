
package com.example.currencycompanion.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.currencycompanion.screens.HomeScreen
import com.example.currencycompanion.screens.TripsScreen
import com.example.currencycompanion.screens.CreateTripScreen
import com.example.currencycompanion.viewmodel.TripViewModel
import com.example.currencycompanion.screens.PlacesScreen
import com.example.currencycompanion.viewmodel.PlacesViewModel


@Composable
    fun AppNavigation(tripViewModel: TripViewModel,
                      placesViewModel: PlacesViewModel) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {

        composable("home") {
            HomeScreen(
                onCreateTripClick = {
                    navController.navigate("createTrip")
                },
                onMyTripsClick = {
                    navController.navigate("trips")
                },
                onDiscoverPlacesClick = {
                    navController.navigate("places")
                }
            )
        }

        composable("createTrip") {
            CreateTripScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                tripViewModel = tripViewModel
            )
        }

        composable("trips") {
            TripsScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                tripViewModel = tripViewModel
            )
        }

        composable("places") {
            PlacesScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                placesViewModel = placesViewModel
            )
        }
        composable("health") {
            // Travel Health screen will go here
        }

        composable("currency") {
            // Currency Converter screen will go here
        }

        composable("expenses") {
            // Expense Tracker screen will go here
        }
    }
}
