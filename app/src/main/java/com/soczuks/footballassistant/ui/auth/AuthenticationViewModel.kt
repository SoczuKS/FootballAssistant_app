package com.soczuks.footballassistant.ui.auth

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.soczuks.footballassistant.R
import com.soczuks.footballassistant.api.FootballAssistantApi
import com.soczuks.footballassistant.api.model.request.auth.LoginRequest
import com.soczuks.footballassistant.api.model.request.auth.RegisterRequest
import com.soczuks.footballassistant.api.model.response.status.AuthStatusCode
import com.soczuks.footballassistant.data.SessionManager
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthenticationViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    private val api: FootballAssistantApi,
    private val sessionManager: SessionManager
) : ViewModel() {
    private val _authenticationStatus =
        MutableStateFlow<AuthenticationStatus>(AuthenticationStatus.Idle)
    val authenticationStatus = _authenticationStatus.asStateFlow()

    fun login(request: LoginRequest) {
        viewModelScope.launch {
            _authenticationStatus.value = AuthenticationStatus.Pending
            try {
                val response = api.login(request)

                if (response.isSuccessful && response.body() != null) {
                    val body = response.body()!!

                    if (AuthStatusCode.fromStatusCode(body.statusCode) == AuthStatusCode.SUCCESS) {
                        sessionManager.saveTokens(body.data.accessToken, body.data.refreshToken)
                        sessionManager.saveUserId(body.data.userId)
                        _authenticationStatus.value = AuthenticationStatus.LoginSuccess
                    } else {
                        _authenticationStatus.value = AuthenticationStatus.Error(
                            AuthStatusMessageMapper.getMessage(
                                context,
                                body.statusCode,
                                R.string.login_failed
                            )
                        )
                    }
                } else {
                    _authenticationStatus.value =
                        AuthenticationStatus.Error(context.getString(R.string.login_failed))
                }
            } catch (_: Exception) {
                _authenticationStatus.value =
                    AuthenticationStatus.Error(context.getString(R.string.login_failed))
            }
        }
    }

    fun register(request: RegisterRequest) {
        viewModelScope.launch {
            _authenticationStatus.value = AuthenticationStatus.Pending
            try {
                val response = api.register(request)

                if (response.isSuccessful && response.body() != null) {
                    val body = response.body()!!

                    if (AuthStatusCode.fromStatusCode(body.statusCode) == AuthStatusCode.SUCCESS) {
                        _authenticationStatus.value = AuthenticationStatus.RegistrationSuccess
                    } else {
                        _authenticationStatus.value = AuthenticationStatus.Error(
                            AuthStatusMessageMapper.getMessage(
                                context,
                                body.statusCode,
                                R.string.registration_failed
                            )
                        )
                    }
                } else {
                    _authenticationStatus.value =
                        AuthenticationStatus.Error(context.getString(R.string.registration_failed))
                }
            } catch (_: Exception) {
                _authenticationStatus.value =
                    AuthenticationStatus.Error(context.getString(R.string.registration_failed))
            }
        }
    }

    fun resetState() {
        _authenticationStatus.value = AuthenticationStatus.Idle
    }
}