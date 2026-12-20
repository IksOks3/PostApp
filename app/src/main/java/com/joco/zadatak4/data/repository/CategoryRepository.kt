package com.joco.zadatak4.domain.repository

import com.joco.zadatak4.data.room.model.Category
import kotlinx.coroutines.flow.Flow

interface CategoryRepository {
    fun getAllCategories(): Flow<List<Category>>
    suspend fun insertCategory(category: Category)
    suspend fun deleteCategory(categoryId: Int)
}