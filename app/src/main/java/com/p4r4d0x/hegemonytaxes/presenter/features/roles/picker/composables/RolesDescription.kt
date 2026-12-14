package com.p4r4d0x.hegemonytaxes.presenter.features.roles.picker.composables

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.p4r4d0x.hegemonytaxes.R
import com.p4r4d0x.hegemonytaxes.domain_data.utils.getInvolvedTaxPoliciesSummary
import com.p4r4d0x.hegemonytaxes.presenter.UiState
import com.p4r4d0x.hegemonytaxes.presenter.common.MultiStyleText
import com.p4r4d0x.hegemonytaxes.presenter.ui.model.MultipleText
import com.p4r4d0x.hegemonytaxes.presenter.ui.preview.PreviewData
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.UiConstants.DESCRIPTION_TEXT_SIZE
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.Utils

@Composable
fun RolesDescription(state: UiState) {
    Column(
        modifier = Modifier
            .padding(horizontal = 20.dp, vertical = 5.dp)
            .fillMaxWidth()
    ) {
        state.policies.getInvolvedTaxPoliciesSummary()?.let { policiesSummary ->
            MultiStyleText(
                modifier = Modifier,
                textStyleList = listOf(
                    MultipleText(
                        stringResource(R.string.roles_description_tax_multiplier),
                        false
                    ),
                    MultipleText(state.taxMultiplier.toString(), true),
                    MultipleText(
                        stringResource(R.string.roles_description_taxation_labor_policies),
                        false
                    ),
                    MultipleText(policiesSummary, true),
                    MultipleText(
                        stringResource(R.string.roles_description_next_tax_calculations),
                        false
                    ),
                    MultipleText(
                        stringResource(R.string.roles_description_pick_role),
                        false
                    )
                ),
                highlightedStyle = Utils.getHighlightedSpanStyle(DESCRIPTION_TEXT_SIZE),
                regularStyle = Utils.getBoldSpanStyle(DESCRIPTION_TEXT_SIZE)
            )
        }

    }
}

@Preview(showBackground = true, backgroundColor = PreviewData.PREVIEW_BACKGROUND)
@Composable
private fun RolesDescriptionPreview() {
    RolesDescription(state = PreviewData.uiState)
}
