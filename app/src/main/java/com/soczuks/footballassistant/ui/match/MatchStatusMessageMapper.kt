package com.soczuks.footballassistant.ui.match

import android.content.Context
import androidx.annotation.StringRes
import com.soczuks.footballassistant.R
import com.soczuks.footballassistant.api.model.response.status.MatchStatusCode

object MatchStatusMessageMapper {
    @StringRes
    fun getMessageResource(statusCode: MatchStatusCode): Int =
        when (statusCode) {
            MatchStatusCode.INVALID_REQUEST -> R.string.match_invalid_request
            MatchStatusCode.ADD_FAILURE -> R.string.match_add_error
            MatchStatusCode.SUCCESS -> R.string.match_success
        }

    fun getMessage(
        context: Context,
        statusCode: Int,
        fallbackResource: Int
    ): String {
        val status = MatchStatusCode.fromStatusCode(statusCode)
        if (status == null || status == MatchStatusCode.SUCCESS) {
            return context.getString(fallbackResource)
        }

        return context.getString(getMessageResource(status))
    }
}

