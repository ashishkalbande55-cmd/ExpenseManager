package com.ashishrk.expensemanager.core.di

import com.ashishrk.expensemanager.presentation.HomeViewModel
import databaseModule
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.module

val presentationModule = module {

    factoryOf(::HomeViewModel)
}

val appModule = module {

    includes(
        databaseModule,
        dataModule,
        domainModule,
        presentationModule
    )
}
