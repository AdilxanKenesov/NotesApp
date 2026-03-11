package uz.gita.notesapp.domain.usecase.note

import kotlinx.coroutines.flow.Flow
import uz.gita.notesapp.domain.model.Note
import uz.gita.notesapp.domain.repository.NoteRepository

class GetNotesUseCase(private val repository: NoteRepository) {
    operator fun invoke(): Flow<Result<List<Note>>> = repository.getNotes()
}
