package com.br.myreceive.domain.usecase

import com.br.myreceive.domain.repository.RecipeRepository

class GetAllRecipesUseCasa constructor(
    private val repository: RecipeRepository
) {
    suspend operator fun invoke() = repository.getAll()
}