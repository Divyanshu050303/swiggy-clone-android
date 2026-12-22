package com.swiggyclone.core.designsystem.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.swiggyclone.core.designsystem.theme.AppTheme

/** Indeterminate ring (the Button › Loading "Spinner", 16 dp, 2 dp stroke). */
@Composable
fun AppSpinner(
    modifier: Modifier = Modifier,
    size: Dp = 24.dp,
    color: Color = AppTheme.colors.brandPrimary,
    strokeWidth: Dp = 2.5.dp,
) {
    CircularProgressIndicator(
        modifier = modifier.size(size),
        color = color,
        strokeWidth = strokeWidth,
        trackColor = Color.Transparent,
        strokeCap = StrokeCap.Round,
    )
}

/** Full-area loader: brand spinner centred on `bg/default`. */
@Composable
fun AppLoader(modifier: Modifier = Modifier, testTag: String = "loader") {
    Box(modifier.fillMaxSize().testTag(testTag), contentAlignment = Alignment.Center) {
        AppSpinner(size = 36.dp, strokeWidth = 3.dp)
    }
}

@Preview(showBackground = true)
@Composable
private fun AppLoaderPreview() {
    AppTheme(darkTheme = false) {
        Row(Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            AppSpinner(size = 16.dp, strokeWidth = 2.dp)
            AppSpinner()
            Box(Modifier.size(64.dp)) { AppLoader() }
        }
    }
}
