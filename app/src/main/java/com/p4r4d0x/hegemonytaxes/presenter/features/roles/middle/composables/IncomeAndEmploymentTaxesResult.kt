package com.p4r4d0x.hegemonytaxes.presenter.features.roles.middle.composables

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.p4r4d0x.hegemonytaxes.R
import com.p4r4d0x.hegemonytaxes.domain_data.model.MiddleClassTaxes
import com.p4r4d0x.hegemonytaxes.presenter.UiState
import com.p4r4d0x.hegemonytaxes.presenter.common.LiveResultCard
import com.p4r4d0x.hegemonytaxes.presenter.common.MultiStyleText
import com.p4r4d0x.hegemonytaxes.presenter.common.animatedAmount
import com.p4r4d0x.hegemonytaxes.presenter.ui.model.MultipleText
import com.p4r4d0x.hegemonytaxes.presenter.ui.preview.PreviewData
import com.p4r4d0x.hegemonytaxes.presenter.ui.theme.MiddleClass
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.UiConstants.DESCRIPTION_TEXT_SIZE
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.Utils

@Composable
internal fun IncomeAndEmploymentTaxesResult(uiState: UiState, accentColor: Color) {
    (uiState.resultTaxes as? MiddleClassTaxes)?.let { taxes ->
        LiveResultCard(accentColor = accentColor) {
            MultiStyleText(
                textStyleList = listOf(
                    MultipleText(
                        stringResource(R.string.middle_class_screen_income_tax_calculated),
                        false
                    ),
                    MultipleText(animatedAmount(taxes.incomeTaxResult), true),
                    MultipleText(
                        stringResource(R.string.middle_class_screen_while_employment_tax),
                        false
                    ),
                    MultipleText(animatedAmount(taxes.employmentTaxResult), true),
                    MultipleText(
                        stringResource(R.string.middle_class_screen_total_of),
                        false
                    ),
                    MultipleText(animatedAmount(taxes.totalTaxes), true),
                    MultipleText(
                        stringResource(R.string.middle_class_screen_remember_state_payment),
                        false
                    )
                ),
                highlightedStyle = Utils.getHighlightedSpanStyle(DESCRIPTION_TEXT_SIZE, accentColor),
                regularStyle = Utils.getBoldSpanStyle(DESCRIPTION_TEXT_SIZE)
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = PreviewData.PREVIEW_BACKGROUND)
@Composable
private fun IncomeAndEmploymentTaxesResultPreview() {
    IncomeAndEmploymentTaxesResult(
        uiState = PreviewData.uiState.copy(
            resultTaxes = MiddleClassTaxes(incomeTaxResult = 10, employmentTaxResult = 6, totalTaxes = 16)
        ),
        accentColor = MiddleClass
    )
}
