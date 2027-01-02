package br.com.mymovieslist.di

import br.com.mymovieslist.data.session.SessionStorage
import org.koin.core.module.Module
import org.koin.dsl.module
import platform.Foundation.NSUserDefaults

private const val REFRESH_TOKEN = "refresh_token"

internal actual val sessionStorageModule: Module = module {
    single<SessionStorage> { UserDefaultsSessionStorage() }
}

private class UserDefaultsSessionStorage : SessionStorage {
    private val defaults = NSUserDefaults.standardUserDefaults

    override var refreshToken: String?
        get() = defaults.stringForKey(REFRESH_TOKEN)
        set(value) = defaults.setObject(value, REFRESH_TOKEN)
}
