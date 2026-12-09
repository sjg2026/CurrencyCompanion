package com.example.currencycompanion.data.repository

import com.example.currencycompanion.data.model.PlaceResponse
import com.example.currencycompanion.data.remote.GeoapifyApi

class PlacesRepository(
    private val api: GeoapifyApi
) {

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