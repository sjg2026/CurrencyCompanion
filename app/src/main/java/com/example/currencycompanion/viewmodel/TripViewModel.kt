
package com.example.currencycompanion.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.currencycompanion.data.model.Trip
import com.example.currencycompanion.data.repository.TravelRepository
import kotlinx.coroutines.launch

class TripViewModel : ViewModel() {

    private val repository = TravelRepository()

    // Save a trip to Firestore
    fun saveTrip(userId: String, trip: Trip) {
        viewModelScope.launch {
            try {
                Log.d("FirestoreTest", "Starting trip save...")

                val tripId = repository.saveTrip(userId, trip)

                Log.d("FirestoreTest", "Trip saved successfully!")
                Log.d("FirestoreTest", "Trip ID: $tripId")

            } catch (e: Exception) {
                Log.e("FirestoreTest", "Error saving trip", e)
            }
        }
    }

    // Retrieve trips from Firestore
    fun getTrips(userId: String) {
        viewModelScope.launch {
            try {
                Log.d("FirestoreTest", "Starting trip retrieval...")

                val trips = repository.getTrips(userId)

                Log.d("FirestoreTest", "Trips retrieved successfully!")
                Log.d("FirestoreTest", "Total trips: ${trips.size}")

                trips.forEach { trip ->
                    Log.d("FirestoreTest", "Trip name: ${trip.tripName}")
                    Log.d("FirestoreTest", "Destination: ${trip.destination}")
                    Log.d("FirestoreTest", "Budget: ${trip.budget} ${trip.budgetCurrency}")
                }

            } catch (e: Exception) {
                Log.e("FirestoreTest", "Error retrieving trips", e)
            }
        }
    }
}
