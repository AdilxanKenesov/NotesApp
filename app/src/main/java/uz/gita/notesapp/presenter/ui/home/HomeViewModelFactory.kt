package uz.gita.notesapp.presenter.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import uz.gita.notesapp.data.repository.AuthRepositoryImpl
import uz.gita.notesapp.data.repository.NoteRepositoryImpl
import uz.gita.notesapp.domain.usecase.auth.LogoutUseCase
import uz.gita.notesapp.domain.usecase.note.AddNoteUseCase
import uz.gita.notesapp.domain.usecase.note.DeleteNoteUseCase
import uz.gita.notesapp.domain.usecase.note.GetNotesUseCase
import uz.gita.notesapp.domain.usecase.note.UpdateNoteUseCase

@Suppress("UNCHECKED_CAST")
class HomeViewModelFactory: ViewModelProvider.Factory{
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val authRepo = AuthRepositoryImpl()
        val noteRepo = NoteRepositoryImpl(authRepo)
        return HomeViewModel(
            getNotesUseCase = GetNotesUseCase(noteRepo),
            addNoteUseCase = AddNoteUseCase(noteRepo),
            updateNoteUseCase = UpdateNoteUseCase(noteRepo),
            deleteNoteUseCase = DeleteNoteUseCase(noteRepo),
            logoutUseCase = LogoutUseCase(authRepo)
        ) as T
    }
}