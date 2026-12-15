package com.example.dogbreedsgallery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.dogbreedsgallery.data.BreedRepository
import com.example.dogbreedsgallery.data.local.AppDatabase
import com.example.dogbreedsgallery.ui.BreedViewModel
import com.example.dogbreedsgallery.ui.screens.*
import com.example.dogbreedsgallery.ui.theme.DogBreedsGalleryTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DogBreedsGalleryTheme {
                val db = AppDatabase.getInstance(applicationContext)
                val repo = BreedRepository(db.breedDao())
                val vm: BreedViewModel = viewModel { BreedViewModel(repo) }
                Scaffold(modifier = Modifier.fillMaxSize()) { padding ->
                    MainScreen(vm, Modifier.padding(padding))
                }
            }
        }
    }

    fun viewModel(function: () -> BreedViewModel): BreedViewModel {}
}

@Composable
fun MainScreen(vm: BreedViewModel, modifier: Modifier = Modifier) {
    val backStack = rememberNavBackStack(HomeScreen)
    NavDisplay(
        modifier = modifier,
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<HomeScreen> {
                HomeScreen(vm,
                    onBreedClick = { backStack.add(DetailScreen(it)) },
                    onFavClick = { backStack.add(FavoritesScreen) }
                )
            }
            entry<DetailScreen> { key ->
                DetailScreen(vm, key.breedId, onBack = { backStack.removeLastOrNull() })
            }
            entry<FavoritesScreen> {
                FavoritesScreen(vm,
                    onBreedClick = { backStack.add(DetailScreen(it)) },
                    onBack = { backStack.removeLastOrNull() }
                )
            }
        }
    )
}

@Composable
fun FavoritesScreen(x0: BreedViewModel, onBreedClick: () -> Boolean, onBack: () -> NavKey?) {
    TODO("Not yet implemented")
}

@Composable
fun HomeScreen(x0: BreedViewModel, onBreedClick: () -> Boolean, onFavClick: () -> Boolean) {
    TODO("Not yet implemented")
}