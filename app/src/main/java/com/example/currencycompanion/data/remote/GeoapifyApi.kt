


package com.example.currencycompanion.data.remote

import com.example.currencycompanion.data.model.GeocodingResponse
import com.example.currencycompanion.data.model.PlaceResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface GeoapifyApi {

    @GET("places")
    suspend fun getPlaces(
        @Query("categories") categories: String,
        @Query("filter") filter: String,
        @Query("limit") limit: Int,
        @Query("apiKey") apiKey: String
    ): PlaceResponse
    @GET("https://api.geoapify.com/v1/geocode/search")
    suspend fun searchDestination(
        @Query("text") destination: String,
        @Query("format") format: String = "json",
        @Query("apiKey") apiKey: String
    ): GeocodingResponse
}
