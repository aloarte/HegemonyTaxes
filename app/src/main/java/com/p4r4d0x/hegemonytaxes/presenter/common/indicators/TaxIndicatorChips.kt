package com.p4r4d0x.hegemonytaxes.presenter.common.indicators

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.p4r4d0x.hegemonytaxes.presenter.ui.model.TaxIndicator
import com.p4r4d0x.hegemonytaxes.presenter.ui.preview.PreviewData

@Composable
fun TaxIndicatorChips(
    indicators: List<TaxIndicator>,
    modifier: Modifier = Modifier
) {
    var selectedIndex by rememberSaveable { mutableStateOf<Int?>(null) }

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        indicators.forEachIndexed { index, indicator ->
            TaxIndicatorChip(indicator = indicator) { selectedIndex = index }
        }
    }

    selectedIndex?.let { indicators.getOrNull(it) }?.let { indicator ->
        TaxIndicatorSheet(indicator = indicator) { selectedIndex = null }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFBB040)
@Composable
private fun TaxIndicatorChipsPreview() {
    TaxIndicatorChips(indicators = PreviewData.uiState.getTaxIndicators())
}
