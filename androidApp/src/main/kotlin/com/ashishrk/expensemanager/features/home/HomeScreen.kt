package com.ashishrk.expensemanager.features.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ashishrk.expensemanager.components.AddIncomeDialog
import com.ashishrk.expensemanager.domain.model.TransactionType
import com.ashishrk.expensemanager.presentation.HomeViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = koinViewModel(),
    onAddExpenseClick: () -> Unit = {}
) {
    val uiState = viewModel.uiState.collectAsStateWithLifecycle()
    var showAddIncomeDialog by remember { mutableStateOf(false) }

    if (showAddIncomeDialog) {
        AddIncomeDialog(
            onDismissRequest = { showAddIncomeDialog = false },
            onConfirm = { amount, title ->
                viewModel.addIncome(amount = amount, title = title, transactionType = TransactionType.INCOME)
                showAddIncomeDialog = false
            }
        )
    }

    MaterialTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF7F8FC))
                .padding(horizontal = 0.dp, vertical = 32.dp),
            contentAlignment = Alignment.TopCenter
        ) {
            HomeContent(
                uiState = uiState.value,
                onAddExpenseClick = onAddExpenseClick,
                onAddIncomeClick = { showAddIncomeDialog = true },
                onDeleteTransactionClick = { id ->
                    viewModel.deleteTransaction(id)
                }
            )
        }
    }
}
