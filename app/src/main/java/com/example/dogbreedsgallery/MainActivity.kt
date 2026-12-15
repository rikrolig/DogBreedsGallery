package com.example.dogbreedsgallery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.dogbreedsgallery.data.BreedRepository
import com.example.dogbreedsgallery.data.local.AppDatabase
import com.example.dogbreedsgallery.ui.BreedViewModel
import com.example.dogbreedsgallery.ui.screens.DetailScreen
import com.example.dogbreedsgallery.ui.screens.FavoritesScreen
import com.example.dogbreedsgallery.ui.screens.HomeScreen
import com.example.dogbreedsgallery.ui.theme.DogBreedsGalleryTheme

// Алиасы для ключей навигации, чтобы не путать с функциями экранов
import com.example.dogbreedsgallery.HomeScreen as HomeKey
import com.example.dogbreedsgallery.DetailScreen as DetailKey
import com.example.dogbreedsgallery.FavoritesScreen as FavKey

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DogBreedsGalleryTheme {
                val db = AppDatabase.getInstance(applicationContext)
                val repo = BreedRepository(db.breedDao())
                val vm: BreedViewModel = viewModel(
                    factory = object : ViewModelProvider.Factory {
                        override fun <T : ViewModel> create(modelClass: Class<T>): T {
                            return BreedViewModel(repo) as T
                        }
                    }
                )
                Scaffold(modifier = Modifier.fillMaxSize()) { padding ->
                    MainScreen(vm, Modifier.padding(padding))
                }
            }
        }
    }
}

@Composable
fun MainScreen(vm: BreedViewModel, modifier: Modifier = Modifier) {
    val backStack = rememberNavBackStack(HomeKey)
    NavDisplay(
        modifier = modifier,
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<HomeKey> {
                HomeScreen(
                    vm = vm,
                    onBreedClick = { id -> backStack.add(DetailKey(id)) },
                    onFavClick = { backStack.add(FavKey) }
                )
            }
            entry<DetailKey> { key ->
                DetailScreen(
                    vm = vm,
                    breedId = key.breedId,
                    onBack = { backStack.removeLastOrNull() }
                )
            }
            entry<FavKey> {
                FavoritesScreen(
                    vm = vm,
                    onBreedClick = { id -> backStack.add(DetailKey(id)) },
                    onBack = { backStack.removeLastOrNull() }
                )
            }
        }
    )
}