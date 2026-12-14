
package com.example.currencycompanion.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.currencycompanion.viewmodel.PlacesViewModel

@Composable
fun PlacesScreen(
    onBackClick: () -> Unit,
    placesViewModel: PlacesViewModel
) {
    var destination by remember { mutableStateOf("") }

    val places by placesViewModel.places.collectAsState()
    val isLoading by placesViewModel.isLoading.collectAsState()
    val errorMessage by placesViewModel.errorMessage.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Text(
            text = "Discover Places",
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = destination,
            onValueChange = { destination = it },
            label = { Text("Enter a destination (e.g. Paris)") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                placesViewModel.getPlaces(destination.trim())
            },
            enabled = !isLoading,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (isLoading) "Searching..." else "Search Places")
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (isLoading) {
            CircularProgressIndicator()
            Text("Finding places near $destination...")
        }

        if (errorMessage != null) {
            Text(
                text = errorMessage ?: "",
                color = MaterialTheme.colorScheme.error
            )
        }

        if (places != null) {
            val features = places!!.features

            if (features.isEmpty()) {
                Text("No attractions found near $destination.")
            } else {
                Text(
                    text = "Places near $destination",
                    fontSize = 20.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(features) { place ->
                        Card(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp)
                            ) {
                                Text(
                                    text = place.properties.name
                                        ?: "Unnamed place",
                                    fontSize = 18.sp
                                )

                                Spacer(modifier = Modifier.height(4.dp))

                                Text(
                                    text = place.properties.formatted
                                        ?: "Address unavailable"
                                )

                                Text(
                                    text = "Country: ${
                                        place.properties.country ?: "Unknown"
                                    }"
                                )

                                Text(
                                    text = "Categories: ${
                                        place.properties.categories
                                            ?.joinToString(", ") ?: "Not available"
                                    }"
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedButton(
            onClick = onBackClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back")
        }
    }
}
