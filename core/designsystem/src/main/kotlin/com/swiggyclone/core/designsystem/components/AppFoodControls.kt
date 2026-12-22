package com.swiggyclone.core.designsystem.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.swiggyclone.core.designsystem.icon.AppIcons
import com.swiggyclone.core.designsystem.shapes.AppShape
import com.swiggyclone.core.designsystem.theme.AppTheme
import com.swiggyclone.core.designsystem.typography.AppTextStyles

/** Figma `Add button` › State. */
enum class AppAddButtonState { Add, Added, SoldOut }

/**
 * Figma `Add button` (4:57): 116 × 40, radius 12, `border/default`. "ADD +" in `food/add` Label/Large;
 * Added shows a − qty + stepper; Sold out is `bg/subtle` with "SOLD OUT" in `text/disabled`.
 */
@Composable
fun AppAddButton(
    state: AppAddButtonState,
    onAdd: () -> Unit,
    modifier: Modifier = Modifier,
    quantity: Int = 1,
    onIncrement: () -> Unit = onAdd,
    onDecrement: () -> Unit = {},
    testTag: String = "add_button",
) {
    val c = AppTheme.colors
    val bg = if (state == AppAddButtonState.SoldOut) c.bgSubtle else c.bgDefault
    Row(
        modifier.testTag(testTag).size(116.dp, 40.dp).background(bg, AppShape.md).border(1.dp, c.borderDefault, AppShape.md)
            .padding(horizontal = 12.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
    ) {
        when (state) {
            AppAddButtonState.Add -> Row(
                Modifier.fillMaxHeight().fadeClickable(onClick = onAdd).testTag("$testTag.add"),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                DsText("ADD", AppTextStyles.labelLarge, c.foodAdd)
                DsIcon(AppIcons.Plus, 12.dp, c.foodAdd, Modifier.padding(start = 2.dp))
            }
            AppAddButtonState.Added -> {
                DsIcon(AppIcons.Minus, 18.dp, c.foodAdd, Modifier.fadeClickable(onClick = onDecrement).testTag("$testTag.decrement"))
                Box(Modifier.weight(1f), contentAlignment = Alignment.Center) {
                    DsText("$quantity", AppTextStyles.labelLarge, c.foodAdd, Modifier.testTag("$testTag.qty"))
                }
                DsIcon(AppIcons.Plus, 18.dp, c.foodAdd, Modifier.fadeClickable(onClick = onIncrement).testTag("$testTag.increment"))
            }
            AppAddButtonState.SoldOut -> DsText("SOLD OUT", AppTextStyles.labelMedium, c.textDisabled)
        }
    }
}

/** Figma `Quantity stepper` › Size: Medium 96 × 36, Small 80 × 30. */
enum class AppStepperSize(internal val width: Dp, internal val height: Dp) { Medium(96.dp, 36.dp), Small(80.dp, 30.dp) }

/** Figma `Quantity stepper` (4:70): radius 8, `border/default`, − qty + in `food/add`. */
@Composable
fun AppQuantityStepper(
    quantity: Int,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit,
    modifier: Modifier = Modifier,
    size: AppStepperSize = AppStepperSize.Medium,
    testTag: String = "stepper",
) {
    val c = AppTheme.colors
    Row(
        modifier.testTag(testTag).size(size.width, size.height).background(c.bgDefault, AppShape.sm)
            .border(1.dp, c.borderDefault, AppShape.sm).padding(horizontal = 8.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        DsIcon(AppIcons.Minus, 16.dp, c.foodAdd, Modifier.fadeClickable(onClick = onDecrement).testTag("$testTag.decrement"))
        DsText("$quantity", AppTextStyles.labelMedium, c.foodAdd, Modifier.testTag("$testTag.qty"))
        DsIcon(AppIcons.Plus, 16.dp, c.foodAdd, Modifier.fadeClickable(onClick = onIncrement).testTag("$testTag.increment"))
    }
}

/** Figma `Veg mark` (4:75): 16 dp square, radius 3, 1.5 dp border; dot (veg) or triangle (non-veg). */
@Composable
fun AppVegMark(veg: Boolean, modifier: Modifier = Modifier, size: Dp = 16.dp, testTag: String = "veg_mark") {
    val c = AppTheme.colors
    val ink = if (veg) c.foodVeg else c.foodNonveg
    Box(
        modifier.testTag(testTag).size(size).background(c.bgDefault, RoundedCornerShape(3.dp)).border(1.5.dp, ink, RoundedCornerShape(3.dp)),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(Modifier.size(size / 2)) {
            if (veg) drawCircle(ink)
            else drawPath(Path().apply {
                moveTo(this@Canvas.size.width / 2, 0f)
                lineTo(this@Canvas.size.width, this@Canvas.size.height)
                lineTo(0f, this@Canvas.size.height)
                close()
            }, ink)
        }
    }
}

/** Figma `Rating badge` › Style. */
enum class AppRatingStyle { Circle, Pill }

/** Figma `Rating badge` (4:83): `food/rating` circle with a star (18 dp) or pill with star + value. */
@Composable
fun AppRatingBadge(
    modifier: Modifier = Modifier,
    rating: String? = null,
    style: AppRatingStyle = if (rating == null) AppRatingStyle.Circle else AppRatingStyle.Pill,
    testTag: String = "rating_badge",
) {
    val c = AppTheme.colors
    if (style == AppRatingStyle.Circle) {
        Box(modifier.testTag(testTag).size(18.dp).background(c.foodRating, CircleShape), contentAlignment = Alignment.Center) {
            DsIcon(AppIcons.Star, 11.dp, c.textOnDark)
        }
    } else {
        Row(
            modifier.testTag(testTag).height(22.dp).background(c.foodRating, AppShape.full).padding(horizontal = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            DsIcon(AppIcons.Star, 11.dp, c.textOnDark)
            DsText(rating.orEmpty(), AppTextStyles.labelMedium, c.textOnDark)
        }
    }
}

/** Figma `Veg toggle` (20:175): 44 × 42 card with "VEG" overline over a 28 × 14 switch track. */
@Composable
fun AppVegToggle(checked: Boolean, onCheckedChange: (Boolean) -> Unit, modifier: Modifier = Modifier, testTag: String = "veg_toggle") {
    val c = AppTheme.colors
    Column(
        modifier.testTag(testTag).background(c.bgDefault, AppShape.md).fadeClickable { onCheckedChange(!checked) }
            .padding(horizontal = 8.dp, vertical = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        DsText("Veg", AppTextStyles.overline, c.textPrimary)
        Box(
            Modifier.size(28.dp, 14.dp).background(if (checked) c.foodVeg else c.borderStrong, RoundedCornerShape(7.dp)).padding(2.dp),
            contentAlignment = if (checked) Alignment.CenterEnd else Alignment.CenterStart,
        ) { Box(Modifier.size(10.dp).background(c.textOnDark, CircleShape)) }
    }
}

/** Figma `Selection control` (4:140): 20 dp radio (ring + 10 dp dot) or checkbox (radius 4, check). */
@Composable
fun AppSelectionControl(checked: Boolean, modifier: Modifier = Modifier, radio: Boolean = true, testTag: String = "selection") {
    val c = AppTheme.colors
    val shape = if (radio) CircleShape else RoundedCornerShape(4.dp)
    val base = modifier.testTag(testTag).size(20.dp)
    when {
        radio && checked -> Box(base.background(c.bgDefault, shape).border(2.dp, c.foodAdd, shape), contentAlignment = Alignment.Center) {
            Box(Modifier.size(10.dp).background(c.foodAdd, CircleShape))
        }
        !radio && checked -> Box(base.background(c.foodAdd, shape), contentAlignment = Alignment.Center) {
            DsIcon(AppIcons.Check, 14.dp, c.textOnDark)
        }
        else -> Box(base.background(c.bgDefault, shape).border(1.5.dp, c.borderStrong, shape))
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun AppFoodControlsPreview() {
    AppTheme(darkTheme = false) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AppAddButton(AppAddButtonState.Add, {})
                AppAddButton(AppAddButtonState.Added, {}, quantity = 2)
            }
            AppAddButton(AppAddButtonState.SoldOut, {})
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                AppQuantityStepper(2, {}, {})
                AppQuantityStepper(2, {}, {}, size = AppStepperSize.Small)
                AppVegMark(true)
                AppVegMark(false)
                AppRatingBadge()
                AppRatingBadge(rating = "4.4")
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                AppVegToggle(true, {})
                AppVegToggle(false, {})
                AppSelectionControl(true)
                AppSelectionControl(false)
                AppSelectionControl(true, radio = false)
                AppSelectionControl(false, radio = false)
                Box(Modifier.width(1.dp))
            }
        }
    }
}
