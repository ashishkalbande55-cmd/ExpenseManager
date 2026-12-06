
package com.ashishrk.expensemanager

import app.cash.sqldelight.db.SqlDriver
import com.ashishrk.expensemanager.core.database.IosDatabaseDriverFactory
import org.koin.dsl.module

val iosPlatformModule = module {

    single<SqlDriver> {
        IosDatabaseDriverFactory()
            .createDriver()
    }
}
