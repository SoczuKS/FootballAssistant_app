package com.soczuks.footballassistant.ui.team

import android.content.Context
import androidx.annotation.StringRes
import com.soczuks.footballassistant.R
import com.soczuks.footballassistant.api.model.response.status.TeamStatusCode

object TeamStatusMessageMapper {
    @StringRes
    fun getMessageResource(statusCode: TeamStatusCode): Int =
        when (statusCode) {
            TeamStatusCode.INVALID_REQUEST -> R.string.team_invalid_request
            TeamStatusCode.ADD_FAILURE -> R.string.team_add_error
            TeamStatusCode.JOIN_FAILURE -> R.string.team_join_error
            TeamStatusCode.LEAVE_FAILURE -> R.string.team_leave_error
            TeamStatusCode.SUCCESS -> R.string.team_success
        }

    fun getMessage(
        context: Context,
        statusCode: Int,
        fallbackResource: Int
    ): String {
        val status = TeamStatusCode.fromStatusCode(statusCode)
        if (status == null || status == TeamStatusCode.SUCCESS) {
            return context.getString(fallbackResource)
        }

        return context.getString(getMessageResource(status))
    }
}

