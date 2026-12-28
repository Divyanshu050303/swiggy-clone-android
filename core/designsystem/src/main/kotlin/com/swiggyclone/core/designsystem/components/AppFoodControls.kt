package com.swiggyclone.core.designsystem.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.swiggyclone.core.designsystem.R
import com.swiggyclone.core.designsystem.icon.AppIcons
import com.swiggyclone.core.designsystem.shapes.AppShape
import com.swiggyclone.core.designsystem.theme.AppTheme
import com.swiggyclone.core.designsystem.typography.AppTextStyles

enum class AppAddButtonState { Add, Added, SoldOut }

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
        modifier.testTag(testTag).widthIn(min = 116.dp).heightIn(min = 40.dp).background(bg, AppShape.md).border(1.dp, c.borderDefault, AppShape.md)
            .padding(horizontal = 12.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
    ) {
        when (state) {
            AppAddButtonState.Add -> Row(
                Modifier.fillMaxHeight().fadeClickable(onClick = onAdd).testTag("$testTag.add"),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                DsText(stringResource(R.string.ds_add), AppTextStyles.labelLarge, c.foodAdd)
                DsIcon(AppIcons.Plus, 12.dp, c.foodAdd, Modifier.padding(start = 2.dp))
            }
            AppAddButtonState.Added -> {
                DsIcon(AppIcons.Minus, 18.dp, c.foodAdd, Modifier.fadeClickable(onClick = onDecrement).testTag("$testTag.decrement"))
                Box(Modifier.weight(1f), contentAlignment = Alignment.Center) {
                    DsText("$quantity", AppTextStyles.labelLarge, c.foodAdd, Modifier.testTag("$testTag.qty"))
                }
                DsIcon(AppIcons.Plus, 18.dp, c.foodAdd, Modifier.fadeClickable(onClick = onIncrement).testTag("$testTag.increment"))
            }
            AppAddButtonState.SoldOut -> DsText(stringResource(R.string.ds_sold_out), AppTextStyles.labelMedium, c.textDisabled)
        }
    }
}

enum class AppStepperSize(internal val width: Dp, internal val height: Dp) { Medium(96.dp, 36.dp), Small(80.dp, 30.dp) }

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
        modifier.testTag(testTag).widthIn(min = size.width).heightIn(min = size.height).background(c.bgDefault, AppShape.sm)
            .border(1.dp, c.borderDefault, AppShape.sm).padding(horizontal = 8.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        DsIcon(AppIcons.Minus, 16.dp, c.foodAdd, Modifier.fadeClickable(onClick = onDecrement).testTag("$testTag.decrement"))
        DsText("$quantity", AppTextStyles.labelMedium, c.foodAdd, Modifier.testTag("$testTag.qty"))
        DsIcon(AppIcons.Plus, 16.dp, c.foodAdd, Modifier.fadeClickable(onClick = onIncrement).testTag("$testTag.increment"))
    }
}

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

enum class AppRatingStyle { Circle, Pill }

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
            modifier.testTag(testTag).heightIn(min = 22.dp).background(c.foodRating, AppShape.full).padding(horizontal = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            DsIcon(AppIcons.Star, 11.dp, c.textOnDark)
            DsText(rating.orEmpty(), AppTextStyles.labelMedium, c.textOnDark)
        }
    }
}

@Composable
fun AppVegToggle(checked: Boolean, onCheckedChange: (Boolean) -> Unit, modifier: Modifier = Modifier, testTag: String = "veg_toggle") {
    val c = AppTheme.colors
    Column(
        modifier.testTag(testTag).background(c.bgDefault, AppShape.md).fadeClickable { onCheckedChange(!checked) }
            .padding(horizontal = 8.dp, vertical = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        DsText(stringResource(R.string.ds_veg), AppTextStyles.overline, c.textPrimary)
        Box(
            Modifier.size(28.dp, 14.dp).background(if (checked) c.foodVeg else c.borderStrong, RoundedCornerShape(7.dp)).padding(2.dp),
            contentAlignment = if (checked) Alignment.CenterEnd else Alignment.CenterStart,
        ) { Box(Modifier.size(10.dp).background(c.textOnDark, CircleShape)) }
    }
}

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
