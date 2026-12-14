package com.p4r4d0x.hegemonytaxes.presenter.features.roles.state

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Divider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.p4r4d0x.hegemonytaxes.R
import com.p4r4d0x.hegemonytaxes.domain_data.model.HegemonyRole
import com.p4r4d0x.hegemonytaxes.domain_data.model.StateClassTaxes
import com.p4r4d0x.hegemonytaxes.presenter.UiEvent
import com.p4r4d0x.hegemonytaxes.presenter.UiState
import com.p4r4d0x.hegemonytaxes.presenter.common.HegemonyButton
import com.p4r4d0x.hegemonytaxes.presenter.common.TaxSubToolbar
import com.p4r4d0x.hegemonytaxes.presenter.common.RoleTitleSection
import com.p4r4d0x.hegemonytaxes.presenter.features.roles.state.composables.InputsDialogScrollable
import com.p4r4d0x.hegemonytaxes.presenter.features.roles.state.composables.StateInputsDescription
import com.p4r4d0x.hegemonytaxes.presenter.features.roles.state.composables.TotalReceivedTaxes
import com.p4r4d0x.hegemonytaxes.presenter.ui.preview.PreviewData
import com.p4r4d0x.hegemonytaxes.presenter.ui.theme.DarkGrey
import com.p4r4d0x.hegemonytaxes.presenter.ui.theme.HegemonyTaxesCalculatorTheme
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.Utils.buildRoleUiData

@Composable
fun StateClassScreenScrollable(
    modifier: Modifier,
    uiState: UiState,
    onEventTriggered: (UiEvent) -> Unit
) {
    val roleUi = buildRoleUiData(HegemonyRole.State)

    HegemonyTaxesCalculatorTheme {
        var showDialog by remember { mutableStateOf(false) }
        if (showDialog) {
            InputsDialogScrollable(uiState, roleUi, onEventTriggered) {
                showDialog = false
            }
        }

        Column(
            modifier = modifier
                .fillMaxHeight()
                .fillMaxWidth()
                .background(DarkGrey),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TaxSubToolbar(uiState)
            Divider(thickness = 10.dp, color = Color.Transparent)
            LazyColumn(
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                item { RoleTitleSection(roleUi) }
                item { Divider(thickness = 20.dp, color = Color.Transparent) }
                item { StateInputsDescription() }
                item { Divider(thickness = 10.dp, color = Color.Transparent) }
                item {
                    HegemonyButton(
                        modifier = Modifier.padding(horizontal = 20.dp),
                        text = stringResource(R.string.state_class_screen_input_data)
                    ) {
                        showDialog = true
                    }
                }
                item { TotalReceivedTaxes(uiState) }
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun StateClassScreenPreview() {
    StateClassScreenScrollable(modifier = Modifier, uiState = PreviewData.uiState) {}
}

@Preview(showSystemUi = true)
@Composable
private fun StateClassScreenResultPreview() {
    StateClassScreenScrollable(
        modifier = Modifier,
        uiState = PreviewData.uiState.copy(
            resultTaxes = StateClassTaxes(wcTaxes = 12, mcTaxes = 16, ccTaxes = 23, totalTaxes = 51)
        )
    ) {}
}
