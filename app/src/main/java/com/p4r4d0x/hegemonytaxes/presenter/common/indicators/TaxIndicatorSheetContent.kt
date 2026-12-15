package com.p4r4d0x.hegemonytaxes.presenter.common.indicators

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.p4r4d0x.hegemonytaxes.R
import com.p4r4d0x.hegemonytaxes.presenter.ui.model.TaxIndicator
import com.p4r4d0x.hegemonytaxes.presenter.ui.preview.PreviewData
import com.p4r4d0x.hegemonytaxes.presenter.ui.theme.DarkGrey
import com.p4r4d0x.hegemonytaxes.presenter.ui.theme.Grey
import com.p4r4d0x.hegemonytaxes.presenter.ui.theme.NunitoFontFamily
import com.p4r4d0x.hegemonytaxes.presenter.ui.theme.Orange

@Composable
fun TaxIndicatorSheetContent(indicator: TaxIndicator, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(
                start = 24.dp,
                end = 24.dp,
                bottom = 32.dp
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = stringResource(indicator.titleRes),
            fontSize = 18.sp,
            fontFamily = NunitoFontFamily,
            fontWeight = FontWeight.Bold,
            color = DarkGrey
        )
        Text(
            text = indicator.value,
            fontSize = 40.sp,
            fontFamily = NunitoFontFamily,
            fontWeight = FontWeight.Black,
            color = Orange
        )
        Text(
            text = stringResource(indicator.descriptionRes),
            fontSize = 14.sp,
            fontFamily = NunitoFontFamily,
            color = DarkGrey,
            textAlign = TextAlign.Center
        )
        indicator.involvedPolicies?.let { policies ->
            Text(
                text = stringResource(R.string.tax_indicator_involved_policies, policies),
                fontSize = 14.sp,
                fontFamily = NunitoFontFamily,
                fontWeight = FontWeight.Bold,
                color = Grey,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TaxIndicatorSheetContentMultiplierPreview() {
    TaxIndicatorSheetContent(indicator = PreviewData.uiState.getTaxIndicators()[0])
}

@Preview(showBackground = true)
@Composable
private fun TaxIndicatorSheetContentIncomeTaxPreview() {
    TaxIndicatorSheetContent(indicator = PreviewData.uiState.getTaxIndicators()[1])
}
