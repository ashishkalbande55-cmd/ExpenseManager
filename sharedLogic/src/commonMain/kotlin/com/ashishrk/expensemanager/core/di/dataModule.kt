
package com.ashishrk.expensemanager.core.di

import com.ashishrk.expensemanager.data.local.TransactionLocalDataSource
import com.ashishrk.expensemanager.data.repository.TransactionRepositoryImpl
import com.ashishrk.expensemanager.domain.repository.TransactionRepository
import org.koin.dsl.module

val dataModule = module {

    // SQLDelight local data source
    single {
        TransactionLocalDataSource(
            database = get()
        )
    }

    // Repository implementation
    single<TransactionRepository> {
        TransactionRepositoryImpl(
            localDataSource = get()
        )
    }
}
