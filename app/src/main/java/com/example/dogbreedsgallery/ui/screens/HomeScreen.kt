package com.example.dogbreedsgallery.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.example.dogbreedsgallery.data.local.BreedEntity
import com.example.dogbreedsgallery.ui.BreedViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(vm: BreedViewModel, onBreedClick: (Int) -> Unit, onFavClick: () -> Unit) {
    val state by vm.uiState.collectAsStateWithLifecycle()
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Dog Breeds") },
                actions = { TextButton(onClick = onFavClick) { Text("★") } }
            )
        }
    ) { padding ->
        Column(Modifier.padding(padding)) {
            OutlinedTextField(
                value = state.query,
                onValueChange = vm::onQueryChange,
                label = { Text("Поиск породы") },
                modifier = Modifier.fillMaxWidth().padding(8.dp),
                singleLine = true
            )
            when {
                state.isLoading && state.breeds.isEmpty() -> Box(Modifier.fillMaxSize(), Alignment.Center) { CircularProgressIndicator() }
                state.error != null && state.breeds.isEmpty() -> Box(Modifier.fillMaxSize(), Alignment.Center) { Text("Ошибка: ${state.error}") }
                state.breeds.isEmpty() -> Box(Modifier.fillMaxSize(), Alignment.Center) { Text("Ничего не найдено") }
                else -> PullToRefreshBox(
                    isRefreshing = state.isLoading,
                    onRefresh = { vm.refresh() },
                    modifier = Modifier.fillMaxSize()
                ) {
                    LazyColumn(Modifier.fillMaxSize()) {
                        items(state.breeds, key = { it.id }) { breed ->
                            BreedCard(breed, onClick = { onBreedClick(breed.id) }, onFav = { vm.toggleFavorite(breed) })
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BreedCard(breed: BreedEntity, onClick: () -> Unit, onFav: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth().padding(8.dp), onClick = onClick) {
        Row(Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
            AsyncImage(
                model = breed.imageUrl,
                contentDescription = breed.name,
                modifier = Modifier.size(80.dp)
            )
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(breed.name, style = MaterialTheme.typography.titleMedium)
                Text(breed.temperament.take(60), style = MaterialTheme.typography.bodySmall)
            }
            IconButton(onClick = onFav) {
                Text(if (breed.isFavorite) "★" else "☆")
            }
        }
    }
}