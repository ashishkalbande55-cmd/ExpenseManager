package com.ashishrk.expensemanager.features.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.ashishrk.expensemanager.components.AddExpenseButton
import com.ashishrk.expensemanager.features.home.components.AllTransactionsSection
import com.ashishrk.expensemanager.features.home.components.BalanceCard
import com.ashishrk.expensemanager.presentation.HomeUiState

@Composable
fun HomeContent(
    uiState: HomeUiState,
    onAddExpenseClick: () -> Unit,
    onAddIncomeClick: () -> Unit = {},
    onDeleteTransactionClick: (String) -> Unit = {}
) {
    MaterialTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF7F8FC))
                .padding(horizontal = 16.dp, vertical = 24.dp),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                AddExpenseButton(
                    modifier = Modifier.align(Alignment.End),
                    text = "Add Expenses",
                    showIcon = true,
                    onClick = onAddExpenseClick
                )

                Spacer(modifier = Modifier.height(12.dp))

                when {
                    uiState.isLoading -> {
                        CircularProgressIndicator(
                            modifier = Modifier.align(Alignment.CenterHorizontally)
                        )
                    }

                    uiState.error != null -> {
                        Text(
                            text = uiState.error!!,
                            modifier = Modifier.align(Alignment.CenterHorizontally)
                        )
                    }

                    else -> {
                        BalanceCard(
                            totalBalance = uiState.totalBalance,
                            totalIncome = uiState.totalIncome,
                            totalExpenses = uiState.totalExpenses,
                            onAddIncomeClick = onAddIncomeClick
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        AllTransactionsSection(
                            transactions = uiState.transactions,
                            onDeleteClick = onDeleteTransactionClick,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}
