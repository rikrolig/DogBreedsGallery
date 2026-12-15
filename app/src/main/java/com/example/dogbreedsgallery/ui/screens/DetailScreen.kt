package com.example.dogbreedsgallery.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.example.dogbreedsgallery.ui.BreedViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(vm: BreedViewModel, breedId: Int, onBack: () -> Unit) {
    val state by vm.uiState.collectAsStateWithLifecycle()
    val breed = state.breeds.find { it.id == breedId }
    Scaffold(topBar = {
        TopAppBar(
            title = { Text(breed?.name ?: "Детали") },
            navigationIcon = { TextButton(onClick = onBack) { Text("←") } }
        )
    }) { padding ->
        if (breed == null) {
            Box(Modifier.padding(padding).fillMaxSize(), Alignment.Center) {
                Text("Не найдено")
            }
        } else {
            Column(Modifier.padding(padding).padding(16.dp)) {
                AsyncImage(
                    model = breed.imageUrl,
                    contentDescription = breed.name,
                    modifier = Modifier.fillMaxWidth().height(250.dp)
                )
                Spacer(Modifier.height(16.dp))
                Text(breed.name, style = MaterialTheme.typography.headlineMedium)
                Spacer(Modifier.height(8.dp))
                Text("Темперамент: ${breed.temperament}")
                Text("Происхождение: ${breed.origin ?: "—"}")
                Text("Жизнь: ${breed.lifeSpan}")
                Spacer(Modifier.height(8.dp))
                Text(breed.description ?: "Нет описания")
                Spacer(Modifier.height(16.dp))
                Button(onClick = { vm.toggleFavorite(breed) }, modifier = Modifier.fillMaxWidth()) {
                    Text(if (breed.isFavorite) "Убрать из избранного" else "В избранное")
                }
            }
        }
    }
}