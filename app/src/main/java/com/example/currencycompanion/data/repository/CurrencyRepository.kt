


package com.example.currencycompanion.data.repository

import com.example.currencycompanion.data.model.ExchangeRate
import com.example.currencycompanion.data.remote.CurrencyApi

class CurrencyRepository(
    private val api: CurrencyApi
) {

    suspend fun getExchangeRate(
        base: String,
        quote: String
    ): ExchangeRate {
        return api.getExchangeRate(base, quote)
    }
}
