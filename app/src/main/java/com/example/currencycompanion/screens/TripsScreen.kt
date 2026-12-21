

package com.example.currencycompanion.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.currencycompanion.viewmodel.TripViewModel

@Composable
fun TripsScreen(
    onBackClick: () -> Unit,
    tripViewModel: TripViewModel
) {
    val uiState by tripViewModel.uiState.collectAsState()

    // Load saved trips when this screen opens
    LaunchedEffect(Unit) {
        tripViewModel.getTrips()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Text(
            text = "My Trips",
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        when {
            uiState.isLoading -> {
                CircularProgressIndicator()
                Text("Loading your trips...")
            }

            uiState.message.startsWith("Error") -> {
                Text(
                    text = uiState.message,
                    color = MaterialTheme.colorScheme.error
                )
            }

            uiState.trips.isEmpty() -> {
                Text("No saved trips yet. Create your first trip!")
            }

            else -> {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(uiState.trips) { trip ->
                        Card(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp)
                            ) {
                                Text(
                                    text = trip.tripName,
                                    fontSize = 20.sp
                                )

                                Text("Destination: ${trip.destination}")
                                Text("Start Date: ${trip.startDate}")
                                Text("End Date: ${trip.endDate}")
                                Text(
                                    "Budget: ${trip.budget} ${trip.budgetCurrency}"
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = onBackClick) {
            Text("Back to Home")
        }
    }
}
