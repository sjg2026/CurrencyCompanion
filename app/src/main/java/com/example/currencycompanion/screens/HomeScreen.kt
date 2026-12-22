

package com.example.currencycompanion.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen(
    userName: String,
    onCreateTripClick: () -> Unit,
    onMyTripsClick: () -> Unit,
    onDiscoverPlacesClick: () -> Unit,
    onCurrencyClick: () -> Unit,
    onExpensesClick: () -> Unit,
    onTravelHealthClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "✈️ CurrencyCompanion",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Plan your trip. Manage your money. Travel with confidence.",
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Hello, $userName! 👋",
            fontSize = 22.sp,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = onCreateTripClick) {
            Text("Create a Trip")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = onMyTripsClick) {
            Text("My Trips")
        }

        Button(onClick = onDiscoverPlacesClick) {
            Text("Discover Places")
        }

        Button(onClick = onCurrencyClick) {
            Text("Currency Converter")
        }

        Button(onClick = onExpensesClick) {
            Text("Expense Tracker")
        }

        Button(onClick = onTravelHealthClick) {
            Text("Travel Health")
        }
    }
}
