package com.joco.zadatak4.presentation.viewmodel

import android.database.sqlite.SQLiteException
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.joco.zadatak4.data.room.model.Book
import com.joco.zadatak4.domain.repository.BookRepository
import com.joco.zadatak4.presentation.mapper.toUiModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BooksViewModel @Inject constructor(
    private val bookRepository: BookRepository
) : ViewModel() {

    private enum class SortOrder {
        DEFAULT, ASC, DESC
    }

    private val sortOrder = MutableStateFlow(SortOrder.DEFAULT)

    fun toggleSortOrder() {
        sortOrder.value = when (sortOrder.value) {
            SortOrder.DEFAULT -> SortOrder.ASC
            SortOrder.ASC -> SortOrder.DESC
            SortOrder.DESC -> SortOrder.ASC
        }
    }

    fun addBook(
        title: String,
        author: String,
        genre: String,
        year: Int,
        description: String,
        onSaved: () -> Unit,
        onError: () -> Unit
    ) {
        viewModelScope.launch {
            val book = Book(
                title = title,
                author = author,
                genre = genre,
                year = year,
                description = description
            )

            try {
                bookRepository.insertBook(book)
            } catch (_: SQLiteException) {
                onError()
                return@launch
            }

            onSaved()
        }
    }

    fun updateAvailability(
        bookId: Int,
        isAvailable: Boolean,
        onError: () -> Unit
    ) {
        viewModelScope.launch {
            try {
                bookRepository.updateAvailability(bookId, isAvailable)
            } catch (_: SQLiteException) {
                onError()
            }
        }
    }

    fun deleteBook(bookId: Int, onError: () -> Unit) {
        viewModelScope.launch {
            try {
                bookRepository.deleteBook(bookId)
            } catch (_: SQLiteException) {
                onError()
            }
        }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    val books = sortOrder
        .flatMapLatest { order ->
            when (order) {
                SortOrder.DEFAULT -> bookRepository.getAllBooks()
                SortOrder.ASC -> bookRepository.getBooksByTitleAsc()
                SortOrder.DESC -> bookRepository.getBooksByTitleDesc()
            }
        }
        .map { booksFromDatabase ->
            booksFromDatabase.map { book -> book.toUiModel() }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )
}