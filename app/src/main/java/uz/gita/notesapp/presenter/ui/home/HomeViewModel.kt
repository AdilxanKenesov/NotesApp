package uz.gita.notesapp.presenter.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import uz.gita.notesapp.domain.model.Note
import uz.gita.notesapp.domain.usecase.auth.LogoutUseCase
import uz.gita.notesapp.domain.usecase.note.AddNoteUseCase
import uz.gita.notesapp.domain.usecase.note.DeleteNoteUseCase
import uz.gita.notesapp.domain.usecase.note.GetNotesUseCase
import uz.gita.notesapp.domain.usecase.note.UpdateNoteUseCase

class HomeViewModel(
    private val getNotesUseCase: GetNotesUseCase,
    private val addNoteUseCase: AddNoteUseCase,
    private val updateNoteUseCase: UpdateNoteUseCase,
    private val deleteNoteUseCase: DeleteNoteUseCase,
    private val logoutUseCase: LogoutUseCase
) : ViewModel() {

    private val _notes = MutableLiveData<List<Note>>()
    val notes: LiveData<List<Note>> get() = _notes

    private val _message = MutableLiveData<String>()
    val message: LiveData<String> get() = _message

    private val _navigateToLogin = MutableLiveData<Boolean>()
    val navigateToLogin: LiveData<Boolean> get() = _navigateToLogin

    init {
        loadNotes()
    }

    private fun loadNotes() {
        viewModelScope.launch {
            getNotesUseCase().collect { result ->
                result
                    .onSuccess { _notes.value = it }
                    .onFailure { _message.value = it.message }
            }
        }
    }

    fun addNote(note: Note) {
        viewModelScope.launch {
            addNoteUseCase(note)
                .onSuccess { _message.value = "Qayd qo'shildi" }
                .onFailure { _message.value = it.message }
        }
    }

    fun updateNote(note: Note) {
        viewModelScope.launch {
            updateNoteUseCase(note)
                .onSuccess { _message.value = "Qayd yangilandi" }
                .onFailure { _message.value = it.message }
        }
    }

    fun deleteNote(noteId: String) {
        viewModelScope.launch {
            deleteNoteUseCase(noteId)
                .onSuccess { _message.value = "Qayd o'chirildi" }
                .onFailure { _message.value = it.message }
        }
    }

    fun logout() {
        logoutUseCase()
        _navigateToLogin.value = true
    }

}
