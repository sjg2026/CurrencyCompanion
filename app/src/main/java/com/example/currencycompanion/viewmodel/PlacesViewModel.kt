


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

    // The categories we want to search
    private val categories =
        "tourism.attraction,entertainment.museum,leisure.park"

    // The geographic rectangle tested in Geoapify
    private val filter =
        "rect:10.716463143326969,48.755151258420966,10.835314015356737,48.680903341613316"

    private val limit = 20

    init {
        getPlaces()
    }

    fun getPlaces() {

        viewModelScope.launch {

            try {
                _isLoading.value = true
                _errorMessage.value = null

                Log.e("GeoapifyTest", "NEW CODE TEST - VERSION 2")

                Log.d("GeoapifyTest", "STEP 2: Before endpoint")

                val endpoint = "https://api.geoapify.com/v2/places"

                Log.d("GeoapifyTest", "STEP 3: Endpoint created")
                Log.d("GeoapifyTest", "Endpoint: $endpoint")

                Log.d("GeoapifyTest", "STEP 4: Before repository call")
                Log.d("GeoapifyTest", "Categories: $categories")
                Log.d("GeoapifyTest", "Limit: $limit")

                Log.d(
                    "GeoapifyTest",
                    "API key available: ${BuildConfig.GEOAPIFY_API_KEY.isNotBlank()}"
                )
                val result = repository.getPlaces(
                    categories = categories,
                    filter = filter,
                    limit = limit,
                    apiKey = BuildConfig.GEOAPIFY_API_KEY
                )

                _places.value = result

                Log.d("GeoapifyTest", "Places API request successful")
                Log.d(
                    "GeoapifyTest",
                    "Total places received: ${result.features.size}"
                )

                result.features.forEach { place ->

                    Log.d(
                        "GeoapifyTest",
                        "Place: ${place.properties.name ?: "Name unavailable"}"
                    )

                    Log.d(
                        "GeoapifyTest",
                        "Address: ${place.properties.formatted}"
                    )

                    Log.d(
                        "GeoapifyTest",
                        "Categories: ${place.properties.categories}"
                    )
                }

            } catch (e: IOException) {

                _errorMessage.value =
                    "Please check your internet connection."

                Log.e("GeoapifyTest", "Network error", e)

            } catch (e: HttpException) {

                _errorMessage.value = "API error: ${e.code()}"

                Log.e("GeoapifyTest", "API error: ${e.code()}", e)

            } catch (e: Exception) {

                _errorMessage.value = "Something went wrong."

                Log.e("GeoapifyTest", "Unexpected error", e)

            } finally {

                _isLoading.value = false
            }
        }
    }
}
