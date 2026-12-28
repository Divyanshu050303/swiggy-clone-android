package com.swiggyclone.feature.auth.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.res.stringResource
import com.swiggyclone.feature.auth.ui.R
import androidx.compose.ui.unit.dp
import com.swiggyclone.core.designsystem.shapes.AppShape
import com.swiggyclone.core.designsystem.theme.AppTheme
import com.swiggyclone.feature.auth.ui.state.AuthCopy

@Composable
internal fun PhoneField(
    phone: String,
    onPhoneChange: (String) -> Unit,
    isError: Boolean,
    enabled: Boolean,
    onDone: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val c = AppTheme.colors
    val type = AppTheme.typography
    val source = remember { MutableInteractionSource() }
    val focused by source.collectIsFocusedAsState()
    val (stroke, width) = when {
        isError -> c.statusError to 1.5.dp
        focused -> c.borderBrand to 1.5.dp
        else -> c.borderStrong to 1.dp
    }
    BasicTextField(
        value = phone,
        onValueChange = onPhoneChange,
        enabled = enabled,
        singleLine = true,
        interactionSource = source,
        textStyle = type.bodyLarge.copy(color = c.textPrimary),
        cursorBrush = SolidColor(c.brandPrimary),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone, imeAction = ImeAction.Done),
        keyboardActions = KeyboardActions(onDone = { onDone() }),
        visualTransformation = PhoneGrouping,
        modifier = modifier.fillMaxWidth().testTag("auth_login_phone"),
        decorationBox = { inner ->
            Row(
                Modifier.fillMaxWidth().heightIn(min = 56.dp).background(c.bgDefault, AppShape.md)
                    .border(width, stroke, AppShape.md).padding(horizontal = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text(AuthCopy.COUNTRY_CODE, style = type.bodyLarge, color = c.textPrimary)
                Box(Modifier.width(1.dp).height(24.dp).background(c.borderDefault))
                Box(Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
                    if (phone.isEmpty()) Text(stringResource(R.string.auth_login_placeholder), style = type.bodyLarge, color = c.textDisabled)
                    inner()
                }
            }
        },
    )
}

private object PhoneGrouping : VisualTransformation {
    private const val GROUP = 5

    override fun filter(text: AnnotatedString): TransformedText {
        val raw = text.text
        if (raw.length <= GROUP) return TransformedText(text, OffsetMapping.Identity)
        val grouped = raw.take(GROUP) + " " + raw.drop(GROUP)
        val mapping = object : OffsetMapping {
            override fun originalToTransformed(offset: Int) = if (offset <= GROUP) offset else offset + 1
            override fun transformedToOriginal(offset: Int) = if (offset <= GROUP) offset else offset - 1
        }
        return TransformedText(AnnotatedString(grouped), mapping)
    }
}
