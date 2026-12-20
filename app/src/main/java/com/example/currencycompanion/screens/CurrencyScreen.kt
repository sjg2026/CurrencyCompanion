

package com.example.currencycompanion.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.currencycompanion.viewmodel.CurrencyViewModel

@Composable
fun CurrencyScreen(
    onBackClick: () -> Unit,
    currencyViewModel: CurrencyViewModel
) {
    var amount by remember { mutableStateOf("100") }
    var baseCurrency by remember { mutableStateOf("CAD") }
    var targetCurrency by remember { mutableStateOf("EUR") }

    var validationMessage by remember { mutableStateOf("") }

    val exchangeRate by currencyViewModel.exchangeRate.collectAsState()
    val isLoading by currencyViewModel.isLoading.collectAsState()
    val errorMessage by currencyViewModel.errorMessage.collectAsState()

    val enteredAmount = amount.toDoubleOrNull()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Text(
            text = "Currency Converter",
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = amount,
            onValueChange = { amount = it },
            label = { Text("Amount") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = baseCurrency,
            onValueChange = { baseCurrency = it.uppercase() },
            label = { Text("From currency (e.g. CAD)") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = targetCurrency,
            onValueChange = { targetCurrency = it.uppercase() },
            label = { Text("To currency (e.g. EUR)") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                validationMessage = ""

                when {
                    enteredAmount == null || enteredAmount <= 0 -> {
                        validationMessage = "Enter a valid amount greater than zero."
                    }
                    baseCurrency.trim().length != 3 ||
                            targetCurrency.trim().length != 3 -> {
                        validationMessage = "Enter valid three-letter currency codes."
                    }
                    else -> {
                        currencyViewModel.getExchangeRate(
                            baseCurrency.trim(),
                            targetCurrency.trim()
                        )
                    }
                }
            },
            enabled = !isLoading,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (isLoading) "Converting..." else "Convert")
        }

        Spacer(modifier = Modifier.height(20.dp))

        if (validationMessage.isNotEmpty()) {
            Text(
                text = validationMessage,
                color = MaterialTheme.colorScheme.error
            )
        }

        if (isLoading) {
            CircularProgressIndicator()
            Text("Getting exchange rate...")
        }

        if (errorMessage != null) {
            Text(
                text = errorMessage ?: "",
                color = MaterialTheme.colorScheme.error
            )
        }

        exchangeRate?.let { rate ->
            if (enteredAmount != null && enteredAmount > 0) {
                val convertedAmount = enteredAmount * rate.rate

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {
                        Text(
                            text = "Converted Amount",
                            fontSize = 20.sp
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "%.2f %s".format(
                                convertedAmount,
                                rate.quote
                            ),
                            fontSize = 28.sp,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "Exchange Rate",
                            fontSize = 18.sp
                        )

                        Text(
                            text = "1 ${rate.base} = ${rate.rate} ${rate.quote}"
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text("Date: ${rate.date}")
                    }
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        OutlinedButton(
            onClick = onBackClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back")
        }
    }
}
