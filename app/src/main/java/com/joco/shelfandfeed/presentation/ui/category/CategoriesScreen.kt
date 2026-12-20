package com.joco.shelfandfeed.presentation.ui.category

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.joco.shelfandfeed.presentation.ui.ConfirmDeleteIconButton
import com.joco.shelfandfeed.presentation.viewmodel.CategoriesViewModel

@Composable
fun CategoriesScreen(
    onAddCategoryClick: () -> Unit,
    viewModel: CategoriesViewModel = hiltViewModel()
) {
    val categories by viewModel.categories.collectAsStateWithLifecycle()
    var deleteError by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Button(onClick = onAddCategoryClick) {
            Text("Dodaj kategoriju")
        }

        if (deleteError) {
            Text("Kategorija nije obrisana. Pokušaj ponovo.")
        }

        if (categories.isEmpty()) {
            Text("Nema kategorija")
        } else {
            LazyColumn {
                items(categories, key = { category -> category.id }) { category ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = category.name,
                            modifier = Modifier.weight(1f),
                            style = MaterialTheme.typography.titleMedium
                        )

                        ConfirmDeleteIconButton(
                            itemLabel = "kategoriju „${category.name}“"
                        ) {
                            deleteError = false
                            viewModel.deleteCategory(category.id) {
                                deleteError = true
                            }
                        }
                    }
                }
            }
        }
    }
}