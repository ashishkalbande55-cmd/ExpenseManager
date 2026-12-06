//
// Created by Ashish Rahul Kalbande on 04/12/26.
//

import SwiftUI

struct BalanceCard: View {

    let totalBalance: Int64
    let totalIncome: Int64
    let totalExpenses: Int64
    var onAddIncomeClick: () -> Void = {}

    private let incomeGreen = Color(red: 0/255, green: 208/255, blue: 132/255)
    private let expensePink = Color(red: 255/255, green: 107/255, blue: 129/255)

    var body: some View {
        VStack(alignment: .leading, spacing: 0) {

            // Header Row
            HStack(alignment: .top) {
                Text("TOTAL BALANCE")
                    .font(.system(size: 13, weight: .bold))
                    .tracking(1.1)
                    .foregroundColor(Color(red: 176/255, green: 184/255, blue: 214/255))

                Spacer()

                Button(action: {
                    onAddIncomeClick()
                }) {
                    HStack(spacing: 4) {
                        Image(systemName: "plus")
                            .font(.system(size: 13, weight: .bold))
                        Text("Income")
                            .font(.system(size: 14, weight: .semibold))
                    }
                    .foregroundColor(.white)
                    .padding(.horizontal, 14)
                    .padding(.vertical, 8)
                    .background(Color(red: 64/255, green: 60/255, blue: 123/255).opacity(0.85))
                    .clipShape(Capsule())
                }
                .buttonStyle(.plain)
            }

            // Main Balance Amount
            Text("₹ \(totalBalance)")
                .font(.system(size: 36, weight: .bold))
                .foregroundColor(.white)
                .padding(.top, 6)

            Spacer()
                .frame(height: 24)

            // Divider Line
            Rectangle()
                .fill(Color(red: 65/255, green: 67/255, blue: 107/255).opacity(0.6))
                .frame(height: 1)

            Spacer()
                .frame(height: 20)

            // Income & Expense Summary Row
            HStack(spacing: 12) {

                SummaryItem(
                    title: "Income",
                    amount: "₹ \(totalIncome)",
                    iconName: "arrow.up.right",
                    amountColor: incomeGreen,
                    iconBgColor: Color(red: 22/255, green: 65/255, blue: 58/255)
                )

                SummaryItem(
                    title: "Expenses",
                    amount: "₹ \(totalExpenses)",
                    iconName: "arrow.down.right",
                    amountColor: expensePink,
                    iconBgColor: Color(red: 69/255, green: 29/255, blue: 48/255)
                )
            }
        }
        .padding(20)
        .background(
            LinearGradient(
                colors: [
                    Color(red: 32/255, green: 27/255, blue: 90/255),
                    Color(red: 42/255, green: 35/255, blue: 112/255)
                ],
                startPoint: .topLeading,
                endPoint: .bottomTrailing
            )
        )
        .clipShape(RoundedRectangle(cornerRadius: 24))
    }
}

struct SummaryItem: View {

    let title: String
    let amount: String
    let iconName: String
    let amountColor: Color
    let iconBgColor: Color

    var body: some View {
        HStack(spacing: 10) {

            ZStack {
                RoundedRectangle(cornerRadius: 12)
                    .fill(iconBgColor)
                    .frame(width: 42, height: 42)

                Image(systemName: iconName)
                    .font(.system(size: 18, weight: .bold))
                    .foregroundColor(amountColor)
            }

            VStack(alignment: .leading, spacing: 3) {
                Text(title)
                    .font(.system(size: 13, weight: .regular))
                    .foregroundColor(Color(red: 176/255, green: 184/255, blue: 214/255))

                Text(amount)
                    .font(.system(size: 16, weight: .bold))
                    .foregroundColor(amountColor)
                    .lineLimit(1)
                    .minimumScaleFactor(0.8)
            }

            Spacer(minLength: 0)
        }
        .padding(12)
        .frame(maxWidth: .infinity, alignment: .leading)
        .background(Color(red: 50/255, green: 52/255, blue: 95/255).opacity(0.5))
        .clipShape(RoundedRectangle(cornerRadius: 18))
    }
}
