package com.p4r4d0x.hegemonytaxes.presenter.common.indicators

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import com.p4r4d0x.hegemonytaxes.presenter.ui.model.TaxIndicator

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaxIndicatorSheet(
    indicator: TaxIndicator,
    onDismiss: () -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ) {
        TaxIndicatorSheetContent(indicator)
    }
}
