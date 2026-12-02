package com.soczuks.footballassistant.api.model.response.status

object CompetitionStatusCodes {
    const val SUCCESS_STATUS_CODE = 5000
    const val INVALID_REQUEST_STATUS_CODE = 5001
    const val ADD_FAILURE_STATUS_CODE = 5002
}

enum class CompetitionStatusCode(val statusCode: Int) {
    SUCCESS(CompetitionStatusCodes.SUCCESS_STATUS_CODE),
    INVALID_REQUEST(CompetitionStatusCodes.INVALID_REQUEST_STATUS_CODE),
    ADD_FAILURE(CompetitionStatusCodes.ADD_FAILURE_STATUS_CODE);

    companion object {
        fun fromStatusCode(statusCode: Int): CompetitionStatusCode? {
            val normalizedCode = if (statusCode in 0..2) {
                CompetitionStatusCodes.SUCCESS_STATUS_CODE + statusCode
            } else {
                statusCode
            }

            return entries.firstOrNull { it.statusCode == normalizedCode }
        }
    }
}

