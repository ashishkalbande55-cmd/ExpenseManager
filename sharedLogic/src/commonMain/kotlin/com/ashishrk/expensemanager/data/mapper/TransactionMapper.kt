
package com.ashishrk.expensemanager.data.mapper

import com.ashishrk.expensemanager.domain.model.Transaction
import com.ashishrk.expensemanager.domain.model.TransactionType

object TransactionMapper {

    fun toDomain(
        id: String,
        title: String,
        amountMinor: Long,
        transactionType: String,
        categoryId: String,
        accountId: String,
        note: String?,
        occurredAt: Long,
        createdAt: Long,
        updatedAt: Long
    ): Transaction {

        return Transaction(
            id = id,
            title = title,
            amountMinor = amountMinor,
            type = TransactionType.valueOf(transactionType),
            categoryId = categoryId,
            accountId = accountId,
            note = note,
            occurredAt = occurredAt,
            createdAt = createdAt,
            updatedAt = updatedAt
        )
    }
}
