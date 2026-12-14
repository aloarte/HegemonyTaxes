package com.p4r4d0x.hegemonytaxes.presenter.features.roles.capitalist.composables

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.p4r4d0x.hegemonytaxes.R
import com.p4r4d0x.hegemonytaxes.domain_data.model.CapitalistClassTaxes
import com.p4r4d0x.hegemonytaxes.presenter.UiState
import com.p4r4d0x.hegemonytaxes.presenter.common.LiveResultCard
import com.p4r4d0x.hegemonytaxes.presenter.common.MultiStyleText
import com.p4r4d0x.hegemonytaxes.presenter.common.animatedAmount
import com.p4r4d0x.hegemonytaxes.presenter.ui.model.MultipleText
import com.p4r4d0x.hegemonytaxes.presenter.ui.preview.PreviewData
import com.p4r4d0x.hegemonytaxes.presenter.ui.theme.CapitalistClass
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.Utils

@Composable
internal fun EmploymentAndCorporateTaxesResult(uiState: UiState, accentColor: Color) {
    (uiState.resultTaxes as? CapitalistClassTaxes)?.let { taxes ->
        LiveResultCard(accentColor = accentColor) {
            MultiStyleText(
                textStyleList = listOf(
                    MultipleText(
                        stringResource(R.string.capitalist_class_screen_employment_tax_first),
                        false
                    ),
                    MultipleText(animatedAmount(taxes.employmentTaxResult), true),
                    MultipleText(stringResource(R.string.capitalist_class_screen_leaving), false),
                    MultipleText(animatedAmount(taxes.reducedFromRevenue), true),
                    MultipleText(
                        stringResource(R.string.capitalist_class_screen_of_revenue),
                        false
                    ),
                    MultipleText(animatedAmount(taxes.corporateTaxResult), true),
                    MultipleText(
                        stringResource(R.string.capitalist_class_screen_total_taxes),
                        false
                    ),
                    MultipleText(animatedAmount(taxes.totalTaxes), true),
                    MultipleText(
                        stringResource(R.string.capitalist_class_screen_combined_payment),
                        false
                    )
                ),
                highlightedStyle = Utils.getHighlightedSpanStyle(16.sp, accentColor),
                regularStyle = Utils.getBoldSpanStyle(16.sp)
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = PreviewData.PREVIEW_BACKGROUND)
@Composable
private fun EmploymentAndCorporateTaxesResultPreview() {
    EmploymentAndCorporateTaxesResult(
        uiState = PreviewData.uiState.copy(
            resultTaxes = CapitalistClassTaxes(
                employmentTaxResult = 6,
                corporateTaxResult = 8,
                reducedFromRevenue = 42,
                totalTaxes = 14
            )
        ),
        accentColor = CapitalistClass
    )
}
