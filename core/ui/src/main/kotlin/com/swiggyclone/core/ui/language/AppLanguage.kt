package com.swiggyclone.core.ui.language

import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import java.util.Locale

enum class AppLanguage(val tag: String, val nativeName: String) {
    English("en", "English"),
    Hindi("hi", "हिन्दी");

    companion object {
        val Default = English

        fun fromTag(tag: String?): AppLanguage =
            entries.firstOrNull { tag != null && Locale.forLanguageTag(tag).language == it.tag } ?: Default
    }
}

object AppLocales {
    fun current(): AppLanguage {
        val chosen = AppCompatDelegate.getApplicationLocales()
        val tag = if (chosen.isEmpty) Locale.getDefault().toLanguageTag() else chosen[0]?.toLanguageTag()
        return AppLanguage.fromTag(tag)
    }

    fun set(language: AppLanguage) {
        AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(language.tag))
    }
}
