package com.joco.shelfandfeed.presentation.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color

@Composable
fun ConfirmDeleteIconButton(
    itemLabel: String,
    enabled: Boolean = true,
    tint: Color = MaterialTheme.colorScheme.error,
    onConfirm: () -> Unit
) {
    var showDialog by rememberSaveable { mutableStateOf(false) }

    IconButton(
        onClick = { showDialog = true },
        enabled = enabled
    ) {
        Icon(
            imageVector = Icons.Default.Delete,
            contentDescription = "Obriši $itemLabel",
            tint = tint
        )
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Potvrda brisanja") },
            text = { Text("Jesi li siguran da želiš obrisati $itemLabel?") },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("Otkaži")
                }
            },
            confirmButton = {
                TextButton(
                    enabled = enabled,
                    onClick = {
                        showDialog = false
                        onConfirm()
                    }
                ) {
                    Text("Obriši", color = MaterialTheme.colorScheme.error)
                }
            }
        )
    }
}