package com.ashishrk.expensemanager.domain.model

enum class TransactionType {
    INCOME,
    EXPENSE
}

data class Transaction(
    val id: String,
    val title: String,
    val amountMinor: Long,
    val type: TransactionType,
    val categoryId: String,
    val accountId: String,
    val note: String?,
    val occurredAt: Long,
    val createdAt: Long,
    val updatedAt: Long
)
