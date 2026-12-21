
package com.example.currencycompanion.data.remote

import com.google.gson.JsonObject
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface HealthApi {

    // Fetch all countries supported by Vaxy
    @GET("travel.json")
    suspend fun getAvailableCountries(): Response<JsonObject>

    // Fetch health advice for a selected country
    @GET("travel/{country}.json")
    suspend fun getTravelHealth(
        @Path("country") country: String
    ): Response<JsonObject>
}
