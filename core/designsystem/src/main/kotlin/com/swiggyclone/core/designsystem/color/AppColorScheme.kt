package com.swiggyclone.core.designsystem.color

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/**
 * Semantic colours from the Figma "Color" variable collection (modes Light / Dark).
 * Names are the Figma token paths in camelCase: `bg/default` → [bgDefault], `food/add-strong` → [foodAddStrong].
 * Read them through `AppTheme.colors`; [LightAppColors] and [DarkAppColors] are the two modes.
 */
@Immutable
data class AppColorScheme(
    /** Figma `bg/default`. */
    val bgDefault: Color,
    /** Figma `bg/subtle`. */
    val bgSubtle: Color,
    /** Figma `bg/surface`. */
    val bgSurface: Color,
    /** Figma `bg/raised`. */
    val bgRaised: Color,
    /** Figma `bg/inverse`. */
    val bgInverse: Color,
    /** Figma `brand/primary`. */
    val brandPrimary: Color,
    /** Figma `brand/pressed`. */
    val brandPressed: Color,
    /** Figma `brand/subtle`. */
    val brandSubtle: Color,
    /** Figma `brand/tint`. */
    val brandTint: Color,
    /** Figma `text/primary`. */
    val textPrimary: Color,
    /** Figma `text/secondary`. */
    val textSecondary: Color,
    /** Figma `text/tertiary`. */
    val textTertiary: Color,
    /** Figma `text/disabled`. */
    val textDisabled: Color,
    /** Figma `text/inverse`. */
    val textInverse: Color,
    /** Figma `text/brand`. */
    val textBrand: Color,
    /** Figma `text/on-dark`. */
    val textOnDark: Color,
    /** Figma `text/on-light`. */
    val textOnLight: Color,
    /** Figma `border/default`. */
    val borderDefault: Color,
    /** Figma `border/strong`. */
    val borderStrong: Color,
    /** Figma `border/brand`. */
    val borderBrand: Color,
    /** Figma `status/success`. */
    val statusSuccess: Color,
    /** Figma `status/success-subtle`. */
    val statusSuccessSubtle: Color,
    /** Figma `status/error`. */
    val statusError: Color,
    /** Figma `status/error-subtle`. */
    val statusErrorSubtle: Color,
    /** Figma `status/warning`. */
    val statusWarning: Color,
    /** Figma `status/warning-subtle`. */
    val statusWarningSubtle: Color,
    /** Figma `food/veg`. */
    val foodVeg: Color,
    /** Figma `food/nonveg`. */
    val foodNonveg: Color,
    /** Figma `food/rating`. */
    val foodRating: Color,
    /** Figma `food/add`. */
    val foodAdd: Color,
    /** Figma `food/add-strong`. */
    val foodAddStrong: Color,
    /** Figma `service/instamart`. */
    val serviceInstamart: Color,
    /** Figma `service/dineout`. */
    val serviceDineout: Color,
    /** Figma `service/scenes`. */
    val serviceScenes: Color,
    /** Figma `service/one`. */
    val serviceOne: Color,
    /** Figma `state/disabled-bg`. */
    val stateDisabledBg: Color,
    /** Figma `overlay/scrim`. */
    val overlayScrim: Color,
    /** Figma `header/bg`. */
    val headerBg: Color,
    /** Figma `header/deep`. */
    val headerDeep: Color,
    /** Figma `header/tab-selected`. */
    val headerTabSelected: Color,
    /** Figma `header/text-muted`. */
    val headerTextMuted: Color,
    /** Figma `instamart/bg`. */
    val instamartBg: Color,
    /** Figma `instamart/tint`. */
    val instamartTint: Color,
    /** Figma `instamart/header`. */
    val instamartHeader: Color,
    /** Figma `instamart/ink`. */
    val instamartInk: Color,
    /** Figma `dineout/bg`. */
    val dineoutBg: Color,
    /** Figma `dineout/tint`. */
    val dineoutTint: Color,
    /** Figma `dineout/accent`. */
    val dineoutAccent: Color,
    /** Figma `dineout/ink`. */
    val dineoutInk: Color,
    /** Figma `dineout/hero`. */
    val dineoutHero: Color,
    /** Figma `scenes/bg`. */
    val scenesBg: Color,
    /** Figma `scenes/surface`. */
    val scenesSurface: Color,
    /** Figma `scenes/border`. */
    val scenesBorder: Color,
    /** Figma `one/bg`. */
    val oneBg: Color,
    /** Figma `one/surface`. */
    val oneSurface: Color,
    /** Figma `one/raised`. */
    val oneRaised: Color,
    /** Figma `one/border`. */
    val oneBorder: Color,
    /** Figma `one/text`. */
    val oneText: Color,
    /** Figma `one/text-muted`. */
    val oneTextMuted: Color,
    /** Figma `one/accent`. */
    val oneAccent: Color,
)

/** Figma Color collection, Light mode. */
val LightAppColors = AppColorScheme(
    bgDefault = AppPalette.Neutral.c0,
    bgSubtle = AppPalette.Neutral.c100,
    bgSurface = AppPalette.Neutral.c0,
    bgRaised = AppPalette.Neutral.c0,
    bgInverse = AppPalette.Neutral.c950,
    brandPrimary = AppPalette.Orange.c500,
    brandPressed = AppPalette.Orange.c600,
    brandSubtle = AppPalette.Orange.c50,
    brandTint = AppPalette.Orange.c25,
    textPrimary = AppPalette.Neutral.c950,
    textSecondary = AppPalette.Neutral.c600,
    textTertiary = AppPalette.Neutral.c500,
    textDisabled = AppPalette.Neutral.c400,
    textInverse = AppPalette.Neutral.c0,
    textBrand = AppPalette.Orange.c500,
    textOnDark = AppPalette.Neutral.c0,
    textOnLight = AppPalette.Neutral.c950,
    borderDefault = AppPalette.Neutral.c200,
    borderStrong = AppPalette.Neutral.c300,
    borderBrand = AppPalette.Orange.c500,
    statusSuccess = AppPalette.Green.c500,
    statusSuccessSubtle = AppPalette.Green.c50,
    statusError = AppPalette.Red.c500,
    statusErrorSubtle = AppPalette.Red.c50,
    statusWarning = AppPalette.Yellow.c500,
    statusWarningSubtle = AppPalette.Yellow.c50,
    foodVeg = AppPalette.Green.c600,
    foodNonveg = AppPalette.Red.c500,
    foodRating = AppPalette.Green.c500,
    foodAdd = AppPalette.Green.c500,
    foodAddStrong = AppPalette.Green.c650,
    serviceInstamart = AppPalette.Blue.c500,
    serviceDineout = AppPalette.Teal.c500,
    serviceScenes = AppPalette.Pink.c500,
    serviceOne = AppPalette.Neutral.c950,
    stateDisabledBg = AppPalette.Neutral.c200,
    overlayScrim = Color(0x9902060C),
    headerBg = AppPalette.Night.c800,
    headerDeep = AppPalette.Night.c950,
    headerTabSelected = AppPalette.Night.c600,
    headerTextMuted = AppPalette.Night.c300,
    instamartBg = AppPalette.Blue.c50,
    instamartTint = AppPalette.Blue.c100,
    instamartHeader = AppPalette.Blue.c900,
    instamartInk = AppPalette.Blue.c900,
    dineoutBg = AppPalette.Lime.c50,
    dineoutTint = AppPalette.Lime.c100,
    dineoutAccent = AppPalette.Lime.c300,
    dineoutInk = AppPalette.Lime.c900,
    dineoutHero = AppPalette.Lime.c300,
    scenesBg = AppPalette.Neutral.c950,
    scenesSurface = AppPalette.Dark.surface,
    scenesBorder = AppPalette.Dark.border,
    oneBg = AppPalette.Neutral.c950,
    oneSurface = AppPalette.Dark.surface,
    oneRaised = AppPalette.Dark.raised,
    oneBorder = AppPalette.Dark.border,
    oneText = AppPalette.Neutral.c0,
    oneTextMuted = AppPalette.Neutral.c400,
    oneAccent = AppPalette.Orange.c500,
)

/** Figma Color collection, Dark mode. */
val DarkAppColors = AppColorScheme(
    bgDefault = AppPalette.Dark.bg,
    bgSubtle = AppPalette.Dark.bg,
    bgSurface = AppPalette.Dark.surface,
    bgRaised = AppPalette.Dark.raised,
    bgInverse = AppPalette.Neutral.c0,
    brandPrimary = AppPalette.Orange.c500,
    brandPressed = AppPalette.Orange.c300,
    brandSubtle = AppPalette.Orange.c800,
    brandTint = AppPalette.Dark.raised,
    textPrimary = AppPalette.Neutral.c0,
    textSecondary = AppPalette.Neutral.c400,
    textTertiary = AppPalette.Neutral.c500,
    textDisabled = AppPalette.Neutral.c600,
    textInverse = AppPalette.Neutral.c950,
    textBrand = AppPalette.Orange.c300,
    textOnDark = AppPalette.Neutral.c0,
    textOnLight = AppPalette.Neutral.c950,
    borderDefault = AppPalette.Dark.border,
    borderStrong = AppPalette.Neutral.c700,
    borderBrand = AppPalette.Orange.c300,
    statusSuccess = AppPalette.Green.c500,
    statusSuccessSubtle = AppPalette.Teal.c900,
    statusError = AppPalette.Red.c500,
    statusErrorSubtle = AppPalette.Dark.raised,
    statusWarning = AppPalette.Yellow.c500,
    statusWarningSubtle = AppPalette.Dark.raised,
    foodVeg = AppPalette.Green.c500,
    foodNonveg = AppPalette.Red.c500,
    foodRating = AppPalette.Green.c500,
    foodAdd = AppPalette.Green.c500,
    foodAddStrong = AppPalette.Green.c650,
    serviceInstamart = AppPalette.Blue.c300,
    serviceDineout = AppPalette.Teal.c500,
    serviceScenes = AppPalette.Pink.c500,
    serviceOne = AppPalette.Neutral.c0,
    stateDisabledBg = AppPalette.Dark.border,
    overlayScrim = Color(0xB2000000),
    headerBg = AppPalette.Night.c950,
    headerDeep = AppPalette.Night.c950,
    headerTabSelected = AppPalette.Night.c600,
    headerTextMuted = AppPalette.Night.c300,
    instamartBg = AppPalette.Dark.bg,
    instamartTint = AppPalette.Dark.raised,
    instamartHeader = AppPalette.Blue.c900,
    instamartInk = AppPalette.Blue.c100,
    dineoutBg = AppPalette.Dark.bg,
    dineoutTint = AppPalette.Dark.raised,
    dineoutAccent = AppPalette.Lime.c300,
    dineoutInk = AppPalette.Lime.c100,
    dineoutHero = AppPalette.Lime.c900,
    scenesBg = AppPalette.Neutral.c950,
    scenesSurface = AppPalette.Dark.surface,
    scenesBorder = AppPalette.Dark.border,
    oneBg = AppPalette.Neutral.c950,
    oneSurface = AppPalette.Dark.surface,
    oneRaised = AppPalette.Dark.raised,
    oneBorder = AppPalette.Dark.border,
    oneText = AppPalette.Neutral.c0,
    oneTextMuted = AppPalette.Neutral.c400,
    oneAccent = AppPalette.Orange.c500,
)

/** Every semantic token with its Figma name, for the catalog. */
fun AppColorScheme.tokens(): List<Pair<String, Color>> = listOf(
    "bg/default" to bgDefault,
    "bg/subtle" to bgSubtle,
    "bg/surface" to bgSurface,
    "bg/raised" to bgRaised,
    "bg/inverse" to bgInverse,
    "brand/primary" to brandPrimary,
    "brand/pressed" to brandPressed,
    "brand/subtle" to brandSubtle,
    "brand/tint" to brandTint,
    "text/primary" to textPrimary,
    "text/secondary" to textSecondary,
    "text/tertiary" to textTertiary,
    "text/disabled" to textDisabled,
    "text/inverse" to textInverse,
    "text/brand" to textBrand,
    "text/on-dark" to textOnDark,
    "text/on-light" to textOnLight,
    "border/default" to borderDefault,
    "border/strong" to borderStrong,
    "border/brand" to borderBrand,
    "status/success" to statusSuccess,
    "status/success-subtle" to statusSuccessSubtle,
    "status/error" to statusError,
    "status/error-subtle" to statusErrorSubtle,
    "status/warning" to statusWarning,
    "status/warning-subtle" to statusWarningSubtle,
    "food/veg" to foodVeg,
    "food/nonveg" to foodNonveg,
    "food/rating" to foodRating,
    "food/add" to foodAdd,
    "food/add-strong" to foodAddStrong,
    "service/instamart" to serviceInstamart,
    "service/dineout" to serviceDineout,
    "service/scenes" to serviceScenes,
    "service/one" to serviceOne,
    "state/disabled-bg" to stateDisabledBg,
    "overlay/scrim" to overlayScrim,
    "header/bg" to headerBg,
    "header/deep" to headerDeep,
    "header/tab-selected" to headerTabSelected,
    "header/text-muted" to headerTextMuted,
    "instamart/bg" to instamartBg,
    "instamart/tint" to instamartTint,
    "instamart/header" to instamartHeader,
    "instamart/ink" to instamartInk,
    "dineout/bg" to dineoutBg,
    "dineout/tint" to dineoutTint,
    "dineout/accent" to dineoutAccent,
    "dineout/ink" to dineoutInk,
    "dineout/hero" to dineoutHero,
    "scenes/bg" to scenesBg,
    "scenes/surface" to scenesSurface,
    "scenes/border" to scenesBorder,
    "one/bg" to oneBg,
    "one/surface" to oneSurface,
    "one/raised" to oneRaised,
    "one/border" to oneBorder,
    "one/text" to oneText,
    "one/text-muted" to oneTextMuted,
    "one/accent" to oneAccent,
)

/** Provided by `AppTheme`; defaults to light so previews without a theme still render. */
val LocalAppColors = staticCompositionLocalOf { LightAppColors }
