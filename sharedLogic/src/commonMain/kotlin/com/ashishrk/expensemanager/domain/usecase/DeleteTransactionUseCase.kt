
package com.ashishrk.expensemanager.domain.usecase

import com.ashishrk.expensemanager.domain.repository.TransactionRepository

class DeleteTransactionUseCase(
    private val repository: TransactionRepository
) {

    suspend operator fun invoke(id: String) {
        require(id.isNotBlank()) {
            "Transaction ID cannot be empty"
        }

        repository.deleteTransaction(id)
    }
}
