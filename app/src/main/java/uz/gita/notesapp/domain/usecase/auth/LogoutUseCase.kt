package uz.gita.notesapp.domain.usecase.auth

import uz.gita.notesapp.domain.repository.AuthRepository

class LogoutUseCase(private val repository: AuthRepository) {
    operator fun invoke() = repository.logout()
}
