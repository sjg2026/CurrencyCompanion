package com.example.currencycompanion.viewmodel


import retrofit2.HttpException
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.currencycompanion.data.model.ExchangeRate
import com.example.currencycompanion.data.remote.RetrofitInstance
import com.example.currencycompanion.data.repository.CurrencyRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.IOException

class CurrencyViewModel : ViewModel(){

    private val repository = CurrencyRepository(RetrofitInstance.api)

    private val _exchangeRate = MutableStateFlow<ExchangeRate?>(null)
     val exchangeRate: StateFlow<ExchangeRate?> = _exchangeRate.asStateFlow()
    private val _isLoading = MutableStateFlow(false)

    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    init{
        getExchangeRate("CAD","EUR")
    }
    fun getExchangeRate(base: String, quote: String){
        viewModelScope.launch {
            try{
                 _isLoading.value = true
                _errorMessage.value = null
                Log.d("CurrencyTest", "API request started")
                Log.d(
                    "CurrencyTest",
                    "Endpoint: https://api.frankfurter.dev/v2/rate/$base/$quote"
                )

                val result =
                    repository.getExchangeRate(base, quote)

                _exchangeRate.value = result

                Log.d("CurrencyTest", "API request successful")
                Log.d("CurrencyTest", "Date: ${result.date}")
                Log.d("CurrencyTest", "Base: ${result.base}")
                Log.d("CurrencyTest", "Quote: ${result.quote}")
                Log.d("CurrencyTest", "Rate: ${result.rate}")

            } catch (e: IOException) {

                _errorMessage.value = "Please check your internet connection."
                Log.e("CurrencyTest", "Network error", e)

            } catch (e: HttpException) {

                _errorMessage.value = "API error: ${e.code()}"
                Log.e("CurrencyTest", "API error: ${e.code()}", e)

            } catch (e: Exception) {

                _errorMessage.value = "Something went wrong."
                Log.e("CurrencyTest", "Unexpected error", e)

            } finally {
                _isLoading.value = false
            }
        }
    }

}