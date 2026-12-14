package com.p4r4d0x.hegemonytaxes.presenter.common

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Divider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.p4r4d0x.hegemonytaxes.domain_data.model.HegemonyRole
import com.p4r4d0x.hegemonytaxes.presenter.ui.model.RoleUiData
import com.p4r4d0x.hegemonytaxes.presenter.ui.preview.PreviewData
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.Utils.buildRoleUiData

@Composable
fun RoleTitleSection(roleUi: RoleUiData) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Divider(thickness = 30.dp, color = Color.Transparent)
        RoleTitleCard(roleUi)
    }
}

@Preview(showBackground = true, backgroundColor = PreviewData.PREVIEW_BACKGROUND)
@Composable
private fun RoleTitleSectionPreview() {
    RoleTitleSection(roleUi = buildRoleUiData(HegemonyRole.WorkingClass))
}
