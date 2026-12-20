package com.joco.shelfandfeed.presentation.ui.category

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.joco.shelfandfeed.presentation.viewmodel.CategoriesViewModel

@Composable
fun AddCategoryScreen(
    onCategorySaved: () -> Unit,
    viewModel: CategoriesViewModel = hiltViewModel()
) {
    var name by rememberSaveable { mutableStateOf("") }
    var saveError by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Nova kategorija",
            style = MaterialTheme.typography.titleLarge
        )

        OutlinedTextField(
            value = name,
            onValueChange = {
                name = it
                saveError = false
            },
            label = { Text("Naziv kategorije") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        if (saveError) {
            Text("Kategorija nije sačuvana. Pokušaj ponovo.")
        }

        Button(
            enabled = name.isNotBlank(),
            onClick = {
                saveError = false
                viewModel.addCategory(
                    name = name,
                    onSaved = onCategorySaved,
                    onError = { saveError = true }
                )
            }
        ) {
            Text("Sačuvaj")
        }
    }
}