package com.pjasoft.recipeapp.domain.dtos

import kotlinx.serialization.Serializable

@serializable
data class Prompt(
    val ingredients : String
)

