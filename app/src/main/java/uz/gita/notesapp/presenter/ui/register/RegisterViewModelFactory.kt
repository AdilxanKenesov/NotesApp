package uz.gita.notesapp.presenter.ui.register

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import uz.gita.notesapp.data.repository.AuthRepositoryImpl
import uz.gita.notesapp.domain.usecase.auth.RegisterUseCase

class RegisterViewModelFactory: ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val repo = AuthRepositoryImpl()
        return RegisterViewModel(registerUseCase = RegisterUseCase(repo)) as T
    }
}