package com.p4r4d0x.hegemonytaxes.presenter.ui.model

import androidx.annotation.StringRes
import androidx.compose.ui.graphics.vector.ImageVector

data class TaxIndicator(
    val icon: ImageVector,
    @StringRes val titleRes: Int,
    @StringRes val descriptionRes: Int,
    val value: String,
    val involvedPolicies: String? = null
)
