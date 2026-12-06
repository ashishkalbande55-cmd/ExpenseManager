package com.ashishrk.expensemanager.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ashishrk.expensemanager.currentTimeMillis
import com.ashishrk.expensemanager.domain.model.Transaction
import com.ashishrk.expensemanager.domain.model.TransactionType
import com.ashishrk.expensemanager.domain.usecase.AddTransactionUseCase
import com.ashishrk.expensemanager.domain.usecase.DeleteTransactionUseCase
import com.ashishrk.expensemanager.domain.usecase.GetDashboardSummaryUseCase
import com.ashishrk.expensemanager.domain.usecase.GetTransactionsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.random.Random

class HomeViewModel(
    private val getDashboardSummaryUseCase: GetDashboardSummaryUseCase,
    private val addTransactionUseCase: AddTransactionUseCase,
    private val getTransactionsUseCase: GetTransactionsUseCase,
    private val deleteTransactionUseCase: DeleteTransactionUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        observeHomeData()
    }

    /**
     * Observes dashboard summary and transactions list reactively using Kotlin Flow combine.
     * Keeps [HomeUiState] automatically synchronized with SQLDelight database changes.
     */
    private fun observeHomeData() {
        viewModelScope.launch {
            combine(
                getDashboardSummaryUseCase(),
                getTransactionsUseCase()
            ) { summary, transactions ->
                HomeUiState(
                    isLoading = false,
                    totalBalance = summary.totalBalance,
                    totalIncome = summary.totalIncome,
                    totalExpenses = summary.totalExpenses,
                    transactions = transactions,
                    error = null
                )
            }
            .onStart {
                _uiState.update { it.copy(isLoading = true, error = null) }
            }
            .catch { throwable ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = throwable.message ?: "Failed to load dashboard data"
                    )
                }
            }
            .collect { newState ->
                _uiState.value = newState
            }
        }
    }

    /**
     * Public method to fetch or refresh transactions from [GetTransactionsUseCase].
     */
    fun getAllTransactions() {
        viewModelScope.launch {
            getTransactionsUseCase()
                .catch { throwable ->
                    _uiState.update {
                        it.copy(error = throwable.message ?: "Failed to load transactions")
                    }
                }
                .collect { transactionList ->
                    _uiState.update {
                        it.copy(transactions = transactionList)
                    }
                }
        }
    }

    fun deleteTransaction(id: String) {
        viewModelScope.launch {
            runCatching {
                deleteTransactionUseCase(id)
            }.onFailure { throwable ->
                _uiState.update {
                    it.copy(error = throwable.message ?: "Failed to delete transaction")
                }
            }
        }
    }

    fun addTransaction(
        amount: Long,
        title: String,
        type: TransactionType,
        category: String = "Other",
        paymentMode: String = "Cash",
        dateMillis: Long = currentTimeMillis(),
        notes: String? = null
    ) {
        viewModelScope.launch {
            val now = currentTimeMillis()
            val defaultTitle = if (type == TransactionType.INCOME) "Income" else "Expense"
            val transaction = Transaction(
                id = "tx_${now}_${Random.nextInt(1000, 9999)}",
                title = title.ifBlank { defaultTitle },
                amountMinor = amount,
                type = type,
                categoryId = category,
                accountId = paymentMode,
                note = notes?.ifBlank { null },
                occurredAt = dateMillis,
                createdAt = now,
                updatedAt = now
            )
            addTransactionUseCase(transaction)
        }
    }

    fun addIncome(
        amount: Long = 1000L,
        title: String = "Income",
        transactionType: TransactionType = TransactionType.INCOME
    ) {
        addTransaction(
            amount = amount,
            title = title,
            type = transactionType
        )
    }
}
