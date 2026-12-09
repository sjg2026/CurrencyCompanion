


package com.example.currencycompanion.data.model

import com.google.gson.annotations.SerializedName

data class PlaceProperties(
    val name: String?,
    val country: String?,
    val city: String?,
    val formatted: String?,
    val categories: List<String>?,
    @SerializedName("place_id")
    val placeId: String?
)
