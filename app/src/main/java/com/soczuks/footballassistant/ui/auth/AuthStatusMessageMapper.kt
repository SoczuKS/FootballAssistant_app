package com.soczuks.footballassistant.ui.auth

import android.content.Context
import androidx.annotation.StringRes
import com.soczuks.footballassistant.R
import com.soczuks.footballassistant.api.model.response.status.AuthStatusCode

object AuthStatusMessageMapper {
    @StringRes
    fun getMessageResource(statusCode: AuthStatusCode): Int =
        when (statusCode) {
            AuthStatusCode.INVALID_EMAIL -> R.string.auth_invalid_email
            AuthStatusCode.INVALID_PASSWORD -> R.string.auth_invalid_password
            AuthStatusCode.INVALID_LOGIN -> R.string.auth_invalid_login
            AuthStatusCode.EXISTING_USER -> R.string.auth_existing_user
            AuthStatusCode.MISSING_ACTIVATION_TOKEN -> R.string.auth_missing_activation_token
            AuthStatusCode.INVALID_CREDENTIALS -> R.string.auth_invalid_credentials
            AuthStatusCode.ACCOUNT_NOT_ACTIVATED -> R.string.auth_account_not_activated
            AuthStatusCode.MISSING_REFRESH_TOKEN -> R.string.auth_missing_refresh_token
            AuthStatusCode.USER_NOT_FOUND -> R.string.auth_user_not_found
            AuthStatusCode.ACTIVATION_TOKEN_NOT_FOUND -> R.string.auth_activation_token_not_found
            AuthStatusCode.INVALID_REQUEST -> R.string.auth_invalid_request
            AuthStatusCode.ACTIVATION_TOKEN_EXPIRED -> R.string.auth_activation_token_expired
            AuthStatusCode.INVALID_FIRSTNAME -> R.string.auth_invalid_firstname
            AuthStatusCode.INVALID_LASTNAME -> R.string.auth_invalid_lastname
            AuthStatusCode.SUCCESS -> R.string.auth_success
        }

    fun getMessage(
        context: Context,
        statusCode: Int,
        fallbackResource: Int
    ): String {
        val status = AuthStatusCode.fromStatusCode(statusCode)
        if (status == null || status == AuthStatusCode.SUCCESS) {
            return context.getString(fallbackResource)
        }

        return context.getString(getMessageResource(status))
    }
}

