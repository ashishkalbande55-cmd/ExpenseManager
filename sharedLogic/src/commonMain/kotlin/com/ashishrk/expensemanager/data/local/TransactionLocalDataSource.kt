package com.ashishrk.expensemanager.data.local

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.ashishrk.expensemanager.data.mapper.TransactionMapper
import com.ashishrk.expensemanager.domain.model.Transaction
import com.expensemanager.database.ExpenseDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

class TransactionLocalDataSource(
    private val database: ExpenseDatabase
) {

    private val queries = database.transactionQueries

    fun observeTransactions(): Flow<List<Transaction>> {

        return queries
            .selectAll()
            .asFlow()
            .mapToList(Dispatchers.Default)
            .map { rows ->

                rows.map { row ->

                    TransactionMapper.toDomain(
                        id = row.id,
                        title = row.title,
                        amountMinor = row.amount_minor,
                        transactionType = row.transaction_type,
                        categoryId = row.category_id,
                        accountId = row.account_id,
                        note = row.note,
                        occurredAt = row.occurred_at,
                        createdAt = row.created_at,
                        updatedAt = row.updated_at
                    )
                }
            }
    }

    suspend fun getTransactionById(
        id: String
    ): Transaction? = withContext(Dispatchers.IO) {

        val row = queries
            .selectById(id)
            .executeAsOneOrNull()

        row?.let {

            TransactionMapper.toDomain(
                id = it.id,
                title = it.title,
                amountMinor = it.amount_minor,
                transactionType = it.transaction_type,
                categoryId = it.category_id,
                accountId = it.account_id,
                note = it.note,
                occurredAt = it.occurred_at,
                createdAt = it.created_at,
                updatedAt = it.updated_at
            )
        }
    }

    suspend fun insertTransaction(
        transaction: Transaction
    ) = withContext(Dispatchers.IO) {

        queries.insert(
            id = transaction.id,
            title = transaction.title,
            amount_minor = transaction.amountMinor,
            transaction_type = transaction.type.name,
            category_id = transaction.categoryId,
            account_id = transaction.accountId,
            note = transaction.note,
            occurred_at = transaction.occurredAt,
            created_at = transaction.createdAt,
            updated_at = transaction.updatedAt
        )
    }

    suspend fun updateTransaction(
        transaction: Transaction
    ) = withContext(Dispatchers.IO) {

        queries.update(
            title = transaction.title,
            amount_minor = transaction.amountMinor,
            transaction_type = transaction.type.name,
            category_id = transaction.categoryId,
            account_id = transaction.accountId,
            note = transaction.note,
            occurred_at = transaction.occurredAt,
            updated_at = transaction.updatedAt,
            id = transaction.id
        )
    }

    suspend fun deleteTransaction(
        id: String
    ) = withContext(Dispatchers.IO) {

        queries.deleteById(id)
    }
}