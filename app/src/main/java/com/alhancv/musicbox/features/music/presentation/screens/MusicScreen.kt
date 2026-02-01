package com.alhancv.musicbox.features.music.presentation.screens
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.alhancv.musicbox.presentation.components.ArtistCard
import com.alhancv.musicbox.features.music.presentation.viewmodels.MusicViewModel

@Composable
fun MusicScreen(viewModel: MusicViewModel) {
    var query by remember { mutableStateOf("") }
    val state by viewModel.uiState.collectAsState()

    Column(Modifier.padding(16.dp)) {
        OutlinedTextField(value = query, onValueChange = { query = it },
            label = { Text("Buscar artista") }, modifier = Modifier.fillMaxWidth())
        Button(onClick = { viewModel.searchSimilarArtists(query) }, Modifier.fillMaxWidth()) { Text("Descubrir") }

        if (state.isLoading) LinearProgressIndicator(Modifier.fillMaxWidth())

        LazyVerticalGrid(columns = GridCells.Fixed(2)) {
            items(state.artists) { ArtistCard(it) }
        }
    }
}