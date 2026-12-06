//
// Created by Ashish Rahul Kalbande on 04/12/26.
//

import SwiftUI
import SharedLogic

@MainActor
final class HomeViewModelWrapper: ObservableObject {

    @Published private(set) var uiState: HomeUiState

    private let viewModel: HomeViewModel
    private var observer: HomeUiStateObserver?

    init(viewModel: HomeViewModel = KoinHelper().getHomeViewModel()) {
        self.viewModel = viewModel
        self.uiState = (viewModel.uiState.value as? HomeUiState) ?? HomeUiState(
            isLoading: true,
            totalBalance: 0,
            totalIncome: 0,
            totalExpenses: 0,
            transactions: [],
            error: nil
        )

        self.observer = HomeUiStateObserver(viewModel: viewModel) { [weak self] newState in
            DispatchQueue.main.async {
                self?.uiState = newState
            }
        }
        self.observer?.start()
    }

    func addTransaction(
        amount: Int64,
        title: String,
        type: TransactionType,
        category: String,
        paymentMode: String,
        dateMillis: Int64,
        notes: String?
    ) {
        viewModel.addTransaction(
            amount: amount,
            title: title,
            type: type,
            category: category,
            paymentMode: paymentMode,
            dateMillis: dateMillis,
            notes: notes
        )
    }

    func addIncome(amount: Int64, title: String) {
        viewModel.addIncome(amount: amount, title: title, transactionType: TransactionType.income)
    }

    func deleteTransaction(id: String) {
        viewModel.deleteTransaction(id: id)
    }

    deinit {
        observer?.stop()
    }
}
