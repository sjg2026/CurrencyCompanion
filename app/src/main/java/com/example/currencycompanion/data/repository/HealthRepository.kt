

package com.example.currencycompanion.data.repository

import com.example.currencycompanion.data.model.TravelCountry
import com.example.currencycompanion.data.model.TravelHealth
import com.example.currencycompanion.data.remote.HealthRetrofitInstance

class HealthRepository {

    // Fetch the countries supported by Vaxy
    suspend fun getAvailableCountries(): Result<List<TravelCountry>> {
        return try {
            val response =
                HealthRetrofitInstance.api.getAvailableCountries()

            if (response.isSuccessful) {
                val json = response.body()

                val countriesJson = json
                    ?.getAsJsonObject("data")
                    ?.getAsJsonArray("countries")

                val countries = countriesJson?.map { item ->
                    val country = item.asJsonObject

                    TravelCountry(
                        slug = country.get("slug").asString,
                        name = country.get("name").asString,
                        iso = country.get("iso")?.let {
                            if (it.isJsonNull) null else it.asString
                        },
                        iso3 = country.get("iso3")?.let {
                            if (it.isJsonNull) null else it.asString
                        },
                        lastCrawled = country.get("lastCrawled")?.let {
                            if (it.isJsonNull) null else it.asString
                        },
                        region = country.get("region")?.let {
                            if (it.isJsonNull) null else it.asString
                        }
                    )
                } ?: emptyList()

                Result.success(countries)
            } else {
                Result.failure(
                    Exception("Unable to load countries: ${response.code()}")
                )
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // Fetch health information using the actual Vaxy country slug
    suspend fun getTravelHealth(countrySlug: String): Result<TravelHealth> {
        return try {
            val response =
                HealthRetrofitInstance.api.getTravelHealth(countrySlug)

            if (response.isSuccessful) {
                val json = response.body()

                if (json != null) {
                    val health = TravelHealth(
                        schemaVersion = json.get("schemaVersion")
                            ?.takeIf { it.isJsonPrimitive }
                            ?.asInt,
                        inLanguage = json.get("inLanguage")
                            ?.takeIf { it.isJsonPrimitive }
                            ?.asString,
                        lastUpdated = json.get("lastUpdated")
                            ?.takeIf { it.isJsonPrimitive }
                            ?.asString,
                        data = json.getAsJsonObject("data")
                    )

                    Result.success(health)
                } else {
                    Result.failure(Exception("No health information found."))
                }
            } else {
                Result.failure(
                    Exception("Health information is unavailable for this country.")
                )
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
