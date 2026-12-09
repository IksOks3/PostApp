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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Surface
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Person
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.TextButton

@Composable
fun BookScreen(
    viewModel: BooksViewModel = hiltViewModel()
) {
    val books by viewModel.books.collectAsStateWithLifecycle()
    var selectedBookId by rememberSaveable { mutableStateOf<Int?>(null) }
    val selectedBook = books.firstOrNull { it.id == selectedBookId }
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
                    val statusText = if (book.isAvailable) "Dostupna" else "Nije dostupna"
                    val statusBackground = if (book.isAvailable) {
                        Color(0xFFDDF4E2)
                    } else {
                        Color(0xFFFCE1E3)
                    }
                    val statusColor = if (book.isAvailable) {
                        Color(0xFF176B36)
                    } else {
                        Color(0xFF9B2430)
                    }

                    Card(
                        onClick = { selectedBookId = book.id },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 6.dp),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(start = 16.dp, end = 4.dp, top = 12.dp, bottom = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(book.title, style = MaterialTheme.typography.titleMedium)
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Person,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp),
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Text(book.author, style = MaterialTheme.typography.bodyMedium)
                                }

                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.DateRange,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp),
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Text("${book.year} · ${book.genre}", style = MaterialTheme.typography.bodyMedium)
                                }

                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = statusBackground,
                                    contentColor = statusColor
                                ) {
                                    Text(
                                        text = statusText,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                }
                            }

                            IconButton(onClick = {
                                availabilityError = false
                                viewModel.updateAvailability(book.id, !book.isAvailable) {
                                    availabilityError = true
                                }
                            }) {
                                Icon(Icons.Default.Edit, "Promijeni dostupnost knjige ${book.title}")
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
    if (selectedBook != null) {
        AlertDialog(
            onDismissRequest = { selectedBookId = null },
            title = { Text(selectedBook.title) },
            text = {
                Column(
                    modifier = Modifier.verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(selectedBook.author)
                    Text(selectedBook.description.ifBlank { "Opis nije unesen." })
                }
            },
            confirmButton = {
                TextButton(onClick = { selectedBookId = null }) {
                    Text("Zatvori")
                }
            }
        )
    }
}