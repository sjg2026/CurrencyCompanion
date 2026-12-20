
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
import com.example.currencycompanion.screens.CurrencyScreen
import com.example.currencycompanion.viewmodel.CurrencyViewModel
import com.example.currencycompanion.screens.ExpenseScreen
import com.example.currencycompanion.viewmodel.ExpenseViewModel


@Composable
    fun AppNavigation(tripViewModel: TripViewModel,
                      placesViewModel: PlacesViewModel,
                      currencyViewModel: CurrencyViewModel,
                      expenseViewModel: ExpenseViewModel
    ) {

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
                },
                onCurrencyClick = {
                    navController.navigate("currency")
                },
                onExpensesClick = {
                    navController.navigate("expenses")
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
            // Travel Health screen will go here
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
