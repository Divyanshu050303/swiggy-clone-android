package com.swiggyclone.core.designsystem.color

import androidx.compose.ui.graphics.Color

/**
 * Raw colour scales from the Figma "Primitives" variable collection (file zD85CjKkYeqCJF1qk85tdU).
 * Step names follow Figma: `orange/500` → `AppPalette.Orange.c500`, `dark/bg` → `AppPalette.Dark.bg`.
 * Features should use the semantic [AppColorScheme] (`AppTheme.colors`) instead; these exist for the
 * scheme, the catalog and rare one-off needs.
 */
object AppPalette {

    /** Figma `orange/…`. */
    object Orange {
        val c25 = Color(0xFFFDF5EE)
        val c50 = Color(0xFFFFEDE3)
        val c100 = Color(0xFFFAD2BB)
        val c200 = Color(0xFFF8AE88)
        val c300 = Color(0xFFF58B55)
        val c500 = Color(0xFFFF5200)
        val c600 = Color(0xFFE04800)
        val c700 = Color(0xFFB83B00)
        val c800 = Color(0xFF7A2700)
        val all: List<Pair<String, Color>> = listOf("25" to c25, "50" to c50, "100" to c100, "200" to c200, "300" to c300, "500" to c500, "600" to c600, "700" to c700, "800" to c800)
    }

    /** Figma `neutral/…`. */
    object Neutral {
        val c0 = Color(0xFFFFFFFF)
        val c50 = Color(0xFFF7F7F9)
        val c100 = Color(0xFFF0F0F5)
        val c200 = Color(0xFFE9E9EB)
        val c300 = Color(0xFFD4D5D9)
        val c400 = Color(0xFFB5B6BC)
        val c500 = Color(0xFF93959F)
        val c600 = Color(0xFF686B78)
        val c700 = Color(0xFF3D4152)
        val c800 = Color(0xFF282C3F)
        val c900 = Color(0xFF1B1E2B)
        val c950 = Color(0xFF02060C)
        val all: List<Pair<String, Color>> = listOf("0" to c0, "50" to c50, "100" to c100, "200" to c200, "300" to c300, "400" to c400, "500" to c500, "600" to c600, "700" to c700, "800" to c800, "900" to c900, "950" to c950)
    }

    /** Figma `green/…`. */
    object Green {
        val c25 = Color(0xFFF1FAF5)
        val c50 = Color(0xFFE7F6EF)
        val c100 = Color(0xFFC4EAD7)
        val c500 = Color(0xFF1BA672)
        val c600 = Color(0xFF0F8A65)
        val c650 = Color(0xFF1B8A4C)
        val c700 = Color(0xFF0B6E4F)
        val all: List<Pair<String, Color>> = listOf("25" to c25, "50" to c50, "100" to c100, "500" to c500, "600" to c600, "650" to c650, "700" to c700)
    }

    /** Figma `red/…`. */
    object Red {
        val c50 = Color(0xFFFDEDEF)
        val c100 = Color(0xFFF9C9CF)
        val c500 = Color(0xFFE43B4F)
        val c700 = Color(0xFFB3233A)
        val all: List<Pair<String, Color>> = listOf("50" to c50, "100" to c100, "500" to c500, "700" to c700)
    }

    /** Figma `yellow/…`. */
    object Yellow {
        val c50 = Color(0xFFFFF6E6)
        val c500 = Color(0xFFF5A623)
        val c700 = Color(0xFFB26A00)
        val all: List<Pair<String, Color>> = listOf("50" to c50, "500" to c500, "700" to c700)
    }

    /** Figma `blue/…`. */
    object Blue {
        val c50 = Color(0xFFEAF1FF)
        val c100 = Color(0xFFD7E6FF)
        val c200 = Color(0xFFB9D3FF)
        val c300 = Color(0xFF52A8FE)
        val c500 = Color(0xFF0050FF)
        val c900 = Color(0xFF062160)
        val all: List<Pair<String, Color>> = listOf("50" to c50, "100" to c100, "200" to c200, "300" to c300, "500" to c500, "900" to c900)
    }

    /** Figma `teal/…`. */
    object Teal {
        val c50 = Color(0xFFE6F7F1)
        val c500 = Color(0xFF0EAF79)
        val c900 = Color(0xFF104F3A)
        val all: List<Pair<String, Color>> = listOf("50" to c50, "500" to c500, "900" to c900)
    }

    /** Figma `pink/…`. */
    object Pink {
        val c50 = Color(0xFFFEE8F2)
        val c500 = Color(0xFFF31880)
        val all: List<Pair<String, Color>> = listOf("50" to c50, "500" to c500)
    }

    /** Figma `dark/…`. */
    object Dark {
        val bg = Color(0xFF0E1015)
        val surface = Color(0xFF181B22)
        val raised = Color(0xFF22262F)
        val border = Color(0xFF2E333D)
        val all: List<Pair<String, Color>> = listOf("bg" to bg, "surface" to surface, "raised" to raised, "border" to border)
    }

    /** Figma `night/…`. */
    object Night {
        val c300 = Color(0xFFB9A3E3)
        val c600 = Color(0xFF4B1C8C)
        val c800 = Color(0xFF2A0D52)
        val c950 = Color(0xFF16072B)
        val all: List<Pair<String, Color>> = listOf("300" to c300, "600" to c600, "800" to c800, "950" to c950)
    }

    /** Figma `lime/…`. */
    object Lime {
        val c50 = Color(0xFFF3FBE1)
        val c100 = Color(0xFFE3F5B8)
        val c300 = Color(0xFFB8E05C)
        val c900 = Color(0xFF2F4A0A)
        val all: List<Pair<String, Color>> = listOf("50" to c50, "100" to c100, "300" to c300, "900" to c900)
    }

    val White = Neutral.c0
    val Black = Color(0xFF000000)
    val Transparent = Color(0x00000000)

    /** Every scale, for the catalog. */
    val scales: List<Pair<String, List<Pair<String, Color>>>> = listOf("orange" to Orange.all, "neutral" to Neutral.all, "green" to Green.all, "red" to Red.all, "yellow" to Yellow.all, "blue" to Blue.all, "teal" to Teal.all, "pink" to Pink.all, "dark" to Dark.all, "night" to Night.all, "lime" to Lime.all)
}

/** Colours used only inside gradients (image placeholders and media scrims) on Figma page "31 · Home & discovery". */
object GradientColors {
    /** Image placeholder top (`Image` rectangles in cards). */
    val ImageStart = Color(0xFFFFDBBF)
    /** Image placeholder bottom. */
    val ImageEnd = Color(0xFFF59E6B)
    /** Dineout deal tile top. */
    val DealStart = Color(0xFFD4F26B)
    /** Dineout deal tile bottom. */
    val DealEnd = Color(0xFF99D140)
    /** Media scrim: transparent black → 75 % (large card) / 80 % (tile). */
    val ScrimClear = Color(0x00000000)
    val ScrimCard = Color(0xBF000000)
    val ScrimTile = Color(0xCC000000)
    /** Service-tab placeholder artwork. */
    val ServiceArt = Color(0xFFFFCC8C)
}

/** Shadow colours from the Figma effect styles (Elevation/…). */
object ShadowColors {
    /** neutral/950 at 8 %. */
    val Card = Color(0x1402060C)
    /** neutral/950 at 12 %. */
    val Raised = Color(0x1F02060C)
    /** neutral/950 at 18 %. */
    val Floating = Color(0x2E02060C)
    /** orange/500 at 35 %. */
    val Brand = Color(0x59FF5200)
}
