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
import kotlinx.coroutines.launch
import java.util.UUID

data class EditState(
    val id: String? = null,
    val title: String = "",
    val description: String = ""
)

sealed class EditEvent {
    data class OnTitleChange(val title: String) : EditEvent()
    data class OnDescriptionChange(val description: String) : EditEvent()
    object OnSaveClick : EditEvent()
    object OnBackClick : EditEvent()
}

sealed class EditAction {
    object NavigateBack : EditAction()
}

class EditViewModel(
    private val repository: NoteRepository,
    private val noteId: String?
) : ViewModel() {

    private val _state = MutableStateFlow(EditState())
    val state: StateFlow<EditState> = _state.asStateFlow()

    private val _actions = MutableSharedFlow<EditAction>()
    val actions: SharedFlow<EditAction> = _actions.asSharedFlow()

    init {
        noteId?.let { id ->
            repository.getNoteById(id)?.let { note ->
                _state.value = EditState(
                    id = note.id,
                    title = note.title,
                    description = note.description
                )
            }
        }
    }

    fun onEvent(event: EditEvent) {
        when (event) {
            is EditEvent.OnTitleChange -> {
                _state.value = _state.value.copy(title = event.title)
            }
            is EditEvent.OnDescriptionChange -> {
                _state.value = _state.value.copy(description = event.description)
            }
            EditEvent.OnSaveClick -> {
                val currentState = _state.value
                repository.addOrUpdateNote(
                    Note(
                        id = currentState.id ?: UUID.randomUUID().toString(),
                        title = currentState.title,
                        description = currentState.description
                    )
                )
                viewModelScope.launch {
                    _actions.emit(EditAction.NavigateBack)
                }
            }
            EditEvent.OnBackClick -> {
                viewModelScope.launch {
                    _actions.emit(EditAction.NavigateBack)
                }
            }
        }
    }
}
