package com.p4r4d0x.hegemonytaxes.presenter.roles

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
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
import androidx.compose.ui.unit.dp
import com.p4r4d0x.hegemonytaxes.R
import com.p4r4d0x.hegemonytaxes.domain_data.model.HegemonyRole
import com.p4r4d0x.hegemonytaxes.domain_data.model.WorkingClassInputs
import com.p4r4d0x.hegemonytaxes.domain_data.model.WorkingClassTaxes
import com.p4r4d0x.hegemonytaxes.presenter.UiEvent
import com.p4r4d0x.hegemonytaxes.presenter.UiState
import com.p4r4d0x.hegemonytaxes.presenter.common.HegemonyButton
import com.p4r4d0x.hegemonytaxes.presenter.common.MultiStyleText
import com.p4r4d0x.hegemonytaxes.presenter.common.StepperType
import com.p4r4d0x.hegemonytaxes.presenter.common.TaxSubToolbar
import com.p4r4d0x.hegemonytaxes.presenter.common.ValueStepperCard
import com.p4r4d0x.hegemonytaxes.presenter.roles.compose.RoleTitleSection
import com.p4r4d0x.hegemonytaxes.presenter.ui.data.MultipleText
import com.p4r4d0x.hegemonytaxes.presenter.ui.theme.DarkGrey
import com.p4r4d0x.hegemonytaxes.presenter.ui.theme.HegemonyTaxesCalculatorTheme
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.UiConstants.DESCRIPTION_TEXT_SIZE
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.Utils
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.Utils.buildRoleUiData
import androidx.compose.ui.tooling.preview.Preview
import com.p4r4d0x.hegemonytaxes.presenter.ui.preview.PreviewData

@Composable
fun WorkingClassScreenScrollable(
    modifier: Modifier,
    uiState: UiState,
    onEventTriggered: (UiEvent) -> Unit
) {
    HegemonyTaxesCalculatorTheme {
        var population by rememberSaveable { mutableIntStateOf(uiState.wcSelection.population) }
        val roleUi = buildRoleUiData(HegemonyRole.WorkingClass)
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
                item { CalculateIncomeTaxButton(population, onEventTriggered) }
                item { IncomeTaxResult(uiState) }
            }
        }
    }
}


@Composable
private fun PopulationInputDescription() {
    MultiStyleText(
        modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
        textStyleList = listOf(
            MultipleText(stringResource(R.string.working_class_population_descr_1), false),
            MultipleText(3.toString(), true),
            MultipleText(stringResource(R.string.working_class_population_descr_2), false),
            MultipleText(10.toString(), true)
        ),
        highlightedStyle = Utils.getHighlightedSpanStyle(DESCRIPTION_TEXT_SIZE),
        regularStyle = Utils.getBoldSpanStyle(DESCRIPTION_TEXT_SIZE)
    )
}

@Composable
private fun CalculateIncomeTaxButton(
    population: Int,
    onEventTriggered: (UiEvent) -> Unit
) {
    HegemonyButton(
        modifier = Modifier.padding(horizontal = 20.dp),
        text = stringResource(R.string.calculate_btn)
    ) {
        onEventTriggered(UiEvent.CalculateTaxes(WorkingClassInputs(population)))
    }
}

@Composable
private fun IncomeTaxResult(uiState: UiState) {
    (uiState.resultTaxes as? WorkingClassTaxes)?.let {
        MultiStyleText(
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 20.dp),
            textStyleList = listOf(
                MultipleText(stringResource(R.string.working_class_screen_tax_result1), false),
                MultipleText("${uiState.resultTaxes.incomeTaxResult}₳", true),
                MultipleText(stringResource(R.string.working_class_screen_tax_result2), false),
            ),
            highlightedStyle = Utils.getHighlightedSpanStyle(DESCRIPTION_TEXT_SIZE),
            regularStyle = Utils.getBoldSpanStyle(DESCRIPTION_TEXT_SIZE)
        )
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
