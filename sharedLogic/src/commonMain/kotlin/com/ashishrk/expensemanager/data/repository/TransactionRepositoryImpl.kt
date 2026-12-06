
package com.ashishrk.expensemanager.data.repository

import com.ashishrk.expensemanager.data.local.TransactionLocalDataSource
import com.ashishrk.expensemanager.domain.model.Transaction
import com.ashishrk.expensemanager.domain.repository.TransactionRepository
import kotlinx.coroutines.flow.Flow

class TransactionRepositoryImpl(
    private val localDataSource: TransactionLocalDataSource
) : TransactionRepository {

    override fun observeTransactions(): Flow<List<Transaction>> {
        return localDataSource.observeTransactions()
    }

    override suspend fun getTransactionById(
        id: String
    ): Transaction? {
        return localDataSource.getTransactionById(id)
    }

    override suspend fun addTransaction(
        transaction: Transaction
    ) {
        localDataSource.insertTransaction(transaction)
    }

    override suspend fun updateTransaction(
        transaction: Transaction
    ) {
        localDataSource.updateTransaction(transaction)
    }

    override suspend fun deleteTransaction(
        id: String
    ) {
        localDataSource.deleteTransaction(id)
    }
}
