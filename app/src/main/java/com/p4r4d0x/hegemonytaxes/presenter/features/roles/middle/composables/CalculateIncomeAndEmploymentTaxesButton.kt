package com.p4r4d0x.hegemonytaxes.presenter.features.roles.middle.composables

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.p4r4d0x.hegemonytaxes.R
import com.p4r4d0x.hegemonytaxes.domain_data.model.MiddleClassInputs
import com.p4r4d0x.hegemonytaxes.presenter.UiEvent
import com.p4r4d0x.hegemonytaxes.presenter.common.HegemonyButton
import com.p4r4d0x.hegemonytaxes.presenter.ui.preview.PreviewData

@Composable
internal fun CalculateIncomeAndEmploymentTaxesButton(
    companiesWithWorkers: Int,
    ownCompanies: Int,
    onEventTriggered: (UiEvent) -> Unit
) {
    HegemonyButton(
        modifier = Modifier.padding(horizontal = 20.dp),
        text = stringResource(R.string.calculate_btn)
    ) {
        onEventTriggered(
            UiEvent.CalculateTaxes(
                MiddleClassInputs(
                    externalCompaniesWithWorkers = companiesWithWorkers,
                    ownCompanies = ownCompanies
                )
            )
        )
    }
}

@Preview(showBackground = true, backgroundColor = PreviewData.PREVIEW_BACKGROUND)
@Composable
private fun CalculateIncomeAndEmploymentTaxesButtonPreview() {
    CalculateIncomeAndEmploymentTaxesButton(companiesWithWorkers = 2, ownCompanies = 1) {}
}
