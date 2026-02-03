package com.example.worldt20.data.models

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class TeamDto(
    @SerialName("flag")
    val flag: String,
    @SerialName("name")
    val name: String,
    @SerialName("id")
    val id: Int
)
