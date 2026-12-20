package com.joco.shelfandfeed.data.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.joco.shelfandfeed.data.room.model.Category
import kotlinx.coroutines.flow.Flow

@Dao
interface CategoryDao {
    @Insert
    suspend fun insertCategory(category: Category)

    @Query("SELECT * FROM categories ORDER BY name ASC")
    fun getAllCategories(): Flow<List<Category>>

    @Query("DELETE FROM categories WHERE id = :categoryId")
    suspend fun deleteCategory(categoryId: Int)
}