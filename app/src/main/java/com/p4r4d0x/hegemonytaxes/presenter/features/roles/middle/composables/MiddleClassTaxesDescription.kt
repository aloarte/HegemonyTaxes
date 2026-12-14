package com.p4r4d0x.hegemonytaxes.presenter.features.roles.middle.composables

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.p4r4d0x.hegemonytaxes.R
import com.p4r4d0x.hegemonytaxes.domain_data.utils.Constants.CAPITALIST_CLASS_MAX_COMPANIES
import com.p4r4d0x.hegemonytaxes.domain_data.utils.Constants.MIDDLE_CLASS_MAX_COMPANIES
import com.p4r4d0x.hegemonytaxes.domain_data.utils.Constants.STATE_MAX_COMPANIES
import com.p4r4d0x.hegemonytaxes.presenter.common.MultiStyleText
import com.p4r4d0x.hegemonytaxes.presenter.ui.model.MultipleText
import com.p4r4d0x.hegemonytaxes.presenter.ui.preview.PreviewData
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.UiConstants.DESCRIPTION_TEXT_SIZE
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.Utils

@Composable
internal fun MiddleClassTaxesDescription() {
    MultiStyleText(
        modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
        textStyleList = listOf(
            MultipleText(
                stringResource(R.string.middle_class_screen_description_start),
                false
            ),
            MultipleText(
                (CAPITALIST_CLASS_MAX_COMPANIES + STATE_MAX_COMPANIES).toString(),
                true
            ),
            MultipleText(
                stringResource(R.string.middle_class_screen_max),
                false
            ),
            MultipleText(
                stringResource(R.string.middle_class_screen_and_your_companies),
                false
            ),
            MultipleText(
                MIDDLE_CLASS_MAX_COMPANIES.toString(),
                true
            ),
            MultipleText(
                stringResource(
                    R.string.middle_class_screen_max
                ),
                false
            )
        ),
        highlightedStyle = Utils.getHighlightedSpanStyle(DESCRIPTION_TEXT_SIZE),
        regularStyle = Utils.getBoldSpanStyle(DESCRIPTION_TEXT_SIZE)
    )
}

@Preview(showBackground = true, backgroundColor = PreviewData.PREVIEW_BACKGROUND)
@Composable
private fun MiddleClassTaxesDescriptionPreview() {
    MiddleClassTaxesDescription()
}
