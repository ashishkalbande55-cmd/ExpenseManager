import SwiftUI
import SharedLogic

@main
struct ExpenseManagerApp: App {

    init() {
        InitKoinIosKt.doInitKoinIos()
    }

    var body: some Scene {
        WindowGroup {
            NavigationStack {
                HomeView()
            }
        }
    }
}
