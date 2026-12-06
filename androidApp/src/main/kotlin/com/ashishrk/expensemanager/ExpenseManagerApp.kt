
package com.ashishrk.expensemanager

import android.app.Application
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.ashishrk.expensemanager.core.database.di.androidPlatformModule
import com.ashishrk.expensemanager.core.di.initKoin

class ExpenseManagerApp : Application() {

    override fun onCreate() {
        super.onCreate()

        initKoin(
            platformModule = androidPlatformModule(
                context = applicationContext
            )
        )
    }
}


