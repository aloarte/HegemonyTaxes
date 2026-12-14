package com.p4r4d0x.hegemonytaxes.presenter.features.roles.working

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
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
import com.p4r4d0x.hegemonytaxes.domain_data.model.WorkingClassInputs
import com.p4r4d0x.hegemonytaxes.domain_data.model.WorkingClassTaxes
import com.p4r4d0x.hegemonytaxes.presenter.UiEvent
import com.p4r4d0x.hegemonytaxes.presenter.UiState
import com.p4r4d0x.hegemonytaxes.presenter.common.AutoCalculateTaxes
import com.p4r4d0x.hegemonytaxes.presenter.common.RoleTitleSection
import com.p4r4d0x.hegemonytaxes.presenter.common.ScrollToResultOnUpdate
import com.p4r4d0x.hegemonytaxes.presenter.common.TaxSubToolbar
import com.p4r4d0x.hegemonytaxes.presenter.common.ValueStepperCard
import com.p4r4d0x.hegemonytaxes.presenter.features.roles.working.composables.IncomeTaxResult
import com.p4r4d0x.hegemonytaxes.presenter.features.roles.working.composables.PopulationInputDescription
import com.p4r4d0x.hegemonytaxes.presenter.ui.model.StepperType
import com.p4r4d0x.hegemonytaxes.presenter.ui.preview.PreviewData
import com.p4r4d0x.hegemonytaxes.presenter.ui.theme.DarkGrey
import com.p4r4d0x.hegemonytaxes.presenter.ui.theme.HegemonyTaxesCalculatorTheme
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.UiConstants.ROLE_SCREEN_BOTTOM_PADDING
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.Utils.buildRoleUiData

@Composable
fun WorkingClassScreenScrollable(
    modifier: Modifier,
    uiState: UiState,
    onEventTriggered: (UiEvent) -> Unit
) {
    HegemonyTaxesCalculatorTheme {
        var population by rememberSaveable { mutableIntStateOf(uiState.wcSelection.population) }
        val roleUi = buildRoleUiData(HegemonyRole.WorkingClass)
        AutoCalculateTaxes(WorkingClassInputs(population), onEventTriggered)
        val listState = rememberLazyListState()
        ScrollToResultOnUpdate(listState, uiState.resultTaxes)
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
                state = listState,
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                contentPadding = PaddingValues(bottom = ROLE_SCREEN_BOTTOM_PADDING),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                item { RoleTitleSection(roleUi) }
                item { Divider(thickness = 20.dp, color = Color.Transparent) }
                item { PopulationInputDescription() }
                item { Divider(thickness = 10.dp, color = Color.Transparent) }
                item {
                    ValueStepperCard(
                        label = stringResource(R.string.working_class_population_title),
                        value = population,
                        type = StepperType.Numeric(min = 3, max = 10),
                        accentColor = roleUi.mainColor
                    ) { population = it }
                }
                item { Divider(thickness = 20.dp, color = Color.Transparent) }
                item { IncomeTaxResult(uiState, roleUi.mainColor) }
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun WorkingClassScreenPreview() {
    WorkingClassScreenScrollable(modifier = Modifier, uiState = PreviewData.uiState) {}
}

@Preview(showSystemUi = true)
@Composable
private fun WorkingClassScreenResultPreview() {
    WorkingClassScreenScrollable(
        modifier = Modifier,
        uiState = PreviewData.uiState.copy(resultTaxes = WorkingClassTaxes(incomeTaxResult = 12))
    ) {}
}
