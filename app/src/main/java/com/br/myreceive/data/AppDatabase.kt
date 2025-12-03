package com.br.myreceive.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.br.myreceive.data.dao.RecipeDao
import com.br.myreceive.data.entity.RecipeEntity

@Database(
    entities = [
        RecipeEntity::class
    ],
    version = 1 
)

abstract class AppDatabase: RoomDatabase() {
    abstract fun recipeDao(): RecipeDao
}