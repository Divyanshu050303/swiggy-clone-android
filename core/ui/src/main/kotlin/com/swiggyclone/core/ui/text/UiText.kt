package com.swiggyclone.core.ui.text

import android.content.Context
import androidx.annotation.PluralsRes
import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

sealed interface UiText {
    data class Plain(val value: String) : UiText

    data class Res(@StringRes val id: Int, val args: List<Any> = emptyList()) : UiText

    data class Plural(@PluralsRes val id: Int, val count: Int, val args: List<Any> = listOf(count)) : UiText

    fun asString(context: Context): String = when (this) {
        is Plain -> value
        is Res -> context.getString(id, *resolve(context, args))
        is Plural -> context.resources.getQuantityString(id, count, *resolve(context, args))
    }

    private fun resolve(context: Context, args: List<Any>): Array<Any> =
        args.map { if (it is UiText) it.asString(context) else it }.toTypedArray()
}

@Composable
fun UiText.asString(): String = asString(LocalContext.current)
