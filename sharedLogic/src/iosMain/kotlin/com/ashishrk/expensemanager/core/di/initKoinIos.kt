
package com.ashishrk.expensemanager.core.di

import com.ashishrk.expensemanager.iosPlatformModule


fun initKoinIos() {
    initKoin(
        platformModule = iosPlatformModule
    )
}
