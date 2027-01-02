package br.com.mymovieslist.di

import br.com.domain.repository.AuthRepository
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.launchIn
import org.koin.mp.KoinPlatform

/** Opens the session of a `mymovies://session?token=...` link. Only debug builds call this. */
fun openSessionLink(refreshToken: String) {
    KoinPlatform.getKoin().get<AuthRepository>()
        .restoreSession(refreshToken)
        .catch { println("Session link rejected") }
        .launchIn(MainScope())
}
