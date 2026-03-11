package uz.gita.notesapp.presenter.ui.login

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import uz.gita.notesapp.domain.usecase.auth.IsLoggedInUseCase
import uz.gita.notesapp.domain.usecase.auth.LoginUseCase

class LoginViewModel(
    private val loginUseCase: LoginUseCase,
    private val isLoggedInUseCase: IsLoggedInUseCase
) : ViewModel() {

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> get() = _loading

    private val _message = MutableLiveData<String>()
    val message: LiveData<String> get() = _message

    private val _navigateToHome = MutableLiveData<Boolean>()
    val navigateToHome: LiveData<Boolean> get() = _navigateToHome

    init {
        _navigateToHome.value = isLoggedInUseCase()
    }

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _loading.value = true
            loginUseCase(email, password)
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
