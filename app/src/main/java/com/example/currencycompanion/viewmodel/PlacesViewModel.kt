

package com.example.currencycompanion.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.currencycompanion.BuildConfig
import com.example.currencycompanion.data.model.PlaceResponse
import com.example.currencycompanion.data.remote.GeoapifyRetrofitInstance
import com.example.currencycompanion.data.repository.PlacesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

class PlacesViewModel : ViewModel() {

    private val repository =
        PlacesRepository(GeoapifyRetrofitInstance.api)

    private val _places = MutableStateFlow<PlaceResponse?>(null)
    val places: StateFlow<PlaceResponse?> = _places.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    private val categories =
        "tourism.attraction,entertainment.museum,leisure.park"

    private val limit = 20

    // Search within 5 km of the destination
    private val radius = 5000

    fun getPlaces(destination: String) {

        viewModelScope.launch {
            try {
                _isLoading.value = true
                _errorMessage.value = null
                _places.value = null

                if (destination.isBlank()) {
                    _errorMessage.value = "Please enter a destination."
                    return@launch
                }

                Log.d("GeoapifyTest", "Searching for: $destination")

                // Step 1: Find destination coordinates
                val geocodingResult = repository
                    .searchDestination(
                        destination = destination,
                        apiKey = BuildConfig.GEOAPIFY_API_KEY
                    )
                    .results
                    .firstOrNull()

                if (geocodingResult == null) {
                    _errorMessage.value =
                        "Destination not found. Please try another city."
                    return@launch
                }

                val latitude = geocodingResult.lat
                val longitude = geocodingResult.lon

                Log.d("GeoapifyTest", "Latitude: $latitude")
                Log.d("GeoapifyTest", "Longitude: $longitude")

                // Step 2: Create a 5 km search area
                val filter =
                    "circle:$longitude,$latitude,$radius"

                // Step 3: Find nearby attractions
                val result = repository.getPlaces(
                    categories = categories,
                    filter = filter,
                    limit = limit,
                    apiKey = BuildConfig.GEOAPIFY_API_KEY
                )

                _places.value = result

                Log.d(
                    "GeoapifyTest",
                    "Places received: ${result.features.size}"
                )

            } catch (e: IOException) {
                _errorMessage.value =
                    "Please check your internet connection."
                Log.e("GeoapifyTest", "Network error", e)

            } catch (e: HttpException) {
                _errorMessage.value = "API error: ${e.code()}"
                Log.e("GeoapifyTest", "API error", e)

            } catch (e: Exception) {
                _errorMessage.value = "Something went wrong."
                Log.e("GeoapifyTest", "Unexpected error", e)

            } finally {
                _isLoading.value = false
            }
        }
    }
}
