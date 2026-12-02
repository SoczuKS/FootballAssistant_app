package com.soczuks.footballassistant.ui.item

import android.content.Context
import androidx.annotation.StringRes
import com.soczuks.footballassistant.R
import com.soczuks.footballassistant.api.model.response.status.ItemStatusCode

object ItemStatusMessageMapper {
    @StringRes
    fun getMessageResource(statusCode: ItemStatusCode): Int =
        when (statusCode) {
            ItemStatusCode.INVALID_REQUEST -> R.string.item_invalid_request
            ItemStatusCode.ADD_FAILURE -> R.string.item_add_error
            ItemStatusCode.SUCCESS -> R.string.item_success
        }

    fun getMessage(
        context: Context,
        statusCode: Int,
        fallbackResource: Int
    ): String {
        val status = ItemStatusCode.fromStatusCode(statusCode)
        if (status == null || status == ItemStatusCode.SUCCESS) {
            return context.getString(fallbackResource)
        }

        return context.getString(getMessageResource(status))
    }
}

