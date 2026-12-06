package com.ashishrk.expensemanager.core.database

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.native.NativeSqliteDriver
import com.expensemanager.database.ExpenseDatabase

class IosDatabaseDriverFactory {

    fun createDriver(): SqlDriver {
        return NativeSqliteDriver(
            schema = ExpenseDatabase.Schema,
            name = DATABASE_NAME
        )
    }

    private companion object {
        const val DATABASE_NAME = "expense_manager.db"
    }
}