package com.p4r4d0x.hegemonytaxes.presenter.features.roles.working.composables

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.p4r4d0x.hegemonytaxes.R
import com.p4r4d0x.hegemonytaxes.domain_data.model.WorkingClassTaxes
import com.p4r4d0x.hegemonytaxes.presenter.UiState
import com.p4r4d0x.hegemonytaxes.presenter.common.LiveResultCard
import com.p4r4d0x.hegemonytaxes.presenter.common.MultiStyleText
import com.p4r4d0x.hegemonytaxes.presenter.common.animatedAmount
import com.p4r4d0x.hegemonytaxes.presenter.ui.model.MultipleText
import com.p4r4d0x.hegemonytaxes.presenter.ui.preview.PreviewData
import com.p4r4d0x.hegemonytaxes.presenter.ui.theme.WorkingClass
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.UiConstants.DESCRIPTION_TEXT_SIZE
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.Utils

@Composable
internal fun IncomeTaxResult(uiState: UiState, accentColor: Color) {
    (uiState.resultTaxes as? WorkingClassTaxes)?.let { taxes ->
        LiveResultCard(accentColor = accentColor) {
            MultiStyleText(
                textStyleList = listOf(
                    MultipleText(stringResource(R.string.working_class_screen_tax_result1), false),
                    MultipleText(animatedAmount(taxes.incomeTaxResult), true),
                    MultipleText(stringResource(R.string.working_class_screen_tax_result2), false),
                ),
                highlightedStyle = Utils.getHighlightedSpanStyle(DESCRIPTION_TEXT_SIZE, accentColor),
                regularStyle = Utils.getBoldSpanStyle(DESCRIPTION_TEXT_SIZE)
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = PreviewData.PREVIEW_BACKGROUND)
@Composable
private fun IncomeTaxResultPreview() {
    IncomeTaxResult(
        uiState = PreviewData.uiState.copy(resultTaxes = WorkingClassTaxes(incomeTaxResult = 12)),
        accentColor = WorkingClass
    )
}
