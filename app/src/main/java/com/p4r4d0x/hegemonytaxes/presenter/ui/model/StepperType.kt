package com.p4r4d0x.hegemonytaxes.presenter.ui.model

import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.UiConstants.STEPPER_QUICK_INCREMENTS

sealed interface StepperType {
    val min: Int
    val max: Int
    data class Numeric(override val min: Int, override val max: Int) : StepperType {
        init {
            require(min <= max) { "min ($min) must be <= max ($max)" }
        }
    }

    data class Money(
        val quickIncrements: List<Int> = STEPPER_QUICK_INCREMENTS,
        override val min: Int = 0
    ) : StepperType {
        override val max: Int = Int.MAX_VALUE
    }
}

fun StepperType.clamp(value: Long): Int = value.coerceIn(min.toLong(), max.toLong()).toInt()
