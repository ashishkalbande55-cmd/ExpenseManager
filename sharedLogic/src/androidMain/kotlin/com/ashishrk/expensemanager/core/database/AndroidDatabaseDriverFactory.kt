
package com.ashishrk.expensemanager.core.database

import android.content.Context
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import com.expensemanager.database.ExpenseDatabase

class AndroidDatabaseDriverFactory(
    private val context: Context
) {

    fun createDriver(): SqlDriver {
        return AndroidSqliteDriver(
            schema = ExpenseDatabase.Schema,
            context = context,
            name = DATABASE_NAME
        )
    }

    private companion object {
        const val DATABASE_NAME = "expense_manager.db"
    }
}
