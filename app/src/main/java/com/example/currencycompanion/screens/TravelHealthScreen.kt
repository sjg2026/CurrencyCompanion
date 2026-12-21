

package com.example.currencycompanion.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.currencycompanion.viewmodel.TravelHealthViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TravelHealthScreen(
    onBackClick: () -> Unit,
    travelHealthViewModel: TravelHealthViewModel = viewModel()
) {
    val uiState by travelHealthViewModel.uiState.collectAsState()

    var expanded by remember { mutableStateOf(false) }

    // Load available countries when this screen opens
    LaunchedEffect(Unit) {
        travelHealthViewModel.loadCountries()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            "Travel Health Information",
            style = MaterialTheme.typography.headlineSmall
        )

        Text(
            "Select your destination to check available travel health advice.",
            style = MaterialTheme.typography.bodyMedium
        )

        // Country dropdown
        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {
            OutlinedTextField(
                value = uiState.selectedCountry?.name ?: "",
                onValueChange = {},
                readOnly = true,
                label = { Text("Destination country") },
                placeholder = { Text("Select a country") },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(
                        expanded = expanded
                    )
                },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                uiState.countries.forEach { country ->
                    DropdownMenuItem(
                        text = { Text(country.name) },
                        onClick = {
                            travelHealthViewModel.selectCountry(country)
                            expanded = false
                        }
                    )
                }
            }
        }

        // Country loading indicator
        if (uiState.isLoadingCountries) {
            CircularProgressIndicator()
            Text("Loading available countries...")
        }

        if (!uiState.isLoadingCountries &&
            uiState.countries.isEmpty()
        ) {
            Text(
                "No countries could be loaded. Please try again.",
                color = MaterialTheme.colorScheme.error
            )

            OutlinedButton(
                onClick = { travelHealthViewModel.loadCountries() }
            ) {
                Text("Retry")
            }
        }

        Button(
            onClick = {
                travelHealthViewModel.getTravelHealth()
            },
            enabled = uiState.selectedCountry != null &&
                    !uiState.isLoadingHealth,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Get Health Information")
        }

        // Health information loading indicator
        if (uiState.isLoadingHealth) {
            CircularProgressIndicator()
            Text("Loading travel health information...")
        }

        // Error message
        uiState.errorMessage?.let { error ->
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error
            )
        }

        // Display health information
        uiState.health?.let { health ->
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        "Travel Advice",
                        style = MaterialTheme.typography.titleLarge
                    )

                    Text(
                        "Country: ${uiState.selectedCountry?.name ?: "Not available"}"
                    )

                    Text(
                        "Language: ${health.inLanguage ?: "Not available"}"
                    )

                    Text(
                        "Last updated: ${health.lastUpdated ?: "Not available"}"
                    )

                    HorizontalDivider()

                    Text(
                        text = health.data?.toString()
                            ?.replace("{", "")
                            ?.replace("}", "")
                            ?.replace(",", "\n")
                            ?.replace("\"", "")
                            ?: "No travel health information available.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            Text(
                text = "This information is for travel preparation only. " +
                        "Consult a qualified travel health professional for personal advice.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.secondary
            )
        }

        OutlinedButton(
            onClick = onBackClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back")
        }
    }
}
