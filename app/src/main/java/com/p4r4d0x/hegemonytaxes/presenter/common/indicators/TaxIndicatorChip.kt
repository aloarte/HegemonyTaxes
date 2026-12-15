package com.p4r4d0x.hegemonytaxes.presenter.common.indicators

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.p4r4d0x.hegemonytaxes.presenter.ui.model.TaxIndicator
import com.p4r4d0x.hegemonytaxes.presenter.ui.preview.PreviewData
import com.p4r4d0x.hegemonytaxes.presenter.ui.theme.DarkGrey
import com.p4r4d0x.hegemonytaxes.presenter.ui.theme.NunitoFontFamily

@Composable
fun TaxIndicatorChip(
    indicator: TaxIndicator,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val title = stringResource(indicator.titleRes)
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .border(width = 1.5.dp, color = DarkGrey, shape = RoundedCornerShape(50))
            .clickable(role = Role.Button, onClick = onClick)
            .semantics(mergeDescendants = true) {
                contentDescription = "$title: ${indicator.value}"
            }
            .padding(horizontal = 8.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = indicator.icon,
            contentDescription = null,
            modifier = Modifier.size(18.dp),
            tint = DarkGrey
        )
        Text(
            text = indicator.value,
            fontSize = 15.sp,
            fontFamily = NunitoFontFamily,
            fontWeight = FontWeight.ExtraBold,
            color = DarkGrey,
            maxLines = 1
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFBB040)
@Composable
private fun TaxIndicatorChipPreview() {
    TaxIndicatorChip(indicator = PreviewData.uiState.getTaxIndicators().first()) {}
}
