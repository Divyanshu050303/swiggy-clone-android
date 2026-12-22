package com.swiggyclone.catalog

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import com.swiggyclone.core.designsystem.catalog.DesignSystemCatalog
import com.swiggyclone.core.designsystem.theme.AppTheme

/** Dev-flavor-only activity that shows every design-system token and component. */
class CatalogActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent { AppTheme(darkTheme = isSystemInDarkTheme()) { DesignSystemCatalog() } }
    }
}
