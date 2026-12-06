
package com.ashishrk.expensemanager.database

import app.cash.sqldelight.db.SqlDriver
import com.expensemanager.database.ExpenseDatabase

object DatabaseProvider {

    fun create(driver: SqlDriver): ExpenseDatabase {
        return ExpenseDatabase(driver)
    }
}
