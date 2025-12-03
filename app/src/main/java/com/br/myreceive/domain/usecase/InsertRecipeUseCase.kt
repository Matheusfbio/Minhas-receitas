package com.br.myreceive.domain.usecase

import com.br.myreceive.domain.model.RecipeDomain
import com.br.myreceive.domain.repository.RecipeRepository

class InsertRecipeUseCase constructor(
    private val repository: RecipeRepository
) {
    suspend operator fun invoke(recipe: RecipeDomain) = repository.insert(recipe)
}