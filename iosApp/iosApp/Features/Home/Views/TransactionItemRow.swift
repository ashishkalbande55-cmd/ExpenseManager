//
// Created by Ashish Rahul Kalbande on 05/12/26.
//

import SwiftUI

struct TransactionItemRow: View {
    let item: TransactionItemUiModel
    var onDeleteClick: (() -> Void)? = nil

    var body: some View {
        HStack(spacing: 14) {
            ZStack {
                Circle()
                    .fill(item.iconBgColor)
                    .frame(width: 48, height: 48)

                Image(systemName: item.iconName)
                    .font(.system(size: 20, weight: .medium))
                    .foregroundColor(item.iconTintColor)
            }

            VStack(alignment: .leading, spacing: 3) {
                Text(item.title)
                    .font(.system(size: 16, weight: .semibold))
                    .foregroundColor(Color(red: 30/255, green: 41/255, blue: 59/255))

                Text("\(item.category) • \(item.paymentMode)")
                    .font(.system(size: 13))
                    .foregroundColor(Color(red: 100/255, green: 116/255, blue: 139/255))
            }

            Spacer()

            VStack(alignment: .trailing, spacing: 3) {
                Text(item.amount)
                    .font(.system(size: 16, weight: .bold))
                    .foregroundColor(item.isIncome ? Color(red: 0/255, green: 176/255, blue: 116/255) : Color(red: 30/255, green: 41/255, blue: 59/255))

                Text(item.date)
                    .font(.system(size: 11))
                    .foregroundColor(Color(red: 148/255, green: 163/255, blue: 184/255))
            }

            if let onDeleteClick = onDeleteClick {
                Button(action: onDeleteClick) {
                    Image(systemName: "trash")
                        .font(.system(size: 16, weight: .regular))
                        .foregroundColor(Color(red: 148/255, green: 163/255, blue: 184/255))
                        .padding(4)
                }
                .buttonStyle(.plain)
            }
        }
    }
}
