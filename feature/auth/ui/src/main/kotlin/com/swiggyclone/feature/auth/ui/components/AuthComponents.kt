package com.swiggyclone.feature.auth.ui.components

import android.app.Activity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import com.swiggyclone.core.designsystem.layout.screenHeightFraction
import com.swiggyclone.core.designsystem.shapes.AppShape
import com.swiggyclone.core.designsystem.theme.AppTheme
import com.swiggyclone.feature.auth.ui.R

@Composable
internal fun LoginHero(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(R.drawable.feature_auth_ui_login_hero),
        contentDescription = null,
        contentScale = ContentScale.Crop,
        modifier = modifier.fillMaxWidth().height(screenHeightFraction(HeroFraction, HeroMin, HeroMax)).testTag("auth_login_hero"),
    )
}

private const val HeroFraction = 0.375f
private val HeroMin = 160.dp
private val HeroMax = 300.dp

@Composable
internal fun AuthHeading(text: String, modifier: Modifier = Modifier) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(text, style = AppTheme.typography.headlineLarge, color = AppTheme.colors.textPrimary)
        Box(Modifier.size(width = 40.dp, height = 3.dp).background(AppTheme.colors.brandPrimary, AppShape.full))
    }
}

@Composable
internal fun TermsText(modifier: Modifier = Modifier) {
    Text(
        text = stringResource(R.string.auth_login_terms),
        style = AppTheme.typography.caption,
        color = AppTheme.colors.textTertiary,
        modifier = modifier.testTag("auth_login_terms"),
    )
}

@Composable
internal fun StatusBarIcons(dark: Boolean) {
    val view = LocalView.current
    if (view.isInEditMode) return
    DisposableEffect(view, dark) {
        (view.context as? Activity)?.window?.let { WindowCompat.getInsetsController(it, view).isAppearanceLightStatusBars = dark }
        onDispose { }
    }
}
