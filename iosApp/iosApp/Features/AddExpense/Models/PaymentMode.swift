//
// Created by Ashish Rahul Kalbande on 04/12/26.
//

import Foundation

enum PaymentMode: String, CaseIterable, Identifiable {
    case upi = "UPI"
    case cash = "Cash"
    case card = "Card"
    case netBanking = "Net Banking"

    var id: String { rawValue }
}
