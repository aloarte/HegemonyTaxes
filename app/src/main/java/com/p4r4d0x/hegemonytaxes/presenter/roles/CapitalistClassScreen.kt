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
import androidx.compose.ui.unit.sp
import com.p4r4d0x.hegemonytaxes.R
import com.p4r4d0x.hegemonytaxes.domain_data.model.CapitalistClassInputs
import com.p4r4d0x.hegemonytaxes.domain_data.model.CapitalistClassTaxes
import com.p4r4d0x.hegemonytaxes.domain_data.model.HegemonyRole
import com.p4r4d0x.hegemonytaxes.domain_data.utils.Constants.CAPITALIST_CLASS_MAX_COMPANIES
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
fun CapitalistClassScreenScrollable(
    modifier: Modifier,
    uiState: UiState,
    onEventTriggered: (UiEvent) -> Unit
) {
    HegemonyTaxesCalculatorTheme {
        var companies by rememberSaveable { mutableIntStateOf(uiState.ccSelection.companies) }
        var profit by rememberSaveable { mutableIntStateOf(uiState.ccSelection.profit) }
        val roleUi = buildRoleUiData(HegemonyRole.CapitalistClass)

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
                item { CapitalistClassTaxesDescription() }
                item { Divider(thickness = 10.dp, color = Color.Transparent) }
                item {
                    ValueStepperCard(
                        label = stringResource(R.string.capitalist_class_screen_companies),
                        value = companies,
                        type = StepperType.Numeric(min = 0, max = CAPITALIST_CLASS_MAX_COMPANIES),
                        accentColor = roleUi.mainColor
                    ) { companies = it }
                }
                item { Divider(thickness = 12.dp, color = Color.Transparent) }
                item {
                    ValueStepperCard(
                        label = stringResource(R.string.capitalist_class_screen_revenue),
                        value = profit,
                        type = StepperType.Money(quickIncrements = listOf(10, 50, 100)),
                        accentColor = roleUi.mainColor
                    ) { profit = it }
                }
                item { Divider(thickness = 20.dp, color = Color.Transparent) }
                item {
                    CalculateEmploymentAndCorporateTaxesButton(
                        companies,
                        profit,
                        onEventTriggered
                    )
                }
                item { EmploymentAndCorporateTaxesResult(uiState) }
            }
        }
    }
}


@Composable
fun CapitalistClassTaxesDescription() {
    MultiStyleText(
        modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
        textStyleList = listOf(
            MultipleText(
                stringResource(R.string.capitalist_class_screen_description_start),
                false
            ),
            MultipleText(
                CAPITALIST_CLASS_MAX_COMPANIES.toString(),
                true
            ),
            MultipleText(
                stringResource(R.string.capitalist_class_screen_description_max),
                false
            ),
            MultipleText(
                stringResource(R.string.capitalist_class_screen_current_revenue_before_taxes),
                true
            ),
            MultipleText(
                stringResource(R.string.capitalist_class_screen_period),
                false
            )
        ),
        highlightedStyle = Utils.getHighlightedSpanStyle(DESCRIPTION_TEXT_SIZE),
        regularStyle = Utils.getBoldSpanStyle(DESCRIPTION_TEXT_SIZE)
    )
}

@Composable
fun CalculateEmploymentAndCorporateTaxesButton(
    companies: Int,
    profit: Int,
    onEventTriggered: (UiEvent) -> Unit
) {
    HegemonyButton(
        modifier = Modifier.padding(horizontal = 20.dp),
        text = stringResource(R.string.calculate_btn)
    ) {
        onEventTriggered(
            UiEvent.CalculateTaxes(
                CapitalistClassInputs(
                    companies = companies,
                    profit = profit
                )
            )
        )
    }
}

@Composable
fun EmploymentAndCorporateTaxesResult(uiState: UiState) {
    (uiState.resultTaxes as? CapitalistClassTaxes)?.let { taxes ->
        MultiStyleText(
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 20.dp),
            textStyleList = buildList {
                add(
                    MultipleText(
                        stringResource(R.string.capitalist_class_screen_employment_tax_first),
                        false
                    )
                )
                add(MultipleText("${taxes.employmentTaxResult}₳", true))
                add(
                    MultipleText(
                        stringResource(R.string.capitalist_class_screen_leaving),
                        false
                    )
                )
                add(MultipleText("${taxes.reducedFromRevenue}₳", true))
                add(
                    MultipleText(
                        stringResource(R.string.capitalist_class_screen_of_revenue),
                        false
                    )
                )
                add(MultipleText("${taxes.corporateTaxResult}₳", true))
                add(
                    MultipleText(
                        stringResource(R.string.capitalist_class_screen_total_taxes),
                        false
                    )
                )
                add(MultipleText("${taxes.totalTaxes}₳", true))
                add(
                    MultipleText(
                        stringResource(R.string.capitalist_class_screen_combined_payment),
                        false
                    )
                )
            },
            highlightedStyle = Utils.getHighlightedSpanStyle(16.sp),
            regularStyle = Utils.getBoldSpanStyle(16.sp)
        )
    }
}

@Preview(showSystemUi = true)
@Composable
private fun CapitalistClassScreenPreview() {
    CapitalistClassScreenScrollable(modifier = Modifier, uiState = PreviewData.uiState) {}
}

@Preview(showSystemUi = true)
@Composable
private fun CapitalistClassScreenResultPreview() {
    CapitalistClassScreenScrollable(
        modifier = Modifier,
        uiState = PreviewData.uiState.copy(
            resultTaxes = CapitalistClassTaxes(
                employmentTaxResult = 8,
                corporateTaxResult = 15,
                reducedFromRevenue = 92,
                totalTaxes = 23
            )
        )
    ) {}
}
