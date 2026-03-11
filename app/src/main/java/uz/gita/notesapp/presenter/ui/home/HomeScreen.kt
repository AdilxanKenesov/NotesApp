package uz.gita.notesapp.presenter.ui.home

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import dev.androidbroadcast.vbpd.viewBinding
import uz.gita.notesapp.R
import uz.gita.notesapp.domain.model.Note
import uz.gita.notesapp.databinding.HomeScreenBinding
import uz.gita.notesapp.presenter.adapter.NoteAdapter
import uz.gita.notesapp.presenter.dialog.AddEditNoteDialog
import uz.gita.notesapp.presenter.dialog.DeleteNoteDialog
import uz.gita.notesapp.util.NotificationType
import uz.gita.notesapp.util.showNotification

class HomeScreen : Fragment() {
    private val binding by viewBinding(HomeScreenBinding::bind)
    private val viewModel: HomeViewModel by viewModels { HomeViewModelFactory() }
    private lateinit var noteAdapter: NoteAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        noteAdapter = NoteAdapter(
            onEditClick = { note -> showAddEditDialog(note) },
            onDeleteClick = { note -> showDeleteDialog(note) }
        )
        binding.rvNotes.apply {
            adapter = noteAdapter
            layoutManager = StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL)
        }

        binding.fabAddNote.setOnClickListener { showAddEditDialog(null) }
        binding.btnLogout.setOnClickListener { viewModel.logout() }

        viewModel.notes.observe(viewLifecycleOwner) { notes ->
            if (notes.isEmpty()) {
                binding.rvNotes.visibility = View.GONE
                binding.layoutEmpty.visibility = View.VISIBLE
            } else {
                binding.rvNotes.visibility = View.VISIBLE
                binding.layoutEmpty.visibility = View.GONE
                noteAdapter.submitList(notes)
                binding.tvNoteCount.text = "${notes.size} ta qayd"
            }
        }

        viewModel.message.observe(viewLifecycleOwner) { message ->
            requireActivity().showNotification(message, NotificationType.INFO)
        }

        viewModel.navigateToLogin.observe(viewLifecycleOwner) { navigate ->
            if (navigate == true) {
                findNavController().navigate(R.id.action_homeScreen_to_loginScreen)
            }
        }
    }

    private fun showAddEditDialog(note: Note?) {
        AddEditNoteDialog(
            context = requireContext(),
            note = note,
            onSave = { title, description ->
                val saveNote = (note ?: Note()).copy(title = title, description = description)
                if (note != null) viewModel.updateNote(saveNote)
                else viewModel.addNote(saveNote)
            }
        ).show()
    }

    private fun showDeleteDialog(note: Note) {
        DeleteNoteDialog(requireContext()) { viewModel.deleteNote(note.id) }.show()
    }

}
