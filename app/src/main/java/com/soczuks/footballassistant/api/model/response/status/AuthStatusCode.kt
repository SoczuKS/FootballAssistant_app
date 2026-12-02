package com.soczuks.footballassistant.api.model.response.status

object AuthStatusCodes {
    const val SUCCESS_STATUS_CODE = 1000
    const val INVALID_EMAIL_STATUS_CODE = 1001
    const val INVALID_PASSWORD_STATUS_CODE = 1002
    const val INVALID_LOGIN_STATUS_CODE = 1003
    const val EXISTING_USER_STATUS_CODE = 1004
    const val MISSING_ACTIVATION_TOKEN_STATUS_CODE = 1005
    const val INVALID_CREDENTIALS_STATUS_CODE = 1006
    const val ACCOUNT_NOT_ACTIVATED_STATUS_CODE = 1007
    const val MISSING_REFRESH_TOKEN_STATUS_CODE = 1008
    const val USER_NOT_FOUND_STATUS_CODE = 1009
    const val ACTIVATION_TOKEN_NOT_FOUND_STATUS_CODE = 1010
    const val INVALID_REQUEST_STATUS_CODE = 1011
    const val ACTIVATION_TOKEN_EXPIRED_STATUS_CODE = 1012
    const val INVALID_FIRSTNAME_STATUS_CODE = 1013
    const val INVALID_LASTNAME_STATUS_CODE = 1014
}

enum class AuthStatusCode(val statusCode: Int) {
    SUCCESS(AuthStatusCodes.SUCCESS_STATUS_CODE),
    INVALID_EMAIL(AuthStatusCodes.INVALID_EMAIL_STATUS_CODE),
    INVALID_PASSWORD(AuthStatusCodes.INVALID_PASSWORD_STATUS_CODE),
    INVALID_LOGIN(AuthStatusCodes.INVALID_LOGIN_STATUS_CODE),
    EXISTING_USER(AuthStatusCodes.EXISTING_USER_STATUS_CODE),
    MISSING_ACTIVATION_TOKEN(AuthStatusCodes.MISSING_ACTIVATION_TOKEN_STATUS_CODE),
    INVALID_CREDENTIALS(AuthStatusCodes.INVALID_CREDENTIALS_STATUS_CODE),
    ACCOUNT_NOT_ACTIVATED(AuthStatusCodes.ACCOUNT_NOT_ACTIVATED_STATUS_CODE),
    MISSING_REFRESH_TOKEN(AuthStatusCodes.MISSING_REFRESH_TOKEN_STATUS_CODE),
    USER_NOT_FOUND(AuthStatusCodes.USER_NOT_FOUND_STATUS_CODE),
    ACTIVATION_TOKEN_NOT_FOUND(AuthStatusCodes.ACTIVATION_TOKEN_NOT_FOUND_STATUS_CODE),
    INVALID_REQUEST(AuthStatusCodes.INVALID_REQUEST_STATUS_CODE),
    ACTIVATION_TOKEN_EXPIRED(AuthStatusCodes.ACTIVATION_TOKEN_EXPIRED_STATUS_CODE),
    INVALID_FIRSTNAME(AuthStatusCodes.INVALID_FIRSTNAME_STATUS_CODE),
    INVALID_LASTNAME(AuthStatusCodes.INVALID_LASTNAME_STATUS_CODE);

    companion object {
        fun fromStatusCode(statusCode: Int): AuthStatusCode? {
            val normalizedCode = if (statusCode in 0..14) {
                AuthStatusCodes.SUCCESS_STATUS_CODE + statusCode
            } else {
                statusCode
            }

            return entries.firstOrNull { it.statusCode == normalizedCode }
        }
    }
}

