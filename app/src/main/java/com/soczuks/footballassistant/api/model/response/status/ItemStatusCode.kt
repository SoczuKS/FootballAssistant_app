package com.soczuks.footballassistant.api.model.response.status

object ItemStatusCodes {
    const val SUCCESS_STATUS_CODE = 4000
    const val INVALID_REQUEST_STATUS_CODE = 4001
    const val ADD_FAILURE_STATUS_CODE = 4002
}

enum class ItemStatusCode(val statusCode: Int) {
    SUCCESS(ItemStatusCodes.SUCCESS_STATUS_CODE),
    INVALID_REQUEST(ItemStatusCodes.INVALID_REQUEST_STATUS_CODE),
    ADD_FAILURE(ItemStatusCodes.ADD_FAILURE_STATUS_CODE);

    companion object {
        fun fromStatusCode(statusCode: Int): ItemStatusCode? {
            val normalizedCode = if (statusCode in 0..2) {
                ItemStatusCodes.SUCCESS_STATUS_CODE + statusCode
            } else {
                statusCode
            }

            return entries.firstOrNull { it.statusCode == normalizedCode }
        }
    }
}

