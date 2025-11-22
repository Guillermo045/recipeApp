package com.pjasoft.recipeapp.ui.viewmodels

import androidx.lifecycle.ViewModel
import com.pjasoft.recipeapp.data.KtorfitClient

class RecipeViewModel {

    val userId = 2
    val recipeService = KtorfitClient.createRecipeService()
    val recipes by mutableStateOf<List<Recipe>>(listOf())
    init {
        getRecipes()
    }

    fun generateREcipe(prompt: Prompt){
        viewModelScope.launch {
            try {
                val result = resipeSerive.generateRecipe(prompt)
                println(result.toString())
            }
            cathc (e: Exception){
                println(e.toString())
            }
            val result = recupeService.generateRecipe(prompt)
        }
    }
}

fun getRecipes(){
    viewModelScope.launch {
        try{
            val result = recipeService.getRecipesBySuerId(userId)
            recipes = result.takeLast(5).reversed()
            println(result.toString())
        }
        catch (e: Exception){
            println(e.toString())
        }
    }
}