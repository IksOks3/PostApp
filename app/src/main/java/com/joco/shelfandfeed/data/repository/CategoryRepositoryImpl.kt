package com.joco.shelfandfeed.data.repository

import com.joco.shelfandfeed.data.room.dao.CategoryDao
import com.joco.shelfandfeed.data.room.model.Category
import com.joco.shelfandfeed.domain.repository.CategoryRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CategoryRepositoryImpl @Inject constructor(
    private val categoryDao: CategoryDao
) : CategoryRepository {

    override fun getAllCategories(): Flow<List<Category>> {
        return categoryDao.getAllCategories()
    }

    override suspend fun insertCategory(category: Category) {
        categoryDao.insertCategory(category)
    }

    override suspend fun deleteCategory(categoryId: Int) {
        categoryDao.deleteCategory(categoryId)
    }
}