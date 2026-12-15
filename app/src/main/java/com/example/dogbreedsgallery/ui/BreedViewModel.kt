package com.example.dogbreedsgallery.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dogbreedsgallery.data.BreedRepository
import com.example.dogbreedsgallery.data.local.BreedEntity
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class BreedUiState(
    val breeds: List<BreedEntity> = emptyList(),
    val favorites: List<BreedEntity> = emptyList(),
    val query: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
)

class BreedViewModel(private val repo: BreedRepository) : ViewModel() {

    private val _query = MutableStateFlow("")
    private val _isLoading = MutableStateFlow(false)
    private val _error = MutableStateFlow<String?>(null)

    val uiState: StateFlow<BreedUiState> = combine(
        repo.allBreeds, repo.favorites, _query, _isLoading, _error
    ) { all, favs, q, loading, err ->
        val filtered = if (q.isBlank()) all else all.filter {
            it.name.contains(q, ignoreCase = true)
        }
        BreedUiState(filtered, favs, q, loading, err)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), BreedUiState())

    init { refresh() }

    fun onQueryChange(q: String) { _query.value = q }

    fun refresh() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try { repo.refresh() }
            catch (e: Exception) { _error.value = e.message ?: "Ошибка загрузки" }
            finally { _isLoading.value = false }
        }
    }

    fun toggleFavorite(breed: BreedEntity) {
        viewModelScope.launch { repo.toggleFavorite(breed.id, breed.isFavorite) }
    }
}