
package com.example.currencycompanion.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.currencycompanion.data.firebase.FirebaseManager
import com.example.currencycompanion.data.model.Expense
import com.example.currencycompanion.data.repository.ExpenseRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class ExpenseUiState(
    val isLoading: Boolean = false,
    val message: String = "",
    val expenses: List<Expense> = emptyList()
)

class ExpenseViewModel : ViewModel() {

    private val repository = ExpenseRepository()

    private val _uiState = MutableStateFlow(ExpenseUiState())
    val uiState = _uiState.asStateFlow()

    fun saveExpense(expense: Expense) {
        viewModelScope.launch {
            try {
                _uiState.value = _uiState.value.copy(
                    isLoading = true,
                    message = ""
                )

                val userId = FirebaseManager.signInAnonymously()

                repository.saveExpense(userId, expense)

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    message = "Expense saved successfully!"
                )

                getExpenses()

            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    message = "Error saving expense: ${e.message}"
                )
            }
        }
    }

    fun getExpenses() {
        viewModelScope.launch {
            try {
                _uiState.value = _uiState.value.copy(
                    isLoading = true,
                    message = ""
                )

                val userId = FirebaseManager.signInAnonymously()
                val expenses = repository.getExpenses(userId)

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    expenses = expenses
                )

            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    message = "Error loading expenses: ${e.message}"
                )
            }
        }
    }
}
