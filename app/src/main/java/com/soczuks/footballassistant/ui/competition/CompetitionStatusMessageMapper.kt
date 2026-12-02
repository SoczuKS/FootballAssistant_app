package com.soczuks.footballassistant.ui.competition

import android.content.Context
import androidx.annotation.StringRes
import com.soczuks.footballassistant.R
import com.soczuks.footballassistant.api.model.response.status.CompetitionStatusCode

object CompetitionStatusMessageMapper {
    @StringRes
    fun getMessageResource(statusCode: CompetitionStatusCode): Int =
        when (statusCode) {
            CompetitionStatusCode.INVALID_REQUEST -> R.string.competition_invalid_request
            CompetitionStatusCode.ADD_FAILURE -> R.string.competition_add_error
            CompetitionStatusCode.SUCCESS -> R.string.competition_success
        }

    fun getMessage(
        context: Context,
        statusCode: Int,
        fallbackResource: Int
    ): String {
        val status = CompetitionStatusCode.fromStatusCode(statusCode)
        if (status == null || status == CompetitionStatusCode.SUCCESS) {
            return context.getString(fallbackResource)
        }

        return context.getString(getMessageResource(status))
    }
}

