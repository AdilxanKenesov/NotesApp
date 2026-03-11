package uz.gita.notesapp.domain.usecase.auth

import uz.gita.notesapp.domain.repository.AuthRepository

class RegisterUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke(email: String, password: String, fullName: String): Result<Unit> =
        repository.register(email, password, fullName)
}
