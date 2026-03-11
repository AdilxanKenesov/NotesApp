package uz.gita.notesapp.presenter.dialog

import android.content.Context
import android.view.LayoutInflater
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import uz.gita.notesapp.databinding.DialogDeleteNoteBinding

class DeleteNoteDialog(
    private val context: Context,
    private val onConfirm: () -> Unit
) {
    private val binding = DialogDeleteNoteBinding.inflate(LayoutInflater.from(context))
    private val dialog = MaterialAlertDialogBuilder(context)
        .setView(binding.root)
        .setCancelable(true)
        .create()
        .apply {
            window?.setBackgroundDrawableResource(android.R.color.transparent)
        }

    init {
        binding.btnCancelDelete.setOnClickListener { dialog.dismiss() }
        binding.btnConfirmDelete.setOnClickListener {
            onConfirm()
            dialog.dismiss()
        }
    }

    fun show() = dialog.show()
}
