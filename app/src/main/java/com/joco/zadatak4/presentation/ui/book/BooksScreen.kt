package com.joco.zadatak4.presentation.ui.book

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.joco.zadatak4.presentation.viewmodel.BooksViewModel
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue

@Composable
fun BookScreen(
    viewModel: BooksViewModel = hiltViewModel()
) {
    val books by viewModel.books.collectAsStateWithLifecycle()
    var availabilityError by rememberSaveable { mutableStateOf(false) }
    var showAddBook by rememberSaveable { mutableStateOf(false) }
    var deleteError by rememberSaveable { mutableStateOf(false) }

    if (showAddBook) {
        AddBookScreen(onBack = { showAddBook = false })
        return
    }

    Column {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Naša aplikacija", style = MaterialTheme.typography.titleLarge)

            Button(onClick = { showAddBook = true }) {
                Text("+")
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Spisak knjiga",
                style = MaterialTheme.typography.titleLarge
            )

            OutlinedButton(onClick = { viewModel.toggleSortOrder() }) {
                Text("Sortiraj po naslovu ↕")
            }
        }
        if (availabilityError) {
            Text("Promjena dostupnosti nije spremljena.")
        }

        if (deleteError) {
            Text("Knjiga nije obrisana. Pokušaj ponovo.")
        }

        if (books.isEmpty()) {
            Text("Nema knjiga")
        } else {
            LazyColumn {
                items(books, key = { book -> book.id }) { book ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(book.title)
                            Text(book.author)
                            Text(if (book.isAvailable) "Dostupna" else "Nije dostupna")
                        }

                        IconButton(onClick = {
                            availabilityError = false
                            viewModel.updateAvailability(
                                bookId = book.id,
                                isAvailable = !book.isAvailable,
                                onError = { availabilityError = true }
                            )
                        }) {
                            Icon(
                                imageVector = Icons.Default.Edit,
                                contentDescription = "Promijeni dostupnost knjige ${book.title}"
                            )
                        }
                        IconButton(onClick = {
                            deleteError = false
                            viewModel.deleteBook(book.id) {
                                deleteError = true
                            }
                        }) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Obriši knjigu ${book.title}",
                                tint = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            }
        }
    }
}