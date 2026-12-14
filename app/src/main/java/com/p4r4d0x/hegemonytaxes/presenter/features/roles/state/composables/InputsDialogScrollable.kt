package com.p4r4d0x.hegemonytaxes.presenter.features.roles.state.composables

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.p4r4d0x.hegemonytaxes.R
import com.p4r4d0x.hegemonytaxes.domain_data.model.HegemonyRole
import com.p4r4d0x.hegemonytaxes.domain_data.utils.Constants.CAPITALIST_CLASS_MAX_COMPANIES
import com.p4r4d0x.hegemonytaxes.domain_data.utils.Constants.MIDDLE_CLASS_MAX_COMPANIES
import com.p4r4d0x.hegemonytaxes.domain_data.utils.Constants.STATE_MAX_COMPANIES
import com.p4r4d0x.hegemonytaxes.presenter.UiEvent
import com.p4r4d0x.hegemonytaxes.presenter.UiState
import com.p4r4d0x.hegemonytaxes.presenter.ui.model.RoleUiData
import com.p4r4d0x.hegemonytaxes.presenter.ui.preview.PreviewData
import com.p4r4d0x.hegemonytaxes.presenter.ui.theme.DarkGrey
import com.p4r4d0x.hegemonytaxes.presenter.ui.theme.White
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.Utils.buildRoleUiData

@Composable
internal fun InputsDialogScrollable(
    uiState: UiState,
    roleUi: RoleUiData,
    onEventTriggered: (UiEvent) -> Unit,
    onDismissed: () -> Unit
) {
    var wcPopulation by remember { mutableStateOf(uiState.stateSelection.wcPopulation.toString()) }
    var mcExternalWorkedCompanies by remember { mutableStateOf(uiState.stateSelection.mcExternalCompaniesWithWorkers.toString()) }
    var mcOwnCompanies by remember { mutableStateOf(uiState.stateSelection.mcOwnCompanies.toString()) }
    var ccCompanies by remember { mutableStateOf(uiState.stateSelection.ccCompanies.toString()) }
    var ccProfit by remember { mutableStateOf(uiState.stateSelection.ccProfit.toString()) }

    Dialog(
        onDismissRequest = onDismissed,
        content = {
            OutlinedCard(
                border = BorderStroke(1.dp, White),
                colors = CardDefaults.outlinedCardColors(
                    contentColor = DarkGrey,
                    containerColor = DarkGrey
                ),
                modifier = Modifier
                    .fillMaxHeight(0.80f)
                    .fillMaxWidth(1f),
                shape = RoundedCornerShape(8.dp)
            ) {
                LazyColumn {
                    item {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 10.dp),
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text(
                                color = White,
                                text = stringResource(R.string.state_class_screen_classes_data),
                                fontSize = 16.sp,
                                style = MaterialTheme.typography.labelMedium,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                    item { Divider(thickness = 10.dp, color = Color.Transparent) }
                    item {
                        RoleInputText(
                            roleUi = roleUi,
                            labelText = stringResource(R.string.state_class_screen_wc_population),
                            inputText = wcPopulation,
                            maxValue = 10,
                            imeAction = ImeAction.Next
                        ) {
                            wcPopulation = it
                        }
                    }
                    item {
                        RoleInputText(
                            roleUi = roleUi,
                            labelText = stringResource(R.string.state_class_screen_mc_external_worked_companies),
                            inputText = mcExternalWorkedCompanies,
                            maxValue = (STATE_MAX_COMPANIES + CAPITALIST_CLASS_MAX_COMPANIES),
                            imeAction = ImeAction.Next
                        ) {
                            mcExternalWorkedCompanies = it
                        }
                    }
                    item {
                        RoleInputText(
                            roleUi = roleUi,
                            labelText = stringResource(R.string.state_class_screen_mc_companies),
                            inputText = mcOwnCompanies,
                            maxValue = MIDDLE_CLASS_MAX_COMPANIES,
                            imeAction = ImeAction.Next
                        ) {
                            mcOwnCompanies = it
                        }
                    }
                    item {
                        RoleInputText(
                            roleUi = roleUi,
                            labelText = stringResource(R.string.state_class_screen_cc_companies),
                            inputText = ccCompanies,
                            maxValue = CAPITALIST_CLASS_MAX_COMPANIES,
                            imeAction = ImeAction.Next
                        ) {
                            ccCompanies = it
                        }
                    }
                    item {
                        RoleInputText(
                            roleUi = roleUi,
                            labelText = stringResource(R.string.state_class_screen_cc_revenue),
                            inputText = ccProfit,
                            maxValue = Int.MAX_VALUE
                        ) {
                            ccProfit = it
                        }
                    }
                    item { Divider(thickness = 20.dp, color = Color.Transparent) }
                    item {
                        StateCalculateTotalTaxesButton(
                            wcPopulation,
                            mcExternalWorkedCompanies,
                            mcOwnCompanies,
                            ccCompanies,
                            ccProfit,
                            onEventTriggered,
                            onDismissed
                        )
                    }
                }
            }
        },
        properties = DialogProperties(
            dismissOnBackPress = true,
            dismissOnClickOutside = true
        )
    )
}

@Preview(showBackground = true, backgroundColor = PreviewData.PREVIEW_BACKGROUND)
@Composable
private fun InputsDialogScrollablePreview() {
    InputsDialogScrollable(
        uiState = PreviewData.uiState,
        roleUi = buildRoleUiData(HegemonyRole.State),
        onEventTriggered = {},
        onDismissed = {}
    )
}
