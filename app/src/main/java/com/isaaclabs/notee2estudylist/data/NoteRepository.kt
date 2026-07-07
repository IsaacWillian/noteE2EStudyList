package com.isaaclabs.notee2estudylist.data

import com.isaaclabs.notee2estudylist.data.Note
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.UUID

class NoteRepository {
    // Iniciamos vazio para validar o Empty State.
    // Mude para generateMockNotes() se quiser testar scroll novamente.
    private val _notes = MutableStateFlow<List<Note>>(emptyList())
    val notes: StateFlow<List<Note>> = _notes.asStateFlow()

    fun addOrUpdateNote(note: Note) {
        _notes.update { currentNotes ->
            val index = currentNotes.indexOfFirst { it.id == note.id }
            if (index != -1) {
                currentNotes.toMutableList().apply {
                    this[index] = note.copy(timestamp = System.currentTimeMillis())
                }
            } else {
                currentNotes + note.copy(timestamp = System.currentTimeMillis())
            }
        }
    }

    fun getNoteById(id: String): Note? {
        return _notes.value.find { it.id == id }
    }

    fun generateMockNotes(): List<Note> {
        return List(20) { i ->
            Note(
                id = UUID.randomUUID().toString(),
                title = "Estudo UiAutomator #${i + 1}",
                description = "Descrição da nota #${i + 1}.",
                timestamp = System.currentTimeMillis() - (i * 1000 * 60 * 10)
            )
        }
    }
}