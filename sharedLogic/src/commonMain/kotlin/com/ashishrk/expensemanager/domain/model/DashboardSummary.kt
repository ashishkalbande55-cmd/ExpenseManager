package com.ashishrk.expensemanager.domain.model

data class DashboardSummary(
    val totalBalance: Long = 0L,
    val totalIncome: Long = 0L,
    val totalExpenses: Long = 0L
)