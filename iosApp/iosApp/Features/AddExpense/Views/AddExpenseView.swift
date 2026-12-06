//
// Created by Ashish Rahul Kalbande on 04/12/26.
//

import SwiftUI

struct AddExpenseView: View {

    // Navigation callbacks
    let onBackClick: () -> Void

    // Save callback
    let onSaveClick: (
        _ amount: String,
        _ title: String,
        _ category: String,
        _ paymentMode: String,
        _ dateMillis: Int64,
        _ notes: String
    ) -> Void

    // UI State
    @State private var amount = ""
    @State private var title = ""
    @State private var selectedCategory = ExpenseCategory.food
    @State private var selectedPaymentMode = PaymentMode.upi
    @State private var selectedDate = Date()
    @State private var notes = ""
    @State private var showDatePicker = false

    private let tealPrimary = Color(
        red: 11 / 255,
        green: 83 / 255,
        blue: 110 / 255
    )

    private let tealContainer = Color(
        red: 205 / 255,
        green: 229 / 255,
        blue: 238 / 255
    )

    var body: some View {
        VStack(spacing: 0) {

            // Header
            HStack {
                Button(action: onBackClick) {
                    Image(systemName: "arrow.left")
                        .font(.system(size: 20))
                        .foregroundStyle(.primary)
                }

                Text("Add Expense")
                    .font(.system(size: 20, weight: .medium))

                Spacer()
            }
            .padding()
            .background(Color(red: 0.945, green: 0.953, blue: 0.965))

            // Form
            ScrollView {
                VStack(alignment: .leading, spacing: 20) {

                    // Amount
                    HStack(spacing: 4) {
                        Text("₹")
                            .font(.system(size: 52))

                        TextField("0", text: $amount)
                            .font(.system(size: 52))
                            .keyboardType(.decimalPad)
                            .onChange(of: amount) { newValue in
                                let valid = newValue.range(
                                    of: #"^\d*\.?\d{0,2}$"#,
                                    options: .regularExpression
                                ) != nil

                                if !valid {
                                    amount = String(newValue.dropLast())
                                }
                            }
                    }
                    .padding(.vertical, 8)

                    // Title
                    VStack(alignment: .leading, spacing: 6) {
                        Text("Title")
                            .font(.caption)
                            .foregroundStyle(.secondary)

                        TextField("e.g., Lunch at Cafe", text: $title)
                            .textFieldStyle(.roundedBorder)
                    }

                    // Category
                    VStack(alignment: .leading, spacing: 10) {
                        Text("Category")
                            .font(.headline)

                        ScrollView(.horizontal, showsIndicators: false) {
                            HStack(spacing: 8) {
                                ForEach(ExpenseCategory.allCases) { category in
                                    let isSelected = selectedCategory == category

                                    Button {
                                        selectedCategory = category
                                    } label: {
                                        HStack(spacing: 6) {
                                            Image(systemName: category.icon)

                                            Text(category.rawValue)

                                            if isSelected {
                                                Image(systemName: "checkmark")
                                            }
                                        }
                                        .font(.system(size: 13))
                                        .padding(.horizontal, 12)
                                        .padding(.vertical, 10)
                                        .background(
                                            isSelected
                                                ? tealContainer
                                                : Color.clear
                                        )
                                        .foregroundStyle(
                                            isSelected
                                                ? Color(red: 7 / 255, green: 54 / 255, blue: 72 / 255)
                                                : .primary
                                        )
                                        .clipShape(Capsule())
                                        .overlay {
                                            Capsule()
                                                .stroke(
                                                    Color.gray.opacity(0.3),
                                                    lineWidth: 1
                                                )
                                        }
                                    }
                                    .buttonStyle(.plain)
                                }
                            }
                        }
                    }

                    // Payment Mode
                    VStack(alignment: .leading, spacing: 10) {
                        Text("Payment Mode")
                            .font(.headline)

                        HStack(spacing: 4) {
                            ForEach(PaymentMode.allCases) { mode in
                                let isSelected = selectedPaymentMode == mode

                                Button {
                                    selectedPaymentMode = mode
                                } label: {
                                    Text(mode.rawValue)
                                        .font(.system(size: 12, weight: .medium))
                                        .frame(maxWidth: .infinity)
                                        .padding(.vertical, 12)
                                        .background(
                                            isSelected
                                                ? tealContainer
                                                : Color.clear
                                        )
                                        .foregroundStyle(.primary)
                                        .clipShape(RoundedRectangle(cornerRadius: 8))
                                }
                                .buttonStyle(.plain)
                            }
                        }
                        .padding(4)
                        .background(Color.gray.opacity(0.10))
                        .clipShape(RoundedRectangle(cornerRadius: 12))
                    }

                    // Date
                    VStack(alignment: .leading, spacing: 8) {
                        Text("Date")
                            .font(.headline)

                        Button {
                            showDatePicker = true
                        } label: {
                            HStack {
                                Text(
                                    selectedDate.formatted(
                                        date: .abbreviated,
                                        time: .omitted
                                    )
                                )
                                .foregroundStyle(.primary)

                                Spacer()

                                Image(systemName: "calendar")
                                    .foregroundStyle(.secondary)
                            }
                            .padding()
                            .background(Color.white)
                            .clipShape(RoundedRectangle(cornerRadius: 12))
                            .overlay {
                                RoundedRectangle(cornerRadius: 12)
                                    .stroke(Color.gray.opacity(0.3))
                            }
                        }
                        .buttonStyle(.plain)
                    }

                    // Notes
                    VStack(alignment: .leading, spacing: 8) {
                        Text("Notes")
                            .font(.headline)

                        TextField(
                            "Add notes (optional)",
                            text: $notes,
                            axis: .vertical
                        )
                        .lineLimit(3...5)
                        .padding()
                        .background(Color.white)
                        .clipShape(RoundedRectangle(cornerRadius: 12))
                        .overlay {
                            RoundedRectangle(cornerRadius: 12)
                                .stroke(Color.gray.opacity(0.3))
                        }
                    }
                }
                .padding(20)
            }
        }
        .background(Color(red: 0.976, green: 0.980, blue: 0.984))

        // Save Button
        .safeAreaInset(edge: .bottom) {
            Button {
                let dateMillis = Int64(
                    selectedDate.timeIntervalSince1970 * 1000
                )

                onSaveClick(
                    amount,
                    title,
                    selectedCategory.rawValue,
                    selectedPaymentMode.rawValue,
                    dateMillis,
                    notes
                )
            } label: {
                Text("Save Expense")
                    .font(.system(size: 16, weight: .semibold))
                    .foregroundStyle(.white)
                    .frame(maxWidth: .infinity)
                    .frame(height: 54)
                    .background(tealPrimary)
                    .clipShape(Capsule())
            }
            .padding(.horizontal, 20)
            .padding(.vertical, 14)
            .background(Color(red: 0.976, green: 0.980, blue: 0.984))
        }

        // Date Picker Sheet
        .sheet(isPresented: $showDatePicker) {
            NavigationStack {
                DatePicker(
                    "Select Date",
                    selection: $selectedDate,
                    displayedComponents: .date
                )
                .datePickerStyle(.graphical)
                .padding()
                .toolbar {
                    ToolbarItem(placement: .cancellationAction) {
                        Button("Cancel") {
                            showDatePicker = false
                        }
                    }

                    ToolbarItem(placement: .confirmationAction) {
                        Button("OK") {
                            showDatePicker = false
                        }
                    }
                }
            }
            .presentationDetents([.medium, .large])
        }
    }
}
