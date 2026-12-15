package com.example.dogbreedsgallery.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface BreedDao {
    @Query("SELECT * FROM breeds ORDER BY name ASC")
    fun getAll(): Flow<List<BreedEntity>>

    @Query("SELECT * FROM breeds WHERE isFavorite = 1 ORDER BY name ASC")
    fun getFavorites(): Flow<List<BreedEntity>>

    @Query("SELECT * FROM breeds WHERE id = :id")
    suspend fun getById(id: Int): BreedEntity?

    @Upsert
    suspend fun upsertAll(breeds: List<BreedEntity>)

    @Query("UPDATE breeds SET isFavorite = :isFav WHERE id = :id")
    suspend fun setFavorite(id: Int, isFav: Boolean)
}