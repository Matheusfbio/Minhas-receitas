package com.br.myreceive.data.repository

import com.br.myreceive.data.dao.RecipeDao
import com.br.myreceive.data.mapper.toDomain
import com.br.myreceive.data.mapper.toEntity
import com.br.myreceive.domain.model.RecipeDomain
import com.br.myreceive.domain.repository.RecipeRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class RecipeRepositoryImpl(private val dao: RecipeDao): RecipeRepository {
    override suspend fun getAll(): List<RecipeDomain> = withContext(Dispatchers.IO) {
        dao.getAll().map { it.toDomain() }
    }

    override suspend fun insert(recipe: RecipeDomain) = withContext(Dispatchers.IO) {
    dao.insert(recipe.toEntity())
    }
}