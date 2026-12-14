package com.p4r4d0x.hegemonytaxes.presenter.common

import androidx.compose.animation.core.animateIntAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.p4r4d0x.hegemonytaxes.R
import com.p4r4d0x.hegemonytaxes.domain_data.model.ResultTaxes
import com.p4r4d0x.hegemonytaxes.domain_data.model.RoleInputs
import com.p4r4d0x.hegemonytaxes.domain_data.model.TaxesNotCalculated
import com.p4r4d0x.hegemonytaxes.presenter.UiEvent
import com.p4r4d0x.hegemonytaxes.presenter.UiEvent.CalculateTaxes
import com.p4r4d0x.hegemonytaxes.presenter.ui.preview.PreviewData
import com.p4r4d0x.hegemonytaxes.presenter.ui.theme.Blue
import com.p4r4d0x.hegemonytaxes.presenter.ui.theme.LiveGreen
import com.p4r4d0x.hegemonytaxes.presenter.ui.theme.MidDarkGrey
import com.p4r4d0x.hegemonytaxes.presenter.ui.theme.White
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.UiConstants.LIVE_CALCULATION_DEBOUNCE_MS
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.UiConstants.MONEY_SYMBOL
import kotlinx.coroutines.delay

@Composable
fun AutoCalculateTaxes(
    inputs: RoleInputs,
    onEventTriggered: (UiEvent) -> Unit
) {
    var isFirstCalculation by remember { mutableStateOf(true) }
    val currentOnEventTriggered by rememberUpdatedState(onEventTriggered)
    LaunchedEffect(inputs) {
        if (isFirstCalculation) {
            isFirstCalculation = false
        } else {
            delay(LIVE_CALCULATION_DEBOUNCE_MS)
        }
        currentOnEventTriggered(CalculateTaxes(inputs))
    }
}

@Composable
fun ScrollToResultOnUpdate(
    listState: LazyListState,
    result: ResultTaxes
) {
    var isFirstResult by remember { mutableStateOf(true) }
    LaunchedEffect(result) {
        if (result is TaxesNotCalculated) return@LaunchedEffect
        if (isFirstResult) {
            isFirstResult = false
            return@LaunchedEffect
        }
        val lastIndex = listState.layoutInfo.totalItemsCount - 1
        if (lastIndex >= 0 && listState.canScrollForward) {
            listState.animateScrollToItem(lastIndex)
        }
    }
}

@Composable
fun animatedAmount(value: Int): String {
    val animated by animateIntAsState(targetValue = value, label = "animatedAmount")
    return "$animated$MONEY_SYMBOL"
}

@Composable
fun LiveResultCard(
    modifier: Modifier = Modifier,
    accentColor: Color,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MidDarkGrey)
    ) {
        Row(modifier = Modifier.height(IntrinsicSize.Min)) {
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .fillMaxHeight()
                    .background(accentColor)
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .background(LiveGreen, CircleShape)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = stringResource(R.string.live_result_hint),
                        color = White.copy(alpha = 0.6f),
                        fontSize = 11.sp,
                        style = MaterialTheme.typography.labelSmall
                    )
                }
                Spacer(Modifier.height(6.dp))
                content()
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = PreviewData.PREVIEW_BACKGROUND)
@Composable
private fun LiveResultCardPreview() {
    LiveResultCard(modifier = Modifier.padding(16.dp), accentColor = Blue) {
        Text(text = "Impuestos totales: ${animatedAmount(14)}", color = White)
    }
}
