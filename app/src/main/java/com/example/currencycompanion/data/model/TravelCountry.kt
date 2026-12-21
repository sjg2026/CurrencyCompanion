
package com.example.currencycompanion.data.model

data class TravelCountry(
    val slug: String,
    val name: String,
    val iso: String?,
    val iso3: String?,
    val lastCrawled: String?,
    val region: String?
)

data class TravelCountriesResponse(
    val schemaVersion: Int?,
    val inLanguage: String?,
    val lastUpdated: String?,
    val data: TravelCountriesData?
)

data class TravelCountriesData(
    val countries: List<TravelCountry>?
)