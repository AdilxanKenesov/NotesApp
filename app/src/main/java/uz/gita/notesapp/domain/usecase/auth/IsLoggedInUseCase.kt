package uz.gita.notesapp.domain.usecase.auth

import uz.gita.notesapp.domain.repository.AuthRepository

class IsLoggedInUseCase(private val repository: AuthRepository) {
    operator fun invoke(): Boolean = repository.isLoggedIn()
}
