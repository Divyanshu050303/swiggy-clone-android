package com.swiggyclone.core.designsystem.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.swiggyclone.core.designsystem.shapes.AppShape
import com.swiggyclone.core.designsystem.theme.AppTheme
import com.swiggyclone.core.designsystem.typography.AppTextStyles

/** Figma `Button` › Type. */
enum class AppButtonType { Primary, Secondary, Tertiary, Destructive }

/** Figma `Button` › Size: Large 48 dp / Label/Large, Small 36 dp / Label/Medium. */
enum class AppButtonSize(internal val height: Dp, internal val paddingH: Dp, internal val text: TextStyle, internal val icon: Dp) {
    Large(48.dp, 16.dp, AppTextStyles.labelLarge, 18.dp),
    Small(36.dp, 12.dp, AppTextStyles.labelMedium, 16.dp),
}

/**
 * Figma `Button` (page "20 · Components", 4:44): Type × Size × State (Default / Disabled / Loading).
 * Radius 12, gap 8. Disabled is `state/disabled-bg` + `text/disabled` for every type.
 */
@Composable
fun AppButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    type: AppButtonType = AppButtonType.Primary,
    size: AppButtonSize = AppButtonSize.Large,
    enabled: Boolean = true,
    loading: Boolean = false,
    fullWidth: Boolean = true,
    @DrawableRes leadingIcon: Int? = null,
    testTag: String = "button",
) {
    val c = AppTheme.colors
    val disabled = !enabled
    val (fill: Color, fg: Color, stroke: Color?) = when {
        disabled && type != AppButtonType.Tertiary -> Triple(c.stateDisabledBg, c.textDisabled, null)
        disabled -> Triple(Color.Transparent, c.textDisabled, null)
        type == AppButtonType.Primary -> Triple(c.brandPrimary, c.textOnDark, null)
        type == AppButtonType.Secondary -> Triple(c.bgDefault, c.textBrand, c.borderBrand)
        type == AppButtonType.Tertiary -> Triple(Color.Transparent, c.textBrand, null)
        else -> Triple(c.statusError, c.textOnDark, null)
    }
    var m = modifier.testTag(testTag)
    m = if (fullWidth) m.fillMaxWidth() else m
    m = m.height(size.height).background(fill, AppShape.md)
    if (stroke != null) m = m.border(1.5.dp, stroke, AppShape.md)
    m = m.fadeClickable(enabled = enabled && !loading, onClick = onClick).padding(horizontal = size.paddingH)
    Row(m, horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally), verticalAlignment = Alignment.CenterVertically) {
        if (loading) AppSpinner(size = 16.dp, color = fg, strokeWidth = 2.dp, modifier = Modifier.testTag("$testTag.loading"))
        else leadingIcon?.let { DsIcon(it, size.icon, fg) }
        DsText(text, size.text, fg, maxLines = 1)
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun AppButtonPreview() {
    AppTheme(darkTheme = false) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            AppButtonType.entries.forEach { AppButton("Continue", {}, type = it) }
            AppButton("Continue", {}, enabled = false)
            AppButton("Continue", {}, loading = true)
            AppButton("Continue", {}, size = AppButtonSize.Small, fullWidth = false)
        }
    }
}
