package com.ashishrk.expensemanager.presentation

import com.ashishrk.expensemanager.domain.model.Transaction

data class HomeUiState(
    val isLoading: Boolean = true,
    val totalBalance: Long = 0L,
    val totalIncome: Long = 0L,
    val totalExpenses: Long = 0L,
    val transactions: List<Transaction> = emptyList(),
    val error: String? = null
)
