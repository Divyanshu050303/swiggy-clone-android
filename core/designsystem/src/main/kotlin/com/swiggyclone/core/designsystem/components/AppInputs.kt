package com.swiggyclone.core.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.swiggyclone.core.designsystem.elevation.AppShadows
import com.swiggyclone.core.designsystem.elevation.appShadow
import com.swiggyclone.core.designsystem.icon.AppIcons
import com.swiggyclone.core.designsystem.shapes.AppShape
import com.swiggyclone.core.designsystem.theme.AppTheme
import com.swiggyclone.core.designsystem.typography.AppTextStyles

/**
 * Figma `Search bar` (5:28): 48 dp, radius 12, `border/default`, Elevation/Card. Placeholder in
 * Body/Medium `text/tertiary`, then search icon, a 1 × 24 divider and a mic icon. Tapping opens search.
 */
@Composable
fun AppSearchBar(
    placeholder: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    onMicClick: () -> Unit = {},
    testTag: String = "search_bar",
) {
    val c = AppTheme.colors
    Row(
        modifier.testTag(testTag).fillMaxWidth().height(48.dp).appShadow(AppShadows.card, AppShape.md)
            .background(c.bgDefault, AppShape.md).border(1.dp, c.borderDefault, AppShape.md)
            .fadeClickable(pressedAlpha = 0.9f, onClick = onClick).padding(start = 16.dp, end = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        DsText(placeholder, AppTextStyles.bodyMedium, c.textTertiary, Modifier.weight(1f), maxLines = 1)
        DsIcon(AppIcons.Search, 20.dp, c.textPrimary)
        Box(Modifier.width(1.dp).height(24.dp).background(c.borderDefault))
        DsIcon(AppIcons.Mic, 20.dp, c.brandPrimary, Modifier.fadeClickable(onClick = onMicClick).testTag("$testTag.mic"))
    }
}

/**
 * Figma `Text field` (5:54): floating label (Caption) over value (Body/Large) in a radius-12 box.
 * Default `border/strong` 1; Focused `border/brand` 1.5 + brand label; Error `status/error` 1.5 + helper;
 * Disabled `bg/subtle`.
 */
@Composable
fun AppTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "",
    error: String? = null,
    enabled: Boolean = true,
    testTag: String = "text_field",
) {
    val c = AppTheme.colors
    val source = remember { MutableInteractionSource() }
    val focused by source.collectIsFocusedAsState()
    val (stroke, width) = when {
        error != null -> c.statusError to 1.5.dp
        focused -> c.borderBrand to 1.5.dp
        else -> c.borderStrong to 1.dp
    }
    val labelColor = when {
        error != null -> c.statusError
        focused -> c.textBrand
        else -> c.textTertiary
    }
    Column(modifier.testTag(testTag).fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Column(
            Modifier.fillMaxWidth().background(if (enabled) c.bgDefault else c.bgSubtle, AppShape.md).border(width, stroke, AppShape.md)
                .padding(horizontal = 14.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            DsText(label, AppTextStyles.caption, labelColor)
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                enabled = enabled,
                singleLine = true,
                interactionSource = source,
                textStyle = AppTextStyles.bodyLarge.copy(color = c.textPrimary),
                cursorBrush = SolidColor(c.brandPrimary),
                modifier = Modifier.fillMaxWidth().testTag("$testTag.input"),
                decorationBox = { inner ->
                    Box {
                        if (value.isEmpty()) DsText(placeholder, AppTextStyles.bodyLarge, c.textDisabled)
                        inner()
                    }
                },
            )
        }
        if (error != null) DsText(error, AppTextStyles.caption, c.statusError, Modifier.testTag("$testTag.error"))
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun AppInputsPreview() {
    AppTheme(darkTheme = false) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            AppSearchBar("Search for 'Biryani'", {})
            AppTextField("House / Flat / Floor No.", "", {}, placeholder = "Enter details")
            AppTextField("House / Flat / Floor No.", "Flat 402", {}, error = "Please enter your flat / house number")
            AppTextField("House / Flat / Floor No.", "Not editable", {}, enabled = false)
        }
    }
}
