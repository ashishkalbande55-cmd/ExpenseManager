package com.ashishrk.expensemanager.domain.usecase

import com.ashishrk.expensemanager.domain.model.DashboardSummary
import com.ashishrk.expensemanager.domain.model.TransactionType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class GetDashboardSummaryUseCase(
    private val getTransactionsUseCase: GetTransactionsUseCase
) {

    operator fun invoke(): Flow<DashboardSummary> {

        return getTransactionsUseCase().map { transactions ->

            val income = transactions
                .filter { it.type == TransactionType.INCOME }
                .sumOf { it.amountMinor }

            val expenses = transactions
                .filter { it.type == TransactionType.EXPENSE }
                .sumOf { it.amountMinor }

            DashboardSummary(
                totalBalance = income - expenses,
                totalIncome = income,
                totalExpenses = expenses
            )
        }
    }
}
