package uz.gita.notesapp.domain.repository

interface AuthRepository {
    suspend fun login(email: String, password: String): Result<Unit>
    suspend fun register(email: String, password: String, fullName: String): Result<Unit>
    fun logout()
    fun isLoggedIn(): Boolean
    fun currentUserId(): String?
}
