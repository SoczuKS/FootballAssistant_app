package com.soczuks.footballassistant.api.model.response.status

object TeamStatusCodes {
    const val SUCCESS_STATUS_CODE = 2000
    const val INVALID_REQUEST_STATUS_CODE = 2001
    const val ADD_FAILURE_STATUS_CODE = 2002
    const val JOIN_FAILURE_STATUS_CODE = 2003
    const val LEAVE_FAILURE_STATUS_CODE = 2004
}

enum class TeamStatusCode(val statusCode: Int) {
    SUCCESS(TeamStatusCodes.SUCCESS_STATUS_CODE),
    INVALID_REQUEST(TeamStatusCodes.INVALID_REQUEST_STATUS_CODE),
    ADD_FAILURE(TeamStatusCodes.ADD_FAILURE_STATUS_CODE),
    JOIN_FAILURE(TeamStatusCodes.JOIN_FAILURE_STATUS_CODE),
    LEAVE_FAILURE(TeamStatusCodes.LEAVE_FAILURE_STATUS_CODE);

    companion object {
        fun fromStatusCode(statusCode: Int): TeamStatusCode? {
            val normalizedCode = if (statusCode in 0..4) {
                TeamStatusCodes.SUCCESS_STATUS_CODE + statusCode
            } else {
                statusCode
            }

            return entries.firstOrNull { it.statusCode == normalizedCode }
        }
    }
}

