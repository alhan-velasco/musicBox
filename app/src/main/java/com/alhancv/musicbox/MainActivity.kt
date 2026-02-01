package com.alhancv.musicbox

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.lifecycle.ViewModelProvider
import com.alhancv.musicbox.core.di.AppContainer
import com.alhancv.musicbox.features.music.di.MusicModule
import com.alhancv.musicbox.features.music.presentation.screens.MusicScreen
// IMPORTANTE: Asegúrate de que estos imports coincidan con tus paquetes
import com.alhancv.musicbox.features.music.presentation.viewmodels.MusicViewModel
import com.alhancv.musicbox.core.ui.theme.MusicBoxTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val appContainer = AppContainer()
        val musicModule = MusicModule(appContainer)

        // CORRECCIÓN: Usamos el factory del módulo
        val factory = musicModule.provideMusicViewModelFactory()

        // Aquí se resuelven los errores de "Unresolved reference" y "java"
        val viewModel = ViewModelProvider(this, factory)[MusicViewModel::class.java]

        setContent {
            MusicBoxTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    MusicScreen(viewModel = viewModel)
                }
            }
        }
    }
}