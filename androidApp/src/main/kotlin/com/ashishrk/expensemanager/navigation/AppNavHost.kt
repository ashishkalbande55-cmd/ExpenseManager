package com.ashishrk.expensemanager.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ashishrk.expensemanager.features.addexpense.AddExpenseScreen
import com.ashishrk.expensemanager.features.home.HomeScreen

@Composable
fun AppNavHost() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = HomeRoute
    ) {

        composable(HomeRoute) {
            HomeScreen(
                onAddExpenseClick = {
                    navController.navigate(AddExpenseRoute)
                }
            )
        }

        composable(AddExpenseRoute) {
            AddExpenseScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
