package uz.gita.notesapp.presenter.ui.register

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import dev.androidbroadcast.vbpd.viewBinding
import uz.gita.notesapp.R
import uz.gita.notesapp.databinding.RegisterScreenBinding
import uz.gita.notesapp.util.NotificationType
import uz.gita.notesapp.util.showNotification

class RegisterScreen : Fragment() {

    private val binding by viewBinding(RegisterScreenBinding::bind)
    private val viewModel: RegisterViewModel by viewModels { RegisterViewModelFactory() }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnRegister.setOnClickListener {
            val fullName = binding.etFullName.text.toString().trim()
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString()
            val confirmPassword = binding.etConfirmPassword.text.toString()

            if (fullName.isEmpty()) { binding.tilFullName.error = "Ism kiriting"; return@setOnClickListener }
            binding.tilFullName.error = null
            if (email.isEmpty()) { binding.tilEmail.error = "Email kiriting"; return@setOnClickListener }
            binding.tilEmail.error = null
            if (password.isEmpty()) { binding.tilPassword.error = "Parol kiriting"; return@setOnClickListener }
            binding.tilPassword.error = null
            if (password != confirmPassword) { binding.tilConfirmPassword.error = "Parollar mos kelmadi"; return@setOnClickListener }
            binding.tilConfirmPassword.error = null

            viewModel.register(email, password, fullName)
        }

        binding.tvGoLogin.setOnClickListener {
            findNavController().popBackStack()
        }

        viewModel.loading.observe(viewLifecycleOwner) { loading ->
            binding.progressBar.visibility = if (loading) View.VISIBLE else View.GONE
            binding.btnRegister.isEnabled = !loading
        }

        viewModel.message.observe(viewLifecycleOwner) { message ->
            requireActivity().showNotification(message, NotificationType.ERROR)
        }

        viewModel.navigateToHome.observe(viewLifecycleOwner) { navigate ->
            if (navigate == true) {
                findNavController().navigate(R.id.action_registerScreen_to_homeScreen)
            }
        }
    }
}
