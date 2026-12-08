package com.joco.zadatak4.presentation.ui.book

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.joco.zadatak4.presentation.viewmodel.BooksViewModel

@Composable
fun AddBookScreen(
    onBack: () -> Unit,
    viewModel: BooksViewModel = hiltViewModel()
) {
    BackHandler(onBack = onBack)

    var title by rememberSaveable { mutableStateOf("") }
    var author by rememberSaveable { mutableStateOf("") }
    var genre by rememberSaveable { mutableStateOf("") }
    var year by rememberSaveable { mutableStateOf("") }
    var description by rememberSaveable { mutableStateOf("") }

    var isSaving by remember { mutableStateOf(false) }
    var saveError by remember { mutableStateOf(false) }
    val parsedYear = year.trim().toIntOrNull()

    Column {
        Text("Dodaj knjigu")

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Naslov") }
        )

        OutlinedTextField(
            value = author,
            onValueChange = { author = it },
            label = { Text("Autor") }
        )

        OutlinedTextField(
            value = genre,
            onValueChange = { genre = it },
            label = { Text("Žanr") }
        )

        OutlinedTextField(
            value = year,
            onValueChange = { year = it },
            label = { Text("Godina") }
        )

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Opis") }
        )

        TextButton(onClick = onBack) {
            Text("Nazad")
        }

        Button(
            enabled = !isSaving &&
                    title.isNotBlank() &&
                    author.isNotBlank() &&
                    genre.isNotBlank() &&
                    parsedYear != null,
            onClick = {
                val validYear = parsedYear ?: return@Button
                isSaving = true
                saveError = false

                viewModel.addBook(
                    title = title.trim(),
                    author = author.trim(),
                    genre = genre.trim(),
                    year = validYear,
                    description = description.trim(),
                    onSaved = onBack,
                    onError = {
                        isSaving = false
                        saveError = true
                    }
                )
            }
        ) {
            Text(if (isSaving) "Spremanje…" else "Spremi")
        }

        if (saveError) {
            Text("Knjiga nije spremljena. Pokušaj ponovo.")
        }
    }
}