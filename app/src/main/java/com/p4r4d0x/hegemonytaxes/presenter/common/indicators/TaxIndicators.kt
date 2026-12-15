package com.p4r4d0x.hegemonytaxes.presenter.common.indicators

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Payments
import androidx.compose.material.icons.outlined.Percent
import com.p4r4d0x.hegemonytaxes.R
import com.p4r4d0x.hegemonytaxes.domain_data.utils.getIncomeTaxInvolvedPolicies
import com.p4r4d0x.hegemonytaxes.domain_data.utils.getSummary
import com.p4r4d0x.hegemonytaxes.domain_data.utils.getTaxMultiplierInvolvedPolicies
import com.p4r4d0x.hegemonytaxes.presenter.UiState
import com.p4r4d0x.hegemonytaxes.presenter.ui.model.TaxIndicator

fun UiState.getTaxIndicators(): List<TaxIndicator> = listOf(
    TaxIndicator(
        icon = Icons.Outlined.Percent,
        titleRes = R.string.tax_row_tax_multiplier,
        descriptionRes = R.string.tax_indicator_multiplier_description,
        value = "$taxMultiplier",
        involvedPolicies = policies.getTaxMultiplierInvolvedPolicies()?.let {
            listOf(it.taxation, it.weHealthcare, it.weEducation)
                .joinToString(" / ") { policy -> policy.getSummary() }
        }
    ),
    TaxIndicator(
        icon = Icons.Outlined.Payments,
        titleRes = R.string.tax_row_income_tax,
        descriptionRes = R.string.tax_indicator_income_tax_description,
        value = "$incomeTax",
        involvedPolicies = policies.getIncomeTaxInvolvedPolicies()?.let {
            listOf(it.laborMarket, it.taxation)
                .joinToString(" / ") { policy -> policy.getSummary() }
        }
    )
)
