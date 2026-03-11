package uz.gita.notesapp.domain.repository

import kotlinx.coroutines.flow.Flow
import uz.gita.notesapp.domain.model.Note

interface NoteRepository {
    fun getNotes(): Flow<Result<List<Note>>>
    suspend fun addNote(note: Note): Result<Unit>
    suspend fun updateNote(note: Note): Result<Unit>
    suspend fun deleteNote(noteId: String): Result<Unit>
}
