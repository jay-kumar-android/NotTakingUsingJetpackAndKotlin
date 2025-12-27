package com.example.notetakingappinjetpack.Screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import com.example.notetakingappinjetpack.screens.MyColorPicker
import com.example.notetakingappinjetpack.roomdb.Note
import com.example.notetakingappinjetpack.viewmodel.NoteViewModel

@Composable
fun DisplayDialog(
    showDialog: Boolean,
    onDismiss: () -> Unit,
    viewModel: NoteViewModel
) {
    if (showDialog) {
        var title by remember { mutableStateOf("") }
        var description by remember { mutableStateOf("") }
        var selectedColor by remember { mutableStateOf(Color.White) }

        AlertDialog(
            onDismissRequest = onDismiss,
            title = { Text(text = "Enter Note") },
            text = {
                Column {
                    TextField(
                        value = title,
                        onValueChange = { title = it },
                        label = { Text(text = "Note Title") }
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    TextField(
                        value = description,
                        onValueChange = { description = it },
                        label = { Text(text = "Note Description") }
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    MyColorPicker(selectedColor = selectedColor ,
                               onColorSelected =  {selectedColor = it}
                        )

                }
            },
            confirmButton = {
                Button(onClick = {
                    if (title.isNotBlank() && description.isNotBlank()) {
                        val note = Note(
                            title = title,
                            description = description,
                            color = selectedColor.toArgb()
                        )
                        viewModel.insert(note)
                        onDismiss() // Close dialog after saving
                    }
                }) {
                    Text(text = "Save Note")
                }
            },
            dismissButton = {
                TextButton(onClick = onDismiss) {
                    Text("Cancel")
                }
            }
        )
    }
}