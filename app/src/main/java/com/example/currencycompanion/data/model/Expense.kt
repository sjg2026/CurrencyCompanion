
package com.example.currencycompanion.data.model

data class Expense(
    val expenseId: String = "",
    val tripId: String = "",
    val title: String = "",
    val amount: Double = 0.0,
    val currency: String = "CAD",
    val category: String = "",
    val date: String = ""
)
