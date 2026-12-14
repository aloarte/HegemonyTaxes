package com.p4r4d0x.hegemonytaxes.presenter.features.roles.state

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Divider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.p4r4d0x.hegemonytaxes.R
import com.p4r4d0x.hegemonytaxes.domain_data.model.HegemonyRole
import com.p4r4d0x.hegemonytaxes.domain_data.model.StateClassInputs
import com.p4r4d0x.hegemonytaxes.domain_data.model.StateClassTaxes
import com.p4r4d0x.hegemonytaxes.domain_data.utils.Constants.CAPITALIST_CLASS_MAX_COMPANIES
import com.p4r4d0x.hegemonytaxes.domain_data.utils.Constants.MIDDLE_CLASS_MAX_COMPANIES
import com.p4r4d0x.hegemonytaxes.domain_data.utils.Constants.STATE_MAX_COMPANIES
import com.p4r4d0x.hegemonytaxes.presenter.UiEvent
import com.p4r4d0x.hegemonytaxes.presenter.UiState
import com.p4r4d0x.hegemonytaxes.presenter.common.AutoCalculateTaxes
import com.p4r4d0x.hegemonytaxes.presenter.common.RoleTitleSection
import com.p4r4d0x.hegemonytaxes.presenter.common.TaxSubToolbar
import com.p4r4d0x.hegemonytaxes.presenter.common.ValueStepperCard
import com.p4r4d0x.hegemonytaxes.presenter.features.roles.state.composables.StateClassGroupHeader
import com.p4r4d0x.hegemonytaxes.presenter.features.roles.state.composables.StateInputsDescription
import com.p4r4d0x.hegemonytaxes.presenter.features.roles.state.composables.TotalReceivedTaxes
import com.p4r4d0x.hegemonytaxes.presenter.ui.model.StepperType
import com.p4r4d0x.hegemonytaxes.presenter.ui.preview.PreviewData
import com.p4r4d0x.hegemonytaxes.presenter.ui.theme.DarkGrey
import com.p4r4d0x.hegemonytaxes.presenter.ui.theme.HegemonyTaxesCalculatorTheme
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.UiConstants.ROLE_SCREEN_BOTTOM_PADDING
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.Utils.buildRoleUiData

@Composable
fun StateClassScreenScrollable(
    modifier: Modifier,
    uiState: UiState,
    onEventTriggered: (UiEvent) -> Unit
) {
    HegemonyTaxesCalculatorTheme {
        val selection = uiState.stateSelection
        var wcPopulation by rememberSaveable { mutableIntStateOf(selection.wcPopulation) }
        var mcExternalCompanies by rememberSaveable { mutableIntStateOf(selection.mcExternalCompaniesWithWorkers) }
        var mcOwnCompanies by rememberSaveable { mutableIntStateOf(selection.mcOwnCompanies) }
        var ccCompanies by rememberSaveable { mutableIntStateOf(selection.ccCompanies) }
        var ccProfit by rememberSaveable { mutableIntStateOf(selection.ccProfit) }
        val roleUi = buildRoleUiData(HegemonyRole.State)
        val taxes = uiState.resultTaxes as? StateClassTaxes

        AutoCalculateTaxes(
            StateClassInputs(
                wcPopulation = wcPopulation,
                mcExternalCompaniesWithWorkers = mcExternalCompanies,
                mcOwnCompanies = mcOwnCompanies,
                ccCompanies = ccCompanies,
                ccProfit = ccProfit
            ),
            onEventTriggered
        )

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
                contentPadding = PaddingValues(bottom = ROLE_SCREEN_BOTTOM_PADDING),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                item { RoleTitleSection(roleUi) }
                item { Divider(thickness = 20.dp, color = Color.Transparent) }
                item { StateInputsDescription() }
                item { Divider(thickness = 10.dp, color = Color.Transparent) }

                item {
                    StateClassGroupHeader(
                        title = stringResource(R.string.name_working_class),
                        subtotal = taxes?.wcTaxes
                    )
                }
                item {
                    ValueStepperCard(
                        label = stringResource(R.string.working_class_population_title),
                        value = wcPopulation,
                        type = StepperType.Numeric(min = 3, max = 10),
                        accentColor = roleUi.mainColor
                    ) { wcPopulation = it }
                }
                item { Divider(thickness = 16.dp, color = Color.Transparent) }

                item {
                    StateClassGroupHeader(
                        title = stringResource(R.string.name_middle_class),
                        subtotal = taxes?.mcTaxes
                    )
                }
                item {
                    ValueStepperCard(
                        label = stringResource(R.string.middle_class_screen_external_companies_with_workers),
                        value = mcExternalCompanies,
                        type = StepperType.Numeric(
                            min = 0,
                            max = STATE_MAX_COMPANIES + CAPITALIST_CLASS_MAX_COMPANIES
                        ),
                        accentColor = roleUi.mainColor
                    ) { mcExternalCompanies = it }
                }
                item { Divider(thickness = 12.dp, color = Color.Transparent) }
                item {
                    ValueStepperCard(
                        label = stringResource(R.string.middle_class_screen_own_companies),
                        value = mcOwnCompanies,
                        type = StepperType.Numeric(min = 0, max = MIDDLE_CLASS_MAX_COMPANIES),
                        accentColor = roleUi.mainColor
                    ) { mcOwnCompanies = it }
                }
                item { Divider(thickness = 16.dp, color = Color.Transparent) }

                item {
                    StateClassGroupHeader(
                        title = stringResource(R.string.name_capitalist_class),
                        subtotal = taxes?.ccTaxes
                    )
                }
                item {
                    ValueStepperCard(
                        label = stringResource(R.string.capitalist_class_screen_companies),
                        value = ccCompanies,
                        type = StepperType.Numeric(min = 0, max = CAPITALIST_CLASS_MAX_COMPANIES),
                        accentColor = roleUi.mainColor
                    ) { ccCompanies = it }
                }
                item { Divider(thickness = 12.dp, color = Color.Transparent) }
                item {
                    ValueStepperCard(
                        label = stringResource(R.string.capitalist_class_screen_revenue),
                        value = ccProfit,
                        type = StepperType.Money(),
                        accentColor = roleUi.mainColor
                    ) { ccProfit = it }
                }
                item { Divider(thickness = 20.dp, color = Color.Transparent) }
                item { TotalReceivedTaxes(uiState, roleUi.mainColor) }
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
