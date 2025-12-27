package com.example.notetakingappinjetpack

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModelProvider
import com.example.notetakingappinjetpack.Screens.DisplayDialog
import com.example.notetakingappinjetpack.Screens.DisplayNotesList
import com.example.notetakingappinjetpack.repository.NotesRepository
import com.example.notetakingappinjetpack.roomdb.NoteDB
import com.example.notetakingappinjetpack.ui.theme.NoteTakingAppInJetpackTheme
import com.example.notetakingappinjetpack.viewmodel.NoteViewModel
import com.example.notetakingappinjetpack.viewmodel.NoteViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = NoteDB.getInstance(applicationContext)
        val repository = NotesRepository(database.noteDao())
        val viewModelFactory = NoteViewModelFactory(repository)
        val noteViewModel = ViewModelProvider(this, viewModelFactory)[NoteViewModel::class.java]

        setContent {
            NoteTakingAppInJetpackTheme {
                Scaffold(
                    floatingActionButton = { MyFAB(viewModel = noteViewModel) }
                ) { innerPadding ->
                    val notes by noteViewModel.allNotes.observeAsState(emptyList())
                    DisplayNotesList(
                        notes = notes,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun MyFAB(viewModel: NoteViewModel) {
    var showDialog by remember { mutableStateOf(false) }

    DisplayDialog(
        showDialog = showDialog,
        onDismiss = { showDialog = false },
        viewModel = viewModel
    )

    FloatingActionButton(
        onClick = { showDialog = true },
        containerColor = Color.Blue,
        contentColor = Color.White
    ) {
        Icon(
            imageVector = Icons.Filled.Add,
            contentDescription = "Add Note"
        )
    }
}