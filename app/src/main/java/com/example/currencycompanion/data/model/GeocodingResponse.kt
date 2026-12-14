
package com.example.currencycompanion.data.model

data class GeocodingResponse(
    val results: List<GeocodingResult>
)

data class GeocodingResult(
    val lat: Double,
    val lon: Double,
    val formatted: String?
)