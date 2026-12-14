package com.p4r4d0x.hegemonytaxes.presenter.ui.preview

import com.p4r4d0x.hegemonytaxes.domain_data.model.PolicyData
import com.p4r4d0x.hegemonytaxes.domain_data.model.PolicyState
import com.p4r4d0x.hegemonytaxes.domain_data.model.PolicyType
import com.p4r4d0x.hegemonytaxes.presenter.UiState

/**
 * Datos de ejemplo para las @Preview de Compose.
 */
object PreviewData {

    const val PREVIEW_BACKGROUND = 0xFF29373c

    val policies = listOf(
        PolicyData(1, PolicyType.FiscalPolicy, PolicyState.C),
        PolicyData(2, PolicyType.LaborMarket, PolicyState.B),
        PolicyData(3, PolicyType.Taxation, PolicyState.A),
        PolicyData(4, PolicyType.WEHealthcare, PolicyState.B),
        PolicyData(5, PolicyType.WEEducation, PolicyState.C),
        PolicyData(6, PolicyType.ForeignTrade, PolicyState.A),
        PolicyData(7, PolicyType.Immigration, PolicyState.B)
    )

    val uiState = UiState(
        policies = policies,
        taxMultiplier = 3,
        incomeTax = 5,
        taxationPolicyState = PolicyState.A
    )
}
