

package com.example.currencycompanion.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.currencycompanion.data.model.Trip
import com.example.currencycompanion.viewmodel.TripViewModel

@Composable
fun CreateTripScreen(
    onBackClick: () -> Unit,
    tripViewModel: TripViewModel
) {
    var tripName by remember { mutableStateOf("") }
    var destination by remember { mutableStateOf("") }
    var startDate by remember { mutableStateOf("") }
    var endDate by remember { mutableStateOf("") }
    var budget by remember { mutableStateOf("") }
    var budgetCurrency by remember { mutableStateOf("CAD") }
    var validationMessage by remember { mutableStateOf("") }

    val uiState by tripViewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Create a Trip", fontSize = 28.sp)

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = tripName,
            onValueChange = { tripName = it },
            label = { Text("Trip Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = destination,
            onValueChange = { destination = it },
            label = { Text("Destination") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = startDate,
            onValueChange = { startDate = it },
            label = { Text("Start Date (YYYY-MM-DD)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = endDate,
            onValueChange = { endDate = it },
            label = { Text("End Date (YYYY-MM-DD)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = budget,
            onValueChange = { budget = it },
            label = { Text("Budget") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = budgetCurrency,
            onValueChange = { budgetCurrency = it.uppercase() },
            label = { Text("Budget Currency (e.g. CAD, USD, EUR)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        if (uiState.message.isNotEmpty()) {
            Text(uiState.message)
            Spacer(modifier = Modifier.height(12.dp))
        }
        if (validationMessage.isNotEmpty()) {
            Text(
                text = validationMessage,
                color = MaterialTheme.colorScheme.error
            )

            Spacer(modifier = Modifier.height(8.dp))
        }
        Button(
            onClick = {
                val budgetAmount = budget.toDoubleOrNull()

                validationMessage = when {
                    tripName.isBlank() -> "Please enter a trip name."
                    destination.isBlank() -> "Please enter a destination."
                    startDate.isBlank() -> "Please enter a start date."
                    endDate.isBlank() -> "Please enter an end date."
                    budgetAmount == null || budgetAmount <= 0 ->
                        "Please enter a valid budget."
                    budgetCurrency.isBlank() ->
                        "Please enter a currency."
                    else -> ""
                }

                if (validationMessage.isEmpty()) {
                    val trip = Trip(
                        tripName = tripName.trim(),
                        destination = destination.trim(),
                        startDate = startDate.trim(),
                        endDate = endDate.trim(),
                        budget = budgetAmount!!,
                        budgetCurrency = budgetCurrency.trim().uppercase()
                    )

                    tripViewModel.saveTrip(trip)
                }
            },
            enabled = !uiState.isLoading,
            modifier = Modifier.fillMaxWidth()
        )
        {
            Text(if (uiState.isLoading) "Saving..." else "Save Trip")

        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = onBackClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back to Home")
        }
    }
}
