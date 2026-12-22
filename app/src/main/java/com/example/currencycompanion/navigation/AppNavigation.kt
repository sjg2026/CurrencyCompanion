

package com.example.currencycompanion.navigation

import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import com.example.currencycompanion.screens.*
import com.example.currencycompanion.viewmodel.*

@Composable
fun AppNavigation(
    tripViewModel: TripViewModel,
    placesViewModel: PlacesViewModel,
    currencyViewModel: CurrencyViewModel,
    expenseViewModel: ExpenseViewModel
) {
    val navController = rememberNavController()

    // Store the name entered on the Welcome Screen
    var userName by remember { mutableStateOf("") }

    NavHost(
        navController = navController,
        startDestination = "welcome"
    ) {

        // Welcome Screen
        composable("welcome") {
            WelcomeScreen(
                onContinue = { name ->
                    userName = name
                    navController.navigate("home") {
                        popUpTo("welcome") {
                            inclusive = true
                        }
                    }
                }
            )
        }

        // Home Screen
        composable("home") {
            HomeScreen(
                userName = userName,

                onCreateTripClick = {
                    navController.navigate("createTrip")
                },
                onMyTripsClick = {
                    navController.navigate("trips")
                },
                onDiscoverPlacesClick = {
                    navController.navigate("places")
                },
                onCurrencyClick = {
                    navController.navigate("currency")
                },
                onExpensesClick = {
                    navController.navigate("expenses")
                },
                onTravelHealthClick = {
                    navController.navigate("health")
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
                placesViewModel = placesViewModel,
                tripViewModel = tripViewModel
            )
        }

        composable("health") {
            TravelHealthScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable("currency") {
            CurrencyScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                currencyViewModel = currencyViewModel
            )
        }

        composable("expenses") {
            ExpenseScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                expenseViewModel = expenseViewModel,
                tripViewModel = tripViewModel
            )
        }
    }
}
