package com.p4r4d0x.hegemonytaxes.presenter.features.roles.capitalist.composables

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.p4r4d0x.hegemonytaxes.R
import com.p4r4d0x.hegemonytaxes.domain_data.utils.Constants.CAPITALIST_CLASS_MAX_COMPANIES
import com.p4r4d0x.hegemonytaxes.presenter.common.MultiStyleText
import com.p4r4d0x.hegemonytaxes.presenter.ui.model.MultipleText
import com.p4r4d0x.hegemonytaxes.presenter.ui.preview.PreviewData
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.UiConstants.DESCRIPTION_TEXT_SIZE
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.Utils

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

@Preview(showBackground = true, backgroundColor = PreviewData.PREVIEW_BACKGROUND)
@Composable
private fun CapitalistClassTaxesDescriptionPreview() {
    CapitalistClassTaxesDescription()
}
