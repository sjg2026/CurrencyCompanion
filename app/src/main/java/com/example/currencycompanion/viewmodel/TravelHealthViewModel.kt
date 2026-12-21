

package com.example.currencycompanion.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.currencycompanion.data.model.TravelCountry
import com.example.currencycompanion.data.model.TravelHealth
import com.example.currencycompanion.data.repository.HealthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class TravelHealthUiState(
    val isLoadingCountries: Boolean = false,
    val countries: List<TravelCountry> = emptyList(),
    val selectedCountry: TravelCountry? = null,
    val isLoadingHealth: Boolean = false,
    val health: TravelHealth? = null,
    val errorMessage: String? = null
)

class TravelHealthViewModel : ViewModel() {

    private val repository = HealthRepository()

    private val _uiState = MutableStateFlow(TravelHealthUiState())
    val uiState: StateFlow<TravelHealthUiState> =
        _uiState.asStateFlow()

    // Load countries from Vaxy
    fun loadCountries() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoadingCountries = true,
                errorMessage = null
            )

            val result = repository.getAvailableCountries()

            result.onSuccess { countries ->
                _uiState.value = _uiState.value.copy(
                    isLoadingCountries = false,
                    countries = countries
                )
            }

            result.onFailure { error ->
                _uiState.value = _uiState.value.copy(
                    isLoadingCountries = false,
                    errorMessage = error.message
                        ?: "Unable to load available countries."
                )
            }
        }
    }

    // Save the selected country
    fun selectCountry(country: TravelCountry) {
        _uiState.value = _uiState.value.copy(
            selectedCountry = country,
            health = null,
            errorMessage = null
        )
    }

    // Fetch health information using the actual country slug
    fun getTravelHealth() {
        val country = _uiState.value.selectedCountry

        if (country == null) {
            _uiState.value = _uiState.value.copy(
                errorMessage = "Please select a destination country."
            )
            return
        }

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoadingHealth = true,
                health = null,
                errorMessage = null
            )

            val result = repository.getTravelHealth(country.slug)

            result.onSuccess { health ->
                _uiState.value = _uiState.value.copy(
                    isLoadingHealth = false,
                    health = health
                )
            }

            result.onFailure { error ->
                _uiState.value = _uiState.value.copy(
                    isLoadingHealth = false,
                    errorMessage = error.message
                        ?: "Travel health information is unavailable for this country."
                )
            }
        }
    }
}
