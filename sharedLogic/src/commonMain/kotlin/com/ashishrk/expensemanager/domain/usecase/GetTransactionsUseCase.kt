
package com.ashishrk.expensemanager.domain.usecase

import com.ashishrk.expensemanager.domain.model.Transaction
import com.ashishrk.expensemanager.domain.repository.TransactionRepository
import kotlinx.coroutines.flow.Flow

class GetTransactionsUseCase(
    private val repository: TransactionRepository
) {

    operator fun invoke(): Flow<List<Transaction>> {
        return repository.observeTransactions()
    }
}
