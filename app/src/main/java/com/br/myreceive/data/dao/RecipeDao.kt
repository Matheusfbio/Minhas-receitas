package com.br.myreceive.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.br.myreceive.data.entity.RecipeEntity

@Dao
interface RecipeDao {
    @Query("SELECT * FROM recipe")
    fun getAll(): List<RecipeEntity>

    @Insert
    fun insert(recipe: RecipeEntity)
}