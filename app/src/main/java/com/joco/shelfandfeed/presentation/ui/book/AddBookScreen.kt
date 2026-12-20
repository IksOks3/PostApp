package com.joco.shelfandfeed.presentation.ui.book

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.joco.shelfandfeed.presentation.viewmodel.BooksViewModel
import com.joco.shelfandfeed.presentation.viewmodel.CategoriesViewModel

@Composable
fun AddBookScreen(
    onBack: () -> Unit,
    viewModel: BooksViewModel = hiltViewModel(),
    categoriesViewModel: CategoriesViewModel = hiltViewModel()
) {
    val categories by categoriesViewModel.categories.collectAsStateWithLifecycle()
    var title by rememberSaveable { mutableStateOf("") }
    var author by rememberSaveable { mutableStateOf("") }
    var selectedCategoryId by rememberSaveable { mutableStateOf<Int?>(null) }
    var year by rememberSaveable { mutableStateOf("") }
    var description by rememberSaveable { mutableStateOf("") }

    var genreMenuExpanded by remember { mutableStateOf(false) }
    var isSaving by remember { mutableStateOf(false) }
    var saveError by remember { mutableStateOf(false) }

    val selectedCategory = categories.firstOrNull { it.id == selectedCategoryId }
    val parsedYear = year.trim().toIntOrNull()
    val canSave = !isSaving &&
            title.isNotBlank() &&
            author.isNotBlank() &&
            selectedCategory != null &&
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

        Box(modifier = Modifier.fillMaxWidth()) {
            OutlinedButton(
                onClick = { genreMenuExpanded = true },
                enabled = !isSaving && categories.isNotEmpty(),
                modifier = Modifier.fillMaxWidth()
            ) {
                val genreLabel = selectedCategory?.let { "Žanr: ${it.name}" }
                Text(genreLabel ?: "Izaberi žanr")
            }

            DropdownMenu(
                expanded = genreMenuExpanded && categories.isNotEmpty(),
                onDismissRequest = { genreMenuExpanded = false }
            ) {
                categories.forEach { category ->
                    DropdownMenuItem(
                        text = { Text(category.name) },
                        onClick = {
                            selectedCategoryId = category.id
                            genreMenuExpanded = false
                        }
                    )
                }
            }
        }

        if (categories.isEmpty()) {
            Text(
                text = "Prvo dodaj kategoriju.",
                style = MaterialTheme.typography.bodyMedium
            )
        }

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
                val genre = selectedCategory?.name ?: return@Button
                isSaving = true
                saveError = false

                viewModel.addBook(
                    title = title.trim(),
                    author = author.trim(),
                    genre = genre,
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
