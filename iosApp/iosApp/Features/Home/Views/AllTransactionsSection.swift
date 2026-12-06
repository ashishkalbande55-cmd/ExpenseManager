//
// Created by Ashish Rahul Kalbande on 05/12/26.
//

import SwiftUI
import SharedLogic

struct TransactionItemUiModel: Identifiable {
    let id: String
    let title: String
    let category: String
    let paymentMode: String
    let date: String
    let amount: String
    let isIncome: Bool
    let iconName: String
    let iconBgColor: Color
    let iconTintColor: Color
}

struct AllTransactionsSection: View {
    let transactions: [SharedLogic.Transaction]
    var onSeeAllClick: () -> Void = {}
    var onDeleteClick: (String) -> Void = { _ in }

    @State private var itemToDeleteId: String? = nil
    @State private var showDeleteAlert: Bool = false

    var body: some View {
        VStack(alignment: .leading, spacing: 12) {
            HStack {
                Text("All Transactions")
                    .font(.system(size: 18, weight: .bold))
                    .foregroundColor(Color(red: 28/255, green: 27/255, blue: 31/255))

                Spacer()

                if !transactions.isEmpty {
                    Button(action: onSeeAllClick) {
                        Text("See All")
                            .font(.system(size: 14, weight: .semibold))
                            .foregroundColor(Color(red: 11/255, green: 83/255, blue: 110/255))
                    }
                }
            }

            if transactions.isEmpty {
                VStack(spacing: 4) {
                    Text("No transactions yet")
                        .font(.system(size: 16, weight: .semibold))
                        .foregroundColor(Color(red: 100/255, green: 116/255, blue: 139/255))

                    Text("Add an income or expense to see it here")
                        .font(.system(size: 13))
                        .foregroundColor(Color(red: 148/255, green: 163/255, blue: 184/255))
                }
                .frame(maxWidth: .infinity)
                .padding(.vertical, 24)
                .background(Color.white)
                .clipShape(RoundedRectangle(cornerRadius: 20))
            } else {
                ScrollView(.vertical, showsIndicators: false) {
                    VStack(spacing: 0) {
                        ForEach(Array(transactions.enumerated()), id: \.element.id) { index, item in
                            TransactionItemRow(
                                item: mapToUiModel(item),
                                onDeleteClick: {
                                    itemToDeleteId = item.id
                                    showDeleteAlert = true
                                }
                            )
                            .padding(.vertical, 12)

                            if index < transactions.count - 1 {
                                Divider()
                                    .background(Color(red: 241/255, green: 245/255, blue: 249/255))
                            }
                        }
                    }
                    .padding(.horizontal, 16)
                    .padding(.vertical, 8)
                }
                .background(Color.white)
                .clipShape(RoundedRectangle(cornerRadius: 20))
            }
        }
        .alert("Delete Transaction", isPresented: $showDeleteAlert) {
            Button("Delete", role: .destructive) {
                if let id = itemToDeleteId {
                    onDeleteClick(id)
                }
                itemToDeleteId = nil
            }
            Button("Cancel", role: .cancel) {
                itemToDeleteId = nil
            }
        } message: {
            Text("Are you sure you want to delete this transaction?")
        }
    }

    private func mapToUiModel(_ item: SharedLogic.Transaction) -> TransactionItemUiModel {
        let isIncome = item.type == TransactionType.income
        let formattedAmount = isIncome ? "+ ₹\(item.amountMinor)" : "- ₹\(item.amountMinor)"

        let date = Date(timeIntervalSince1970: TimeInterval(item.occurredAt) / 1000.0)
        let formattedDate = date.formatted(date: .abbreviated, time: .omitted)

        let visuals = categoryVisuals(category: item.categoryId, isIncome: isIncome)

        return TransactionItemUiModel(
            id: item.id,
            title: item.title,
            category: item.categoryId,
            paymentMode: item.accountId,
            date: formattedDate,
            amount: formattedAmount,
            isIncome: isIncome,
            iconName: visuals.icon,
            iconBgColor: visuals.bg,
            iconTintColor: visuals.tint
        )
    }

    private func categoryVisuals(category: String, isIncome: Bool) -> (icon: String, bg: Color, tint: Color) {
        if isIncome {
            return (
                "arrow.up.right.circle.fill",
                Color(red: 230/255, green: 249/255, blue: 242/255),
                Color(red: 0/255, green: 176/255, blue: 116/255)
            )
        }
        switch category.lowercased() {
        case "food":
            return (
                "fork.knife",
                Color(red: 254/255, green: 226/255, blue: 226/255),
                Color(red: 239/255, green: 68/255, blue: 68/255)
            )
        case "transport":
            return (
                "car.fill",
                Color(red: 254/255, green: 243/255, blue: 199/255),
                Color(red: 245/255, green: 158/255, blue: 11/255)
            )
        case "bills":
            return (
                "receipt.fill",
                Color(red: 224/255, green: 242/255, blue: 254/255),
                Color(red: 2/255, green: 132/255, blue: 199/255)
            )
        case "shopping":
            return (
                "cart.fill",
                Color(red: 243/255, green: 232/255, blue: 255/255),
                Color(red: 139/255, green: 92/255, blue: 246/255)
            )
        case "health":
            return (
                "cross.case.fill",
                Color(red: 252/255, green: 231/255, blue: 243/255),
                Color(red: 236/255, green: 72/255, blue: 153/255)
            )
        default:
            return (
                "square.grid.2x2.fill",
                Color(red: 241/255, green: 245/255, blue: 249/255),
                Color(red: 100/255, green: 116/255, blue: 139/255)
            )
        }
    }
}
