import app.cash.sqldelight.db.SqlDriver
import com.ashishrk.expensemanager.database.DatabaseProvider
import com.expensemanager.database.ExpenseDatabase
import org.koin.dsl.module

val databaseModule = module {

    single<ExpenseDatabase> {
        DatabaseProvider.create(
            driver = get<SqlDriver>()
        )
    }
}
