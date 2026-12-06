package com.ashishrk.expensemanager.features.addexpense.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ReceiptLong
import androidx.compose.material.icons.outlined.Category
import androidx.compose.material.icons.outlined.DirectionsCar
import androidx.compose.material.icons.outlined.MedicalServices
import androidx.compose.material.icons.outlined.Restaurant
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.ui.graphics.vector.ImageVector

enum class ExpenseCategory(val label: String, val icon: ImageVector) {
    FOOD("Food", Icons.Outlined.Restaurant),
    TRANSPORT("Transport", Icons.Outlined.DirectionsCar),
    BILLS("Bills", Icons.AutoMirrored.Outlined.ReceiptLong),
    SHOPPING("Shopping", Icons.Outlined.ShoppingCart),
    HEALTH("Health", Icons.Outlined.MedicalServices),
    OTHER("Other", Icons.Outlined.Category)
}
