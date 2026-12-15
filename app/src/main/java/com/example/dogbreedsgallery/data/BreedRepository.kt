package com.example.dogbreedsgallery.data

import com.example.dogbreedsgallery.data.local.BreedDao
import com.example.dogbreedsgallery.data.local.BreedEntity
import com.example.dogbreedsgallery.data.remote.RetrofitClient
import kotlinx.coroutines.flow.Flow

class BreedRepository(private val dao: BreedDao) {

    val allBreeds: Flow<List<BreedEntity>> = dao.getAll()
    val favorites: Flow<List<BreedEntity>> = dao.getFavorites()

    suspend fun refresh() {
        val remote = RetrofitClient.api.getBreeds()
        val entities = remote.map { dto ->
            BreedEntity(
                id = dto.id,
                name = dto.name,
                temperament = dto.temperament,
                origin = dto.origin,
                lifeSpan = dto.lifeSpan,
                description = dto.description,
                imageUrl = dto.image?.url ?: "",
                isFavorite = false
            )
        }
        dao.upsertAll(entities)
    }

    suspend fun toggleFavorite(id: Int, current: Boolean) {
        dao.setFavorite(id, !current)
    }

    suspend fun getBreed(id: Int): BreedEntity? = dao.getById(id)
}