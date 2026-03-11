package uz.gita.notesapp.presenter.dialog

import android.content.Context
import android.view.LayoutInflater
import com.google.android.material.bottomsheet.BottomSheetDialog
import uz.gita.notesapp.domain.model.Note
import uz.gita.notesapp.databinding.DialogAddEditNoteBinding

class AddEditNoteDialog(
    context: Context,
    private val note: Note?,
    private val onSave: (title: String, description: String) -> Unit
) : BottomSheetDialog(context) {

    private val binding = DialogAddEditNoteBinding.inflate(LayoutInflater.from(context))

    init {
        setContentView(binding.root)
        binding.tvDialogTitle.text = if (note != null) "Qaydni tahrirlash" else "Qayd qo'shish"
        note?.let {
            binding.etTitle.setText(it.title)
            binding.etDescription.setText(it.description)
        }

        binding.btnClose.setOnClickListener { dismiss() }
        binding.btnCancel.setOnClickListener { dismiss() }
        binding.btnSave.setOnClickListener {
            val title = binding.etTitle.text.toString().trim()
            val description = binding.etDescription.text.toString().trim()
            if (title.isEmpty()) {
                binding.tilTitle.error = "Sarlavha kiriting"
                return@setOnClickListener
            }
            binding.tilTitle.error = null
            onSave(title, description)
            dismiss()
        }
    }
}
