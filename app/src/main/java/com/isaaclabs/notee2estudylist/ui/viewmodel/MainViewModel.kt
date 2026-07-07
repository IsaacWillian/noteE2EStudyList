package com.isaaclabs.notee2estudylist.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.isaaclabs.notee2estudylist.data.Note
import com.isaaclabs.notee2estudylist.data.NoteRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

data class MainState(
    val notes: List<Note> = emptyList()
)

sealed class MainEvent {
    data class OnNoteClick(val noteId: String) : MainEvent()
    object OnAddClick : MainEvent()
}

sealed class MainAction {
    data class NavigateToEdit(val noteId: String?) : MainAction()
}

class MainViewModel(private val repository: NoteRepository) : ViewModel() {
    private val _state = MutableStateFlow(MainState())
    val state: StateFlow<MainState> = _state.asStateFlow()

    private val _actions = MutableSharedFlow<MainAction>()
    val actions: SharedFlow<MainAction> = _actions.asSharedFlow()

    init {
        viewModelScope.launch {
            repository.notes.collectLatest { notes ->
                _state.value = _state.value.copy(notes = notes.sortedByDescending { it.timestamp })
            }
        }
    }

    fun onEvent(event: MainEvent) {
        when (event) {
            is MainEvent.OnNoteClick -> {
                viewModelScope.launch {
                    _actions.emit(MainAction.NavigateToEdit(event.noteId))
                }
            }
            MainEvent.OnAddClick -> {
                viewModelScope.launch {
                    _actions.emit(MainAction.NavigateToEdit(null))
                }
            }
        }
    }
}
