package com.example.currencycompanion.data.remote

import com.example.currencycompanion.data.model.ExchangeRate
import retrofit2.http.GET
import retrofit2.http.Path

interface CurrencyApi {

    @GET("rate/{base}/{quote}")
    suspend fun getExchangeRate(
        @Path("base") base: String,
        @Path("quote") quote: String
    ): ExchangeRate
}
