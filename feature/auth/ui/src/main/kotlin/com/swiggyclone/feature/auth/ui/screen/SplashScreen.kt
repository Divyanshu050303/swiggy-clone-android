package com.swiggyclone.feature.auth.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.swiggyclone.core.designsystem.color.AppColors
import com.swiggyclone.core.designsystem.preview.AppScreenPreviews
import com.swiggyclone.core.designsystem.theme.AppTheme
import com.swiggyclone.feature.auth.api.domain.model.LaunchDestination
import com.swiggyclone.feature.auth.ui.R
import com.swiggyclone.feature.auth.ui.components.StatusBarIcons
import com.swiggyclone.feature.auth.ui.viewmodel.SplashViewModel

@Composable
fun SplashScreen(
    onFinished: (LaunchDestination) -> Unit,
    viewModel: SplashViewModel = hiltViewModel(),
) {
    val context = LocalContext.current
    val finish by rememberUpdatedState(onFinished)
    LaunchedEffect(viewModel) {
        viewModel.start(LocationPermission.granted(context))
        viewModel.events.collect { finish(it) }
    }
    SplashContent()
}

@Composable
internal fun SplashContent(modifier: Modifier = Modifier) {
    val c = AppTheme.colors
    StatusBarIcons(dark = false)
    Column(
        modifier.fillMaxSize().background(c.brandPrimary).systemBarsPadding().testTag("auth_splash"),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(Modifier.weight(300f))
        Box(
            Modifier.size(96.dp).background(AppColors.White, RoundedCornerShape(27)).testTag("auth_splash_logo"),
        ) {
            Image(
                painter = painterResource(R.drawable.feature_auth_ui_splash_pin),
                contentDescription = stringResource(R.string.auth_brand),
                modifier = Modifier.offset(x = 21.dp, y = 19.dp).size(53.dp),
            )
        }
        Spacer(Modifier.height(16.dp))
        Text(stringResource(R.string.auth_brand), style = AppTheme.typography.displayLarge, color = c.textOnDark)
        Spacer(Modifier.weight(288f))
        Text(stringResource(R.string.auth_splash_tagline), style = AppTheme.typography.caption, color = c.textOnDark)
        Spacer(Modifier.height(44.dp))
    }
}

@AppScreenPreviews
@Composable
private fun SplashPreview() {
    AppTheme(darkTheme = false) { SplashContent() }
}
