package uz.gita.notesapp.presenter.ui.login

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import dev.androidbroadcast.vbpd.viewBinding
import uz.gita.notesapp.R
import uz.gita.notesapp.databinding.LoginScreenBinding
import uz.gita.notesapp.util.NotificationType
import uz.gita.notesapp.util.showNotification

class LoginScreen : Fragment() {
    private val binding by viewBinding(LoginScreenBinding::bind)
    private val viewModel: LoginViewModel by viewModels { LoginViewModelFactory() }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString()
            if (email.isEmpty()) { binding.tilEmail.error = "Email kiriting"; return@setOnClickListener }
            binding.tilEmail.error = null
            if (password.isEmpty()) { binding.tilPassword.error = "Parol kiriting"; return@setOnClickListener }
            binding.tilPassword.error = null
            viewModel.login(email, password)
        }

        binding.tvGoRegister.setOnClickListener {
            findNavController().navigate(R.id.action_loginScreen_to_registerScreen)
        }

        viewModel.loading.observe(viewLifecycleOwner) { loading ->
            binding.progressBar.visibility = if (loading) View.VISIBLE else View.GONE
            binding.btnLogin.isEnabled = !loading
        }

        viewModel.message.observe(viewLifecycleOwner) { message ->
            requireActivity().showNotification(message, NotificationType.ERROR)
        }

        viewModel.navigateToHome.observe(viewLifecycleOwner) { navigate ->
            if (navigate == true) {
                findNavController().navigate(R.id.action_loginScreen_to_homeScreen)
            }
        }
    }

}
