package com.example.currencycompanion.data.repository

import com.example.currencycompanion.data.model.GeocodingResponse
import com.example.currencycompanion.data.model.PlaceResponse
import com.example.currencycompanion.data.remote.GeoapifyApi

class PlacesRepository(
    private val api: GeoapifyApi
) {

    suspend fun searchDestination(
        destination: String,
        apiKey: String
    ): GeocodingResponse {
        return api.searchDestination(
            destination = destination,
            apiKey = apiKey
        )
    }

    suspend fun getPlaces(
        categories: String,
        filter: String,
        limit: Int,
        apiKey: String
    ): PlaceResponse {
        return api.getPlaces(
            categories = categories,
            filter = filter,
            limit = limit,
            apiKey = apiKey
        )
    }
}