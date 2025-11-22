package com.pjasoft.recipeapp.data.services

import com.pjasoft.recipeapp.domain.dtos.Prompt
import com.pjasoft.recipeapp.domain.dtos.RecipeDTO
import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.POST


interface RecipeService {
    @POST("recipes/ai-generate")
    suspend fun generateRecipe(@Body prompt: Prompt): RecipeDTO

    @GET("recipes")
    suspend fun getRecipesByUserId(@query("userId") userId:Int) : List<Recipe>

    @POST("recipes")
    suspend fun saveGeneratedRecipe(@Body recipe: Recipe) : Recipe
}