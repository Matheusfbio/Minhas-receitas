package com.br.myreceive.data.mapper

import com.br.myreceive.data.entity.RecipeEntity
import com.br.myreceive.domain.model.RecipeDomain

fun RecipeDomain.toEntity() = RecipeEntity(
    id = id,
    title = title,
)

fun RecipeEntity.toDomain() = RecipeDomain(
    id = id,
    title = title,
)