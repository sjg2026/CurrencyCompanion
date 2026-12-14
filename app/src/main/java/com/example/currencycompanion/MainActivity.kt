
package com.example.currencycompanion

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.example.currencycompanion.data.firebase.FirebaseManager
import com.example.currencycompanion.ui.theme.CurrencyCompanionTheme
import com.example.currencycompanion.viewmodel.CurrencyViewModel
import com.example.currencycompanion.viewmodel.PlacesViewModel
import kotlinx.coroutines.launch
import com.example.currencycompanion.data.model.Trip
import com.example.currencycompanion.viewmodel.TripViewModel

class MainActivity : ComponentActivity() {

    private lateinit var currencyViewModel: CurrencyViewModel
    private lateinit var placesViewModel: PlacesViewModel

    private lateinit var tripViewModel: TripViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        tripViewModel =
            ViewModelProvider(this)[TripViewModel::class.java]
        enableEdgeToEdge()

        // Initialize existing API ViewModels
        currencyViewModel =
            ViewModelProvider(this)[CurrencyViewModel::class.java]

        placesViewModel =
            ViewModelProvider(this)[PlacesViewModel::class.java]

        Log.d("GeoapifyTest", "PlacesViewModel initialized")

        // Test Firebase anonymous sign-in
        lifecycleScope.launch {
            try {
                // Sign in anonymously
                val userId = FirebaseManager.signInAnonymously()

                Log.d("FirestoreTest", "Firebase sign-in successful")

                // Create a sample trip
                val sampleTrip = Trip(
                    tripName = "Paris Vacation",
                    destination = "France",
                    startDate = "2027-05-10",
                    endDate = "2027-05-17",
                    budget = 2500.0,
                    budgetCurrency = "CAD"
                )

                // Save trip
                tripViewModel.saveTrip(userId, sampleTrip)

                // Retrieve trips after saving
                kotlinx.coroutines.delay(2000)
                tripViewModel.getTrips(userId)

            } catch (e: Exception) {
                Log.e("FirestoreTest", "Firestore test failed", e)
            }
        }

        setContent {
            CurrencyCompanionTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}
