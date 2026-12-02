package com.soczuks.footballassistant.api.model.response.status

object MatchStatusCodes {
    const val SUCCESS_STATUS_CODE = 3000
    const val INVALID_REQUEST_STATUS_CODE = 3001
    const val ADD_FAILURE_STATUS_CODE = 3002
}

enum class MatchStatusCode(val statusCode: Int) {
    SUCCESS(MatchStatusCodes.SUCCESS_STATUS_CODE),
    INVALID_REQUEST(MatchStatusCodes.INVALID_REQUEST_STATUS_CODE),
    ADD_FAILURE(MatchStatusCodes.ADD_FAILURE_STATUS_CODE);

    companion object {
        fun fromStatusCode(statusCode: Int): MatchStatusCode? {
            val normalizedCode = if (statusCode in 0..2) {
                MatchStatusCodes.SUCCESS_STATUS_CODE + statusCode
            } else {
                statusCode
            }

            return entries.firstOrNull { it.statusCode == normalizedCode }
        }
    }
}

