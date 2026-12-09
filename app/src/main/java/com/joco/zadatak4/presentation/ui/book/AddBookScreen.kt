package com.joco.zadatak4.presentation.ui.book

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.joco.zadatak4.presentation.viewmodel.BooksViewModel

@Composable
fun AddBookScreen(
    onBack: () -> Unit,
    viewModel: BooksViewModel = hiltViewModel()
) {
    var title by rememberSaveable { mutableStateOf("") }
    var author by rememberSaveable { mutableStateOf("") }
    var genre by rememberSaveable { mutableStateOf("") }
    var year by rememberSaveable { mutableStateOf("") }
    var description by rememberSaveable { mutableStateOf("") }

    var isSaving by remember { mutableStateOf(false) }
    var saveError by remember { mutableStateOf(false) }

    val parsedYear = year.trim().toIntOrNull()
    val canSave = !isSaving &&
            title.isNotBlank() &&
            author.isNotBlank() &&
            genre.isNotBlank() &&
            parsedYear != null

    BackHandler {
        if (!isSaving) onBack()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Button(
            onClick = onBack,
            enabled = !isSaving,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF93C8EF),
                contentColor = Color(0xFF123B63)
            )
        ) {
            Text("← Nazad")
        }

        Text(
            text = "Dodaj knjigu",
            style = MaterialTheme.typography.headlineSmall
        )

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Naslov") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            enabled = !isSaving
        )

        OutlinedTextField(
            value = author,
            onValueChange = { author = it },
            label = { Text("Autor") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            enabled = !isSaving
        )

        OutlinedTextField(
            value = genre,
            onValueChange = { genre = it },
            label = { Text("Žanr") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            enabled = !isSaving
        )

        OutlinedTextField(
            value = year,
            onValueChange = { year = it },
            label = { Text("Godina") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            enabled = !isSaving
        )

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Opis (neobavezno)") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3,
            maxLines = 6,
            enabled = !isSaving
        )

        if (saveError) {
            Text(
                text = "Knjiga nije spremljena. Pokušaj ponovo.",
                color = MaterialTheme.colorScheme.error
            )
        }

        Button(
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
            },
            enabled = canSave,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF93C8EF),
                contentColor = Color(0xFF123B63)
            )
        ) {
            Text(if (isSaving) "Spremanje…" else "Spremi")
        }
    }
}