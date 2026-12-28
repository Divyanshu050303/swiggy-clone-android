package com.swiggyclone.core.ui.language

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import com.swiggyclone.core.designsystem.components.AppChip
import com.swiggyclone.core.ui.R

@Composable
fun LanguageSwitch(
    modifier: Modifier = Modifier,
    onSelect: (AppLanguage) -> Unit = AppLocales::set,
    testTag: String = "language_switch",
) {
    val current = AppLanguage.fromTag(LocalConfiguration.current.locales[0]?.toLanguageTag())
    val next = AppLanguage.entries.first { it != current }
    val description = stringResource(R.string.core_ui_language_switch_to, next.nativeName)
    AppChip(
        label = next.nativeName,
        selected = false,
        onClick = { onSelect(next) },
        modifier = modifier.semantics { contentDescription = description },
        testTag = testTag,
    )
}
