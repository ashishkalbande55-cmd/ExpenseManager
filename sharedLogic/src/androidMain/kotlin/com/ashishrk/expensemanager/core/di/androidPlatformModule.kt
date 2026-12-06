
package com.ashishrk.expensemanager.core.database.di

import android.content.Context
import app.cash.sqldelight.db.SqlDriver
import com.ashishrk.expensemanager.core.database.AndroidDatabaseDriverFactory
import org.koin.dsl.module

fun androidPlatformModule(
    context: Context
) = module {

    single<SqlDriver> {
        AndroidDatabaseDriverFactory(
            context.applicationContext
        ).createDriver()
    }
}
