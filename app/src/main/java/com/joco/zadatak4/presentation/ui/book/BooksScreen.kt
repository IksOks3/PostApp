package com.joco.zadatak4.presentation.ui.book

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.joco.zadatak4.presentation.viewmodel.BooksViewModel
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text

@Composable
fun BookScreen(
    viewModel: BooksViewModel = hiltViewModel()
){
    val books by viewModel.books.collectAsStateWithLifecycle()

    if (books.isEmpty()) {
        Text("Nema knjiga")
    } else {
        LazyColumn {
            items(books, key = { book -> book.id }) { book ->
                Column {
                    Text(book.title)
                    Text(book.author)
                }
            }
        }
    }
}