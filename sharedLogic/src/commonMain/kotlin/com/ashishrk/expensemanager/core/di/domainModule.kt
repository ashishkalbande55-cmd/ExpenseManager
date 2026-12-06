
package com.ashishrk.expensemanager.core.di

import com.ashishrk.expensemanager.domain.usecase.AddTransactionUseCase
import com.ashishrk.expensemanager.domain.usecase.DeleteTransactionUseCase
import com.ashishrk.expensemanager.domain.usecase.GetDashboardSummaryUseCase
import com.ashishrk.expensemanager.domain.usecase.GetTransactionsUseCase
import com.ashishrk.expensemanager.domain.usecase.UpdateTransactionUseCase
import org.koin.dsl.module

val domainModule = module {

    single {
        AddTransactionUseCase(
            repository = get()
        )
    }

    single {
        GetTransactionsUseCase(
            repository = get()
        )
    }

    single {
        UpdateTransactionUseCase(
            repository = get()
        )
    }

    single {
        DeleteTransactionUseCase(
            repository = get()
        )
    }

    single {
        GetDashboardSummaryUseCase(
            getTransactionsUseCase = get()
        )
    }

}
