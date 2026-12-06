//
// Created by Ashish Rahul Kalbande on 04/12/26.
//

import SwiftUI
import SharedLogic

struct HomeView: View {

    @StateObject private var viewModel = HomeViewModelWrapper()

    @State private var showAddIncomeAlert = false
    @State private var incomeTitle = "Income"
    @State private var incomeAmount = ""

    var body: some View {
        let uiState = viewModel.uiState

        ZStack {
            Color(red: 247/255, green: 248/255, blue: 252/255)
                .ignoresSafeArea()

            VStack(alignment: .leading, spacing: 16) {

                NavigationLink(value: AppRoute.addExpense) {
                    HStack(spacing: 6) {
                        Image(systemName: "plus")
                            .font(.system(size: 14, weight: .bold))
                        Text("Add Expenses")
                            .font(.system(size: 15, weight: .bold))
                    }
                    .foregroundColor(.white)
                    .padding(.horizontal, 20)
                    .padding(.vertical, 12)
                    .background(Color(red: 40/255, green: 34/255, blue: 112/255))
                    .clipShape(Capsule())
                }
                .frame(maxWidth: .infinity, alignment: .trailing)

                if uiState.isLoading {
                    ProgressView()
                        .frame(maxWidth: .infinity, maxHeight: .infinity)

                } else if let error = uiState.error {
                    Text(error)
                        .foregroundColor(.red)
                        .frame(maxWidth: .infinity)

                } else {
                    BalanceCard(
                        totalBalance: uiState.totalBalance,
                        totalIncome: uiState.totalIncome,
                        totalExpenses: uiState.totalExpenses,
                        onAddIncomeClick: {
                            showAddIncomeAlert = true
                        }
                    )

                    AllTransactionsSection(
                        transactions: uiState.transactions,
                        onDeleteClick: { id in
                            viewModel.deleteTransaction(id: id)
                        }
                    )
                }
            }
            .padding(.horizontal, 16)
            .padding(.top, 16)
            .padding(.bottom, 16)
        }
        .alert("Add Income", isPresented: $showAddIncomeAlert) {
            TextField("Title", text: $incomeTitle)
            TextField("Amount (₹)", text: $incomeAmount)
                .keyboardType(.numberPad)

            Button("Add") {
                if let amount = Int64(incomeAmount), amount > 0 {
                    viewModel.addIncome(
                        amount: amount,
                        title: incomeTitle.isEmpty ? "Income" : incomeTitle
                    )
                }
                incomeAmount = ""
                incomeTitle = "Income"
            }

            Button("Cancel", role: .cancel) {
                incomeAmount = ""
                incomeTitle = "Income"
            }
        } message: {
            Text("Enter income details to add to your total balance.")
        }
        .navigationDestination(for: AppRoute.self) { route in
            switch route {
            case .addExpense:
                AddExpenseContainerView(viewModel: viewModel)
            }
        }
    }
}

struct AddExpenseContainerView: View {
    @Environment(\.dismiss) private var dismiss
    @ObservedObject var viewModel: HomeViewModelWrapper

    var body: some View {
        AddExpenseView(
            onBackClick: {
                dismiss()
            },
            onSaveClick: { amountStr, title, category, paymentMode, dateMillis, notes in
                if let amount = Int64(amountStr), amount > 0 {
                    viewModel.addTransaction(
                        amount: amount,
                        title: title.isEmpty ? "Expense" : title,
                        type: .expense,
                        category: category,
                        paymentMode: paymentMode,
                        dateMillis: dateMillis,
                        notes: notes
                    )
                }
                dismiss()
            }
        )
        .navigationBarBackButtonHidden(true)
    }
}

#Preview {
    NavigationStack {
        HomeView()
    }
}
