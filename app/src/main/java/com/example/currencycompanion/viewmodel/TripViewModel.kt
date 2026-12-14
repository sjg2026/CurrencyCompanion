

package com.example.currencycompanion.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.currencycompanion.data.firebase.FirebaseManager
import com.example.currencycompanion.data.model.Trip
import com.example.currencycompanion.data.repository.TravelRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class TripUiState(
    val isLoading: Boolean = false,
    val message: String = "",
    val trips: List<Trip> = emptyList()
)

class TripViewModel : ViewModel() {

    private val repository = TravelRepository()

    private val _uiState = MutableStateFlow(TripUiState())
    val uiState: StateFlow<TripUiState> = _uiState.asStateFlow()

    // Save a trip to Firestore
    fun saveTrip(trip: Trip) {
        viewModelScope.launch {
            _uiState.value = TripUiState(isLoading = true)

            try {
                val userId = FirebaseManager.signInAnonymously()

                val tripId = repository.saveTrip(userId, trip)

                Log.d("FirestoreTest", "Trip saved successfully: $tripId")

                _uiState.value = TripUiState(
                    message = "Trip saved successfully!"
                )

            } catch (e: Exception) {
                Log.e("FirestoreTest", "Error saving trip", e)

                _uiState.value = TripUiState(
                    message = "Error saving trip: ${e.localizedMessage}"
                )
            }
        }
    }

    // Retrieve trips from Firestore
    fun getTrips() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)

            try {
                val userId = FirebaseManager.signInAnonymously()
                val trips = repository.getTrips(userId)

                Log.d("FirestoreTest", "Retrieved ${trips.size} trips")

                _uiState.value = TripUiState(
                    trips = trips,
                    message = "Trips loaded successfully!"
                )

            } catch (e: Exception) {
                Log.e("FirestoreTest", "Error retrieving trips", e)

                _uiState.value = TripUiState(
                    message = "Error loading trips: ${e.localizedMessage}"
                )
            }
        }
    }
}
