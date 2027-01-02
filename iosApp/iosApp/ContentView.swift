import ComposeApp
import SwiftUI

struct ComposeView: UIViewControllerRepresentable {
    func makeUIViewController(context: Context) -> UIViewController {
        MainViewControllerKt.MainViewController()
    }

    func updateUIViewController(_ uiViewController: UIViewController, context: Context) {}
}

struct ContentView: View {
    var body: some View {
        ComposeView()
            .ignoresSafeArea(.all)
            #if DEBUG
            // Lets the end-to-end tests start with a session: mymovies://session?token=...
            .onOpenURL { url in
                let items = URLComponents(url: url, resolvingAgainstBaseURL: false)?.queryItems
                if let token = items?.first(where: { $0.name == "token" })?.value {
                    SessionLinkKt.openSessionLink(refreshToken: token)
                }
            }
            #endif
    }
}
