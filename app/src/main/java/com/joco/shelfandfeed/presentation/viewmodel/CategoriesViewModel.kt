package com.joco.shelfandfeed.presentation.viewmodel

import android.database.sqlite.SQLiteException
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.joco.shelfandfeed.data.room.model.Category
import com.joco.shelfandfeed.domain.repository.CategoryRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CategoriesViewModel @Inject constructor(
    private val categoryRepository: CategoryRepository
) : ViewModel() {

    val categories = categoryRepository.getAllCategories().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList()
    )

    fun addCategory(
        name: String,
        onSaved: () -> Unit,
        onError: () -> Unit
    ) {
        val categoryName = name.trim()
        if (categoryName.isEmpty()) {
            onError()
            return
        }

        viewModelScope.launch {
            try {
                categoryRepository.insertCategory(Category(name = categoryName))
            } catch (_: SQLiteException) {
                onError()
                return@launch
            }

            onSaved()
        }
    }

    fun deleteCategory(categoryId: Int, onError: () -> Unit) {
        viewModelScope.launch {
            try {
                categoryRepository.deleteCategory(categoryId)
            } catch (_: SQLiteException) {
                onError()
            }
        }
    }
}