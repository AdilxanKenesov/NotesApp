package uz.gita.notesapp.domain.usecase.note

import uz.gita.notesapp.domain.repository.NoteRepository

class DeleteNoteUseCase(private val repository: NoteRepository) {
    suspend operator fun invoke(noteId: String): Result<Unit> = repository.deleteNote(noteId)
}
