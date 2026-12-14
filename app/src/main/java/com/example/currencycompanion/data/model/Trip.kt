package com.example.currencycompanion.data.model

data class Trip(
    val tripId: String = "",
    val tripName: String = "",
    val destination: String = "",
    val startDate: String = "",
    val endDate: String = "",
    val budget: Double = 0.0,
    val budgetCurrency: String = "CAD"
)
