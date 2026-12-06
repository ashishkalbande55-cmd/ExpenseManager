//
// Created by Ashish Rahul Kalbande on 04/12/26.
//

import Foundation

enum ExpenseCategory: String, CaseIterable, Identifiable {
    case food = "Food"
    case transport = "Transport"
    case bills = "Bills"
    case shopping = "Shopping"
    case health = "Health"
    case other = "Other"

    var id: String { rawValue }

    var icon: String {
        switch self {
        case .food: return "fork.knife"
        case .transport: return "car.fill"
        case .bills: return "receipt"
        case .shopping: return "cart"
        case .health: return "cross.case"
        case .other: return "square.grid.2x2"
        }
    }
}
