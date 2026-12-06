package com.ashishrk.expensemanager.features.home.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ReceiptLong
import androidx.compose.material.icons.automirrored.outlined.TrendingUp
import androidx.compose.material.icons.outlined.Category
import androidx.compose.material.icons.outlined.DirectionsCar
import androidx.compose.material.icons.outlined.MedicalServices
import androidx.compose.material.icons.outlined.Restaurant
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.ashishrk.expensemanager.domain.model.Transaction
import com.ashishrk.expensemanager.domain.model.TransactionType
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class TransactionUiModel(
    val id: String,
    val title: String,
    val category: String,
    val paymentMode: String,
    val date: String,
    val amount: String,
    val isIncome: Boolean,
    val icon: ImageVector,
    val iconBgColor: Color,
    val iconTint: Color
)

private data class CategoryVisuals(
    val icon: ImageVector,
    val bgColor: Color,
    val tintColor: Color
)

fun Transaction.toUiModel(): TransactionUiModel {
    val isIncome = type == TransactionType.INCOME
    val formattedAmount = if (isIncome) "+ ₹$amountMinor" else "- ₹$amountMinor"
    val formattedDate = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date(occurredAt))

    val categoryVisuals = when {
        isIncome -> CategoryVisuals(
            icon = Icons.AutoMirrored.Outlined.TrendingUp,
            bgColor = Color(0xFFE6F9F2),
            tintColor = Color(0xFF00B074)
        )
        categoryId.equals("food", ignoreCase = true) -> CategoryVisuals(
            icon = Icons.Outlined.Restaurant,
            bgColor = Color(0xFFFEE2E2),
            tintColor = Color(0xFFEF4444)
        )
        categoryId.equals("transport", ignoreCase = true) -> CategoryVisuals(
            icon = Icons.Outlined.DirectionsCar,
            bgColor = Color(0xFFFEF3C7),
            tintColor = Color(0xFFF59E0B)
        )
        categoryId.equals("bills", ignoreCase = true) -> CategoryVisuals(
            icon = Icons.AutoMirrored.Outlined.ReceiptLong,
            bgColor = Color(0xFFE0F2FE),
            tintColor = Color(0xFF0284C7)
        )
        categoryId.equals("shopping", ignoreCase = true) -> CategoryVisuals(
            icon = Icons.Outlined.ShoppingCart,
            bgColor = Color(0xFFF3E8FF),
            tintColor = Color(0xFF8B5CF6)
        )
        categoryId.equals("health", ignoreCase = true) -> CategoryVisuals(
            icon = Icons.Outlined.MedicalServices,
            bgColor = Color(0xFFFCE7F3),
            tintColor = Color(0xFFEC4899)
        )
        else -> CategoryVisuals(
            icon = Icons.Outlined.Category,
            bgColor = Color(0xFFF1F5F9),
            tintColor = Color(0xFF64748B)
        )
    }

    return TransactionUiModel(
        id = id,
        title = title,
        category = categoryId,
        paymentMode = accountId,
        date = formattedDate,
        amount = formattedAmount,
        isIncome = isIncome,
        icon = categoryVisuals.icon,
        iconBgColor = categoryVisuals.bgColor,
        iconTint = categoryVisuals.tintColor
    )
}
