package com.p4r4d0x.hegemonytaxes.presenter.features.roles.state.composables

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.p4r4d0x.hegemonytaxes.R
import com.p4r4d0x.hegemonytaxes.domain_data.model.StateClassTaxes
import com.p4r4d0x.hegemonytaxes.presenter.UiState
import com.p4r4d0x.hegemonytaxes.presenter.common.LiveResultCard
import com.p4r4d0x.hegemonytaxes.presenter.common.animatedAmount
import com.p4r4d0x.hegemonytaxes.presenter.ui.model.TaxShare
import com.p4r4d0x.hegemonytaxes.presenter.ui.preview.PreviewData
import com.p4r4d0x.hegemonytaxes.presenter.ui.theme.CapitalistClass
import com.p4r4d0x.hegemonytaxes.presenter.ui.theme.MiddleClass
import com.p4r4d0x.hegemonytaxes.presenter.ui.theme.White
import com.p4r4d0x.hegemonytaxes.presenter.ui.theme.WorkingClass
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.UiConstants.RESULT_NUMBER_ANIMATION_DELAY_MS
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.UiConstants.RESULT_NUMBER_ANIMATION_MS

@Composable
internal fun TotalReceivedTaxes(uiState: UiState) {
    (uiState.resultTaxes as? StateClassTaxes)?.let { taxes ->
        val shares = listOf(
            TaxShare(stringResource(R.string.name_working_class), taxes.wcTaxes, WorkingClass),
            TaxShare(stringResource(R.string.name_middle_class), taxes.mcTaxes, MiddleClass),
            TaxShare(stringResource(R.string.name_capitalist_class), taxes.ccTaxes, CapitalistClass)
        )
        LiveResultCard(updateKey = taxes) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.state_class_screen_total_received),
                    color = White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    style = MaterialTheme.typography.labelMedium,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = animatedAmount(taxes.totalTaxes),
                    color = White,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.ExtraBold,
                    style = MaterialTheme.typography.labelMedium
                )
            }
            Spacer(Modifier.height(8.dp))
            TaxShareBar(shares)
            Spacer(Modifier.height(8.dp))
            shares.forEach { TaxShareLegendRow(it) }
        }
    }
}

@Composable
private fun TaxShareBar(shares: List<TaxShare>) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(10.dp)
            .clip(RoundedCornerShape(5.dp))
            .background(White.copy(alpha = 0.1f)),
        horizontalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        shares.forEach { share ->
            val weight by animateFloatAsState(
                targetValue = share.amount.toFloat(),
                animationSpec = tween(
                    durationMillis = RESULT_NUMBER_ANIMATION_MS,
                    delayMillis = RESULT_NUMBER_ANIMATION_DELAY_MS,
                    easing = FastOutSlowInEasing
                ),
                label = "taxShareWeight"
            )
            if (weight > 0f) {
                Box(
                    modifier = Modifier
                        .weight(weight)
                        .fillMaxHeight()
                        .background(share.color)
                )
            }
        }
    }
}

@Composable
private fun TaxShareLegendRow(share: TaxShare) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 3.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .background(share.color, CircleShape)
        )
        Spacer(Modifier.width(8.dp))
        Text(
            text = share.label,
            color = White,
            fontSize = 13.sp,
            style = MaterialTheme.typography.labelMedium,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = animatedAmount(share.amount),
            color = White,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.labelMedium
        )
    }
}

@Preview(showBackground = true, backgroundColor = PreviewData.PREVIEW_BACKGROUND)
@Composable
private fun TotalReceivedTaxesPreview() {
    TotalReceivedTaxes(
        uiState = PreviewData.uiState.copy(
            resultTaxes = StateClassTaxes(wcTaxes = 12, mcTaxes = 16, ccTaxes = 23, totalTaxes = 51)
        )
    )
}

@Preview(showBackground = true, backgroundColor = PreviewData.PREVIEW_BACKGROUND)
@Composable
private fun TotalReceivedTaxesDifferentSizePreview() {
    TotalReceivedTaxes(
        uiState = PreviewData.uiState.copy(
            resultTaxes = StateClassTaxes(wcTaxes = 20, mcTaxes = 70, ccTaxes = 10, totalTaxes = 100)
        )
    )
}

