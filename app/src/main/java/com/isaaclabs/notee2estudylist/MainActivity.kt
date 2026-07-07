package com.isaaclabs.notee2estudylist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.isaaclabs.notee2estudylist.data.NoteRepository
import com.isaaclabs.notee2estudylist.ui.model.Destination
import com.isaaclabs.notee2estudylist.ui.screen.EditScreen
import com.isaaclabs.notee2estudylist.ui.screen.MainScreen
import com.isaaclabs.notee2estudylist.ui.theme.NoteE2EStudyListTheme
import com.isaaclabs.notee2estudylist.ui.viewmodel.EditViewModel
import com.isaaclabs.notee2estudylist.ui.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {
    private val repository = NoteRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NoteE2EStudyListTheme {
                NoteApp(repository)
            }
        }
    }
}

@Composable
fun NoteApp(repository: NoteRepository) {
    // Nav3: Backstack managed as a mutable state list for direct manipulation
    val backStack = remember { mutableStateListOf<Destination>(Destination.Main) }

    NavDisplay(
        backStack = backStack,
        onBack = {
            if (backStack.size > 1) {
                backStack.removeAt(backStack.size - 1)
            }
        },
        entryProvider = entryProvider {
            entry<Destination.Main> {
                val mainViewModel: MainViewModel = viewModel {
                    MainViewModel(repository)
                }
                MainScreen(
                    viewModel = mainViewModel,
                    onNavigateToEdit = { noteId ->
                        backStack.add(Destination.Edit(noteId))
                    }
                )
            }

            // In Nav3, the lambda parameter is the destination object itself (the NavKey)
            entry<Destination.Edit> { destination ->
                val editViewModel: EditViewModel = viewModel(key = destination.noteId ?: "new") {
                    EditViewModel(repository, destination.noteId)
                }
                EditScreen(
                    viewModel = editViewModel,
                    onBack = {
                        if (backStack.size > 1) {
                            backStack.removeAt(backStack.size - 1)
                        }
                    }
                )
            }
        }
    )
}
