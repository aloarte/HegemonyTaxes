package com.p4r4d0x.hegemonytaxes.presenter.ui.utils

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

object UiConstants {

    val DESCRIPTION_TEXT_SIZE = 15.sp
    const val MONEY_SYMBOL = "₳"

    const val PREFERENCE_WELCOME = "pref_welcome"
    const val HEGEMONY_PREFERENCES_NAME = "preferences_hegemony"

    const val LIVE_CALCULATION_DEBOUNCE_MS = 200L

    val RESULT_HEADER_ICON_SIZE = 16.dp
    const val RESULT_UPDATE_ANIMATION_MS = 1200
    const val RESULT_NUMBER_ANIMATION_MS = 400
    const val RESULT_NUMBER_ANIMATION_DELAY_MS = RESULT_UPDATE_ANIMATION_MS
    const val RESULT_SYNC_SPIN_TURNS = 2

    val ROLE_SCREEN_BOTTOM_PADDING = 32.dp

    // ValueStepper
    val STEPPER_QUICK_INCREMENTS = listOf(10, 50, 100)
    val STEPPER_BUTTON_SHAPE = RoundedCornerShape(8.dp)
    val STEPPER_BUTTON_HEIGHT = 44.dp
    val STEPPER_ICON_SIZE = 22.dp
    val STEPPER_BUTTON_FONT_SIZE = 14.sp
    val STEPPER_BUTTON_MIN_FONT_SIZE = 9.sp

    val SLIDER_THUMB_SIZE = 20.dp
    val SLIDER_TRACK_HEIGHT = 4.dp
    val SLIDER_TICK_RADIUS = 1.dp
}
