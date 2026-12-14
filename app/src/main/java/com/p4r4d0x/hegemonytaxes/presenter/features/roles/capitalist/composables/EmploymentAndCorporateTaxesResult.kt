package com.p4r4d0x.hegemonytaxes.presenter.features.roles.capitalist.composables

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.p4r4d0x.hegemonytaxes.R
import com.p4r4d0x.hegemonytaxes.domain_data.model.CapitalistClassTaxes
import com.p4r4d0x.hegemonytaxes.presenter.UiState
import com.p4r4d0x.hegemonytaxes.presenter.common.MultiStyleText
import com.p4r4d0x.hegemonytaxes.presenter.ui.model.MultipleText
import com.p4r4d0x.hegemonytaxes.presenter.ui.preview.PreviewData
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.Utils

@Composable
fun EmploymentAndCorporateTaxesResult(uiState: UiState) {
    (uiState.resultTaxes as? CapitalistClassTaxes)?.let { taxes ->
        MultiStyleText(
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 20.dp),
            textStyleList = buildList {
                add(
                    MultipleText(
                        stringResource(R.string.capitalist_class_screen_employment_tax_first),
                        false
                    )
                )
                add(MultipleText("${taxes.employmentTaxResult}₳", true))
                add(
                    MultipleText(
                        stringResource(R.string.capitalist_class_screen_leaving),
                        false
                    )
                )
                add(MultipleText("${taxes.reducedFromRevenue}₳", true))
                add(
                    MultipleText(
                        stringResource(R.string.capitalist_class_screen_of_revenue),
                        false
                    )
                )
                add(MultipleText("${taxes.corporateTaxResult}₳", true))
                add(
                    MultipleText(
                        stringResource(R.string.capitalist_class_screen_total_taxes),
                        false
                    )
                )
                add(MultipleText("${taxes.totalTaxes}₳", true))
                add(
                    MultipleText(
                        stringResource(R.string.capitalist_class_screen_combined_payment),
                        false
                    )
                )
            },
            highlightedStyle = Utils.getHighlightedSpanStyle(16.sp),
            regularStyle = Utils.getBoldSpanStyle(16.sp)
        )
    }
}

@Preview(showBackground = true, backgroundColor = PreviewData.PREVIEW_BACKGROUND)
@Composable
private fun EmploymentAndCorporateTaxesResultPreview() {
    EmploymentAndCorporateTaxesResult(
        uiState = PreviewData.uiState.copy(
            resultTaxes = CapitalistClassTaxes(
                employmentTaxResult = 8,
                corporateTaxResult = 15,
                reducedFromRevenue = 92,
                totalTaxes = 23
            )
        )
    )
}
