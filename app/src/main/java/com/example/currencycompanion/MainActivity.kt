

package com.example.currencycompanion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import com.example.currencycompanion.navigation.AppNavigation
import com.example.currencycompanion.ui.theme.CurrencyCompanionTheme
import com.example.currencycompanion.viewmodel.CurrencyViewModel
import com.example.currencycompanion.viewmodel.PlacesViewModel
import com.example.currencycompanion.viewmodel.TripViewModel
import com.example.currencycompanion.viewmodel.ExpenseViewModel


class MainActivity : ComponentActivity() {

    private lateinit var currencyViewModel: CurrencyViewModel
    private lateinit var placesViewModel: PlacesViewModel
    private lateinit var tripViewModel: TripViewModel

    private lateinit var expenseViewModel: ExpenseViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        currencyViewModel =
            ViewModelProvider(this)[CurrencyViewModel::class.java]

        placesViewModel =
            ViewModelProvider(this)[PlacesViewModel::class.java]

        tripViewModel =
            ViewModelProvider(this)[TripViewModel::class.java]

        expenseViewModel =
            ViewModelProvider(this)[ExpenseViewModel::class.java]

        setContent {
            CurrencyCompanionTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    Box(
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        AppNavigation(
                            tripViewModel = tripViewModel,
                            placesViewModel = placesViewModel,
                            currencyViewModel = currencyViewModel,
                            expenseViewModel = expenseViewModel
                        )
                    }
                }
            }
        }
    }
}
