package br.com.mymovieslist.data.session

// shortcut: plain app-private storage, move to Keychain/Keystore when the account protects real data.
internal interface SessionStorage {
    var refreshToken: String?
}
