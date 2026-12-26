package com.aramoney.app

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.aramoney.app.domain.model.ThemeMode
import com.aramoney.app.presentation.MainActivityUiState
import com.aramoney.app.presentation.MainViewModel
import com.aramoney.app.presentation.navigation.AraNavGraph
import com.aramoney.app.presentation.theme.AraMoneyTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    companion object {
        const val EXTRA_OPEN_ADD_TRANSACTION = "com.aramoney.app.EXTRA_OPEN_ADD_TRANSACTION"
    }

    private val viewModel: MainViewModel by viewModels()
    private val shouldOpenAddTransaction = mutableStateOf(false)

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        checkIntent(intent)

        // Tahan splash screen bawaan Android sampai preferensi pengguna (DataStore) selesai dibaca
        splashScreen.setKeepOnScreenCondition {
            viewModel.uiState.value is MainActivityUiState.Loading
        }

        setContent {
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            when (val state = uiState) {
                is MainActivityUiState.Loading -> {
                    // Splash screen sistem sedang aktif menutupi layar, tidak me-render rute salah
                }
                is MainActivityUiState.Success -> {
                    val userPreferences = state.userPreferences
                    val isSystemDark = isSystemInDarkTheme()
                    val isDarkTheme = when (userPreferences.themeMode) {
                        ThemeMode.SYSTEM -> isSystemDark
                        ThemeMode.LIGHT -> false
                        ThemeMode.SAKURA_NIGHT -> true
                    }

                    AraMoneyTheme(darkTheme = isDarkTheme) {
                        AraNavGraph(
                            isOnboarded = userPreferences.isOnboarded,
                            initialOpenAddSheet = shouldOpenAddTransaction.value,
                            onAddSheetConsumed = { shouldOpenAddTransaction.value = false }
                        )
                    }
                }
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        checkIntent(intent)
    }

    private fun checkIntent(intent: Intent?) {
        if (intent?.getBooleanExtra(EXTRA_OPEN_ADD_TRANSACTION, false) == true) {
            // Hapus extra agar sheet tidak terbuka ulang saat activity dibuat ulang oleh sistem
            intent.removeExtra(EXTRA_OPEN_ADD_TRANSACTION)
            shouldOpenAddTransaction.value = true
        }
    }
}
