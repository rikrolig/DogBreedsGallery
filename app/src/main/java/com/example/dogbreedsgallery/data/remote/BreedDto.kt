package com.example.dogbreedsgallery.data.remote

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class BreedDto(
    val id: Int,
    val name: String,
    val temperament: String = "",
    val origin: String? = null,
    @SerialName("life_span") val lifeSpan: String = "",
    val description: String? = null,
    val image: BreedImageDto? = null
)

@Serializable
data class BreedImageDto(val url: String)