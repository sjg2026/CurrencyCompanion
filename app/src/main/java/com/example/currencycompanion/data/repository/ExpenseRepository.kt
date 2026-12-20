
package com.example.currencycompanion.data.repository

import com.example.currencycompanion.data.firebase.FirebaseManager
import com.example.currencycompanion.data.model.Expense
import kotlinx.coroutines.tasks.await

class ExpenseRepository {

    private val firestore = FirebaseManager.firestore

    suspend fun saveExpense(userId: String, expense: Expense) {
        val expenseId = if (expense.expenseId.isBlank()) {
            java.util.UUID.randomUUID().toString()
        } else {
            expense.expenseId
        }

        val expenseToSave = expense.copy(expenseId = expenseId)

        firestore.collection("users")
            .document(userId)
            .collection("expenses")
            .document(expenseId)
            .set(expenseToSave)
            .await()
    }

    suspend fun getExpenses(userId: String): List<Expense> {
        val snapshot = firestore.collection("users")
            .document(userId)
            .collection("expenses")
            .get()
            .await()

        return snapshot.toObjects(Expense::class.java)
    }
}
