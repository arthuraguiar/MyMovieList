package br.com.mymovieslist.di

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import br.com.mymovieslist.data.session.SessionStorage
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.Module
import org.koin.dsl.module

private const val REFRESH_TOKEN = "refresh_token"

internal actual val sessionStorageModule: Module = module {
    single<SessionStorage> {
        PreferencesSessionStorage(
            androidContext().getSharedPreferences("session", Context.MODE_PRIVATE)
        )
    }
}

private class PreferencesSessionStorage(
    private val preferences: SharedPreferences,
) : SessionStorage {
    override var refreshToken: String?
        get() = preferences.getString(REFRESH_TOKEN, null)
        set(value) = preferences.edit { putString(REFRESH_TOKEN, value) }
}
