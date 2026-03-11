package uz.gita.notesapp.domain.usecase.note

import uz.gita.notesapp.domain.model.Note
import uz.gita.notesapp.domain.repository.NoteRepository

class UpdateNoteUseCase(private val repository: NoteRepository) {
    suspend operator fun invoke(note: Note): Result<Unit> = repository.updateNote(note)
}
