
package com.ashishrk.expensemanager.domain.usecase

import com.ashishrk.expensemanager.domain.model.Transaction
import com.ashishrk.expensemanager.domain.repository.TransactionRepository

class UpdateTransactionUseCase(
    private val repository: TransactionRepository
) {

    suspend operator fun invoke(
        transaction: Transaction
    ) {
        require(transaction.id.isNotBlank()) {
            "Transaction ID cannot be empty"
        }

        require(transaction.title.isNotBlank()) {
            "Transaction title cannot be empty"
        }

        require(transaction.amountMinor > 0L) {
            "Transaction amount must be greater than zero"
        }

        repository.updateTransaction(transaction)
    }
}
