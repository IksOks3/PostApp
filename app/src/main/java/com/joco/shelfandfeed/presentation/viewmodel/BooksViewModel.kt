package com.joco.shelfandfeed.presentation.viewmodel

import android.database.sqlite.SQLiteException
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.joco.shelfandfeed.data.room.model.Book
import com.joco.shelfandfeed.domain.repository.BookRepository
import com.joco.shelfandfeed.domain.usecase.AddBookUseCase
import com.joco.shelfandfeed.presentation.mapper.toUiModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine

@HiltViewModel
class BooksViewModel @Inject constructor(
    private val bookRepository: BookRepository,
    private val addBookUseCase: AddBookUseCase
) : ViewModel() {

    private enum class SortOrder {
        DEFAULT, ASC, DESC
    }

    private val sortOrder = MutableStateFlow(SortOrder.DEFAULT)
    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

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
                addBookUseCase(book)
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
    val books = combine(searchQuery, sortOrder) { query, order ->
        query.trim() to order
    }
        .flatMapLatest { (query, order) ->
            if (query.isEmpty()) {
                when (order) {
                    SortOrder.DEFAULT -> bookRepository.getAllBooks()
                    SortOrder.ASC -> bookRepository.getBooksByTitleAsc()
                    SortOrder.DESC -> bookRepository.getBooksByTitleDesc()
                }
            } else {
                val ascending = when (order) {
                    SortOrder.DEFAULT -> null
                    SortOrder.ASC -> true
                    SortOrder.DESC -> false
                }

                bookRepository.searchBooks(query, ascending)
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