package com.ashishrk.expensemanager.domain.repository

import com.ashishrk.expensemanager.domain.model.Transaction
import kotlinx.coroutines.flow.Flow

interface TransactionRepository {

    fun observeTransactions(): Flow<List<Transaction>>

    suspend fun getTransactionById(
        id: String
    ): Transaction?

    suspend fun addTransaction(
        transaction: Transaction
    )

    suspend fun updateTransaction(
        transaction: Transaction
    )

    suspend fun deleteTransaction(
        id: String
    )
}