package com.example.dogbreedsgallery

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object HomeScreen : NavKey

@Serializable
data class DetailScreen(val breedId: Int) : NavKey

@Serializable
data object FavoritesScreen : NavKey