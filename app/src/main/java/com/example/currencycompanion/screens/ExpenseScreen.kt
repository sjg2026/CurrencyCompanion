

package com.example.currencycompanion.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.currencycompanion.data.model.Expense
import com.example.currencycompanion.viewmodel.ExpenseViewModel
import com.example.currencycompanion.viewmodel.TripViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpenseScreen(
    onBackClick: () -> Unit,
    expenseViewModel: ExpenseViewModel,
    tripViewModel: TripViewModel
) {
    var title by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    var currency by remember { mutableStateOf("CAD") }
    var category by remember { mutableStateOf("Food") }

    var selectedTripId by remember { mutableStateOf("") }
    var selectedTripName by remember { mutableStateOf("") }
    var tripDropdownExpanded by remember { mutableStateOf(false) }

    var filterTripId by remember { mutableStateOf("") }
    var filterDropdownExpanded by remember { mutableStateOf(false) }

    val uiState by expenseViewModel.uiState.collectAsState()
    val tripState by tripViewModel.uiState.collectAsState()

    val filteredExpenses = if (filterTripId.isBlank()) {
        uiState.expenses
    } else {
        uiState.expenses.filter { expense ->
            expense.tripId == filterTripId
        }
    }

    LaunchedEffect(Unit) {
        expenseViewModel.getExpenses()
        tripViewModel.getTrips()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text(
            text = "Filter Expenses by Trip",
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        var showFilterDropdown by remember { mutableStateOf(false) }

        ExposedDropdownMenuBox(
            expanded = showFilterDropdown,
            onExpandedChange = {
                showFilterDropdown = !showFilterDropdown
            }
        ) {
            OutlinedTextField(
                value = if (filterTripId.isBlank()) {
                    "All Expenses"
                } else {
                    tripState.trips.find {
                        it.tripId == filterTripId
                    }?.tripName ?: "All Expenses"
                },
                onValueChange = {},
                readOnly = true,
                label = { Text("Choose trip filter") },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(
                        expanded = showFilterDropdown
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor(MenuAnchorType.PrimaryNotEditable)
            )

            ExposedDropdownMenu(
                expanded = showFilterDropdown,
                onDismissRequest = {
                    showFilterDropdown = false
                }
            ) {
                DropdownMenuItem(
                    text = { Text("All Expenses") },
                    onClick = {
                        filterTripId = ""
                        showFilterDropdown = false
                    }
                )

                tripState.trips.forEach { trip ->
                    DropdownMenuItem(
                        text = { Text(trip.tripName) },
                        onClick = {
                            filterTripId = trip.tripId
                            showFilterDropdown = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Saved Expenses",
            fontSize = 20.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Select Trip")

        ExposedDropdownMenuBox(
            expanded = tripDropdownExpanded,
            onExpandedChange = {
                tripDropdownExpanded = !tripDropdownExpanded
            }
        ) {
            OutlinedTextField(
                value = selectedTripName,
                onValueChange = {},
                readOnly = true,
                label = { Text("Choose a saved trip") },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(
                        expanded = tripDropdownExpanded
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor(
                        MenuAnchorType.PrimaryNotEditable
                    )
            )

            ExposedDropdownMenu(
                expanded = tripDropdownExpanded,
                onDismissRequest = {
                    tripDropdownExpanded = false
                }
            ) {
                tripState.trips.forEach { trip ->
                    DropdownMenuItem(
                        text = {
                            Text("${trip.tripName} - ${trip.destination}")
                        },
                        onClick = {
                            selectedTripId = trip.tripId
                            selectedTripName = trip.tripName
                            tripDropdownExpanded = false
                        }
                    )
                }
            }
        }

        if (tripState.trips.isEmpty()) {
            Text("No saved trips found. Please create a trip first.")
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Expense Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = amount,
            onValueChange = { amount = it },
            label = { Text("Amount") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = currency,
            onValueChange = { currency = it.uppercase() },
            label = { Text("Currency (e.g. CAD, INR, EUR)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = category,
            onValueChange = { category = it },
            label = {
                Text("Category (Food, Hotel, Transport...)")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val expenseAmount = amount.toDoubleOrNull()

                if (
                    selectedTripId.isNotBlank() &&
                    title.isNotBlank() &&
                    expenseAmount != null &&
                    expenseAmount > 0 &&
                    currency.trim().length == 3 &&
                    category.isNotBlank()
                ) {
                    val expense = Expense(
                        tripId = selectedTripId,
                        title = title.trim(),
                        amount = expenseAmount,
                        currency = currency.trim(),
                        category = category.trim(),
                        date = SimpleDateFormat(
                            "yyyy-MM-dd",
                            Locale.getDefault()
                        ).format(Date())
                    )

                    expenseViewModel.saveExpense(expense)

                    title = ""
                    amount = ""
                    category = "Food"
                }
            },
            enabled = !uiState.isLoading &&
                    selectedTripId.isNotBlank(),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Expense")
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (uiState.isLoading) {
            CircularProgressIndicator()
        }

        if (uiState.message.isNotEmpty()) {
            Text(uiState.message)
        }

        HorizontalDivider()

        Text(
            text = "Saved Expenses",
            fontSize = 20.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {

            items(filteredExpenses) { expense ->
                val expenseTrip = tripState.trips.find {
                    it.tripId == expense.tripId
                }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 5.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = expense.title,
                            fontSize = 18.sp
                        )

                        Text(
                            "${expense.amount} ${expense.currency}"
                        )

                        Text("Category: ${expense.category}")
                        Text("Date: ${expense.date}")

                        Text(
                            "Trip: ${expenseTrip?.tripName ?: "Unknown trip"}"
                        )
                    }
                }
            }
        }

        OutlinedButton(
            onClick = onBackClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back")
        }
    }
}
