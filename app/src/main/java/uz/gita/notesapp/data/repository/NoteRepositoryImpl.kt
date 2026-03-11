package uz.gita.notesapp.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import uz.gita.notesapp.domain.model.Note
import uz.gita.notesapp.domain.repository.AuthRepository
import uz.gita.notesapp.domain.repository.NoteRepository

class NoteRepositoryImpl(
    private val authRepository: AuthRepository,
    private val db: FirebaseFirestore = FirebaseFirestore.getInstance()
) : NoteRepository {

    private fun userNotes() = db.collection("users")
        .document(authRepository.currentUserId()!!)
        .collection("notes")

    override fun getNotes(): Flow<Result<List<Note>>> = callbackFlow {
        val listener = userNotes()
            .orderBy("updatedAt", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    trySend(Result.failure(error))
                    return@addSnapshotListener
                }
                val notes = snapshot?.documents?.mapNotNull { doc ->
                    doc.toObject(Note::class.java)
                } ?: emptyList()
                trySend(Result.success(notes))
            }
        awaitClose { listener.remove() }
    }

    override suspend fun addNote(note: Note): Result<Unit> = runCatching {
        val docRef = userNotes().document()
        val newNote = note.copy(
            id = docRef.id,
            createdAt = System.currentTimeMillis(),
            updatedAt = System.currentTimeMillis()
        )
        docRef.set(newNote).await()
    }

    override suspend fun updateNote(note: Note): Result<Unit> = runCatching {
        val updated = note.copy(updatedAt = System.currentTimeMillis())
        userNotes().document(note.id).set(updated).await()
    }

    override suspend fun deleteNote(noteId: String): Result<Unit> = runCatching {
        userNotes().document(noteId).delete().await()
    }
}
