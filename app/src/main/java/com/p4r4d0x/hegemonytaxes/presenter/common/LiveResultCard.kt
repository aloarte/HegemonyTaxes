package com.p4r4d0x.hegemonytaxes.presenter.common

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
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
import com.p4r4d0x.hegemonytaxes.presenter.ui.theme.MidDarkGrey
import com.p4r4d0x.hegemonytaxes.presenter.ui.theme.Orange
import com.p4r4d0x.hegemonytaxes.presenter.ui.theme.White
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.UiConstants.LIVE_CALCULATION_DEBOUNCE_MS
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.UiConstants.MONEY_SYMBOL
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.UiConstants.RESULT_HEADER_ICON_SIZE
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.UiConstants.RESULT_NUMBER_ANIMATION_DELAY_MS
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.UiConstants.RESULT_NUMBER_ANIMATION_MS
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.UiConstants.RESULT_SYNC_SPIN_TURNS
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.UiConstants.RESULT_UPDATE_ANIMATION_MS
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
    val animated by animateIntAsState(
        targetValue = value,
        animationSpec = tween(
            durationMillis = RESULT_NUMBER_ANIMATION_MS,
            delayMillis = RESULT_NUMBER_ANIMATION_DELAY_MS,
            easing = FastOutSlowInEasing
        ),
        label = "animatedAmount"
    )
    return "$animated$MONEY_SYMBOL"
}

@Composable
fun LiveResultCard(
    modifier: Modifier = Modifier,
    updateKey: Any?,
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
                    .background(Orange)
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 12.dp)
            ) {
                LiveResultHeader(updateKey)
                Spacer(Modifier.height(6.dp))
                content()
            }
        }
    }
}

@Composable
private fun LiveResultHeader(updateKey: Any?) {
    val rotation = remember { Animatable(0f) }
    var isSpinning by remember { mutableStateOf(false) }
    var lastSeenKey by rememberSaveable { mutableStateOf<Int?>(null) }
    var hasBeenUpdated by rememberSaveable { mutableStateOf(false) }

    LaunchedEffect(updateKey) {
        val key = updateKey.hashCode()
        val previousKey = lastSeenKey
        lastSeenKey = key
        if (previousKey == null || previousKey == key) return@LaunchedEffect
        hasBeenUpdated = true
        isSpinning = true
        rotation.animateTo(
            targetValue = rotation.value + 360f * RESULT_SYNC_SPIN_TURNS,
            animationSpec = tween(
                durationMillis = RESULT_UPDATE_ANIMATION_MS,
                easing = FastOutSlowInEasing
            )
        )
        isSpinning = false
    }

    val tint by animateColorAsState(
        targetValue = if (isSpinning) Orange else White.copy(alpha = 0.6f),
        label = "liveResultHeaderTint"
    )

    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = Icons.Filled.Sync,
            contentDescription = null,
            tint = tint,
            modifier = Modifier
                .size(RESULT_HEADER_ICON_SIZE)
                .rotate(rotation.value)
        )
        Spacer(Modifier.width(6.dp))
        Text(
            text = stringResource(
                when {
                    isSpinning -> R.string.live_result_updating
                    hasBeenUpdated -> R.string.live_result_updated
                    else -> R.string.live_result_idle
                }
            ),
            color = tint,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            style = MaterialTheme.typography.labelSmall
        )
    }
}

@Preview(showBackground = true, backgroundColor = PreviewData.PREVIEW_BACKGROUND)
@Composable
private fun LiveResultCardPreview() {
    LiveResultCard(modifier = Modifier.padding(16.dp), updateKey = 14) {
        Text(text = "Impuestos totales: ${animatedAmount(14)}", color = White)
    }
}
