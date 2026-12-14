package com.p4r4d0x.hegemonytaxes.presenter.features.roles.state.composables

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.p4r4d0x.hegemonytaxes.R
import com.p4r4d0x.hegemonytaxes.domain_data.model.StateClassTaxes
import com.p4r4d0x.hegemonytaxes.presenter.UiState
import com.p4r4d0x.hegemonytaxes.presenter.common.MultiStyleText
import com.p4r4d0x.hegemonytaxes.presenter.ui.model.MultipleText
import com.p4r4d0x.hegemonytaxes.presenter.ui.preview.PreviewData
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.UiConstants.DESCRIPTION_TEXT_SIZE
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.Utils

@Composable
internal fun TotalReceivedTaxes(uiState: UiState) {
    (uiState.resultTaxes as? StateClassTaxes)?.let {
        MultiStyleText(
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 20.dp),
            textStyleList = listOf(
                MultipleText(
                    stringResource(R.string.state_class_screen_total_taxes_received),
                    false
                ),
                MultipleText(
                    "${uiState.resultTaxes.totalTaxes}₳",
                    true
                ),
                MultipleText(
                    stringResource(R.string.state_class_screen_tax_separator),
                    false
                ),
                MultipleText(
                    "${uiState.resultTaxes.wcTaxes}₳",
                    true
                ),
                MultipleText(
                    stringResource(R.string.state_class_screen_from_working_class),
                    false
                ),
                MultipleText(
                    "${uiState.resultTaxes.mcTaxes}₳",
                    true
                ),
                MultipleText(
                    stringResource(
                        R.string.state_class_screen_from_middle_class
                    ), false
                ),
                MultipleText("${uiState.resultTaxes.ccTaxes}₳", true),
                MultipleText(
                    stringResource(R.string.state_class_screen_from_capitalist_class),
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
private fun TotalReceivedTaxesPreview() {
    TotalReceivedTaxes(
        uiState = PreviewData.uiState.copy(
            resultTaxes = StateClassTaxes(wcTaxes = 12, mcTaxes = 16, ccTaxes = 23, totalTaxes = 51)
        )
    )
}
