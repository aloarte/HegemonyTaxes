package com.p4r4d0x.hegemonytaxes.presenter.features.roles.middle.composables

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.p4r4d0x.hegemonytaxes.R
import com.p4r4d0x.hegemonytaxes.domain_data.model.MiddleClassTaxes
import com.p4r4d0x.hegemonytaxes.presenter.UiState
import com.p4r4d0x.hegemonytaxes.presenter.common.MultiStyleText
import com.p4r4d0x.hegemonytaxes.presenter.ui.model.MultipleText
import com.p4r4d0x.hegemonytaxes.presenter.ui.preview.PreviewData
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.UiConstants.DESCRIPTION_TEXT_SIZE
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.Utils

@Composable
internal fun IncomeAndEmploymentTaxesResult(uiState: UiState) {
    (uiState.resultTaxes as? MiddleClassTaxes)?.let { taxes ->
        MultiStyleText(
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 20.dp),
            textStyleList = listOf(
                MultipleText(
                    stringResource(R.string.middle_class_screen_income_tax_calculated),
                    false
                ),
                MultipleText("${taxes.incomeTaxResult}₳", true),
                MultipleText(
                    stringResource(R.string.middle_class_screen_while_employment_tax),
                    false
                ),
                MultipleText("${taxes.employmentTaxResult}₳", true),
                MultipleText(
                    stringResource(R.string.middle_class_screen_total_of),
                    false
                ),
                MultipleText("${taxes.totalTaxes}₳", true),
                MultipleText(
                    stringResource(R.string.middle_class_screen_remember_state_payment),
                    false
                )
            ),
            highlightedStyle = Utils.getHighlightedSpanStyle(DESCRIPTION_TEXT_SIZE),
            regularStyle = Utils.getBoldSpanStyle(DESCRIPTION_TEXT_SIZE)
        )
    }
}

@Preview(showBackground = true, backgroundColor = PreviewData.PREVIEW_BACKGROUND)
@Composable
private fun IncomeAndEmploymentTaxesResultPreview() {
    IncomeAndEmploymentTaxesResult(
        uiState = PreviewData.uiState.copy(
            resultTaxes = MiddleClassTaxes(incomeTaxResult = 10, employmentTaxResult = 6, totalTaxes = 16)
        )
    )
}
