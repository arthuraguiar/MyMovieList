package br.com.mymovieslist.presentation

import android.content.pm.ApplicationInfo
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.view.WindowCompat
import br.com.mymovieslist.di.openSessionLink

internal class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        enableEdgeToEdge()
        setContent {
            MyMoviesApp()
        }
        if (savedInstanceState == null) openDebugSessionLink()
    }

    // Exported activity: in a release build any app could send this link and swap the account.
    private fun openDebugSessionLink() {
        val isDebuggable = applicationInfo.flags and ApplicationInfo.FLAG_DEBUGGABLE != 0
        if (isDebuggable) intent.data?.getQueryParameter("token")?.let(::openSessionLink)
    }
}
