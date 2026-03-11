package uz.gita.notesapp.presenter.ui.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import uz.gita.notesapp.data.repository.AuthRepositoryImpl
import uz.gita.notesapp.domain.usecase.auth.IsLoggedInUseCase
import uz.gita.notesapp.domain.usecase.auth.LoginUseCase

class LoginViewModelFactory: ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val repo = AuthRepositoryImpl()
        return LoginViewModel(
            loginUseCase = LoginUseCase(repo),
            isLoggedInUseCase = IsLoggedInUseCase(repo)
        ) as T
    }
}