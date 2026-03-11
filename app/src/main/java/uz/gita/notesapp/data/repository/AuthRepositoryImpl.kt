package uz.gita.notesapp.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.userProfileChangeRequest
import kotlinx.coroutines.tasks.await
import uz.gita.notesapp.domain.repository.AuthRepository

class AuthRepositoryImpl(
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
) : AuthRepository {

    override suspend fun register(email: String, password: String, fullName: String): Result<Unit> = runCatching {
        val result = auth.createUserWithEmailAndPassword(email, password).await()
        result.user?.updateProfile(
            userProfileChangeRequest { displayName = fullName }
        )?.await()
        Unit
    }

    override suspend fun login(email: String, password: String): Result<Unit> = runCatching {
        auth.signInWithEmailAndPassword(email, password).await()
        Unit
    }

    override fun logout() = auth.signOut()

    override fun isLoggedIn(): Boolean = auth.currentUser != null

    override fun currentUserId(): String? = auth.currentUser?.uid
}
