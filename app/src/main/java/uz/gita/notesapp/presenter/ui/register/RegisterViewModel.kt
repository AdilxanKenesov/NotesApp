package uz.gita.notesapp.presenter.ui.register

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import uz.gita.notesapp.domain.usecase.auth.RegisterUseCase

class RegisterViewModel(
    private val registerUseCase: RegisterUseCase
) : ViewModel() {

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> get() = _loading

    private val _message = MutableLiveData<String>()
    val message: LiveData<String> get() = _message

    private val _navigateToHome = MutableLiveData<Boolean>()
    val navigateToHome: LiveData<Boolean> get() = _navigateToHome

    fun register(email: String, password: String, fullName: String) {
        viewModelScope.launch {
            _loading.value = true
            registerUseCase(email, password, fullName)
                .onSuccess {
                    _loading.value = false
                    _navigateToHome.value = true
                }
                .onFailure {
                    _loading.value = false
                    _message.value = it.message
                }
        }
    }

}
