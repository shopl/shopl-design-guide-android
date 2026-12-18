package com.shopl.sdg.template.history.basic

import androidx.compose.ui.graphics.Color
import com.shopl.sdg.component.icon_label.SDGIconLabelIcon
import com.shopl.sdg_common.foundation.SDGColor
import com.shopl.sdg_resource.R

/** 왼쪽 아이콘과 상태 텍스트 */
sealed interface SDGBasicHistoryShowStatus {
    data class True(
        val label: String,
        val labelColor: Color = SDGColor.Neutral700,
        val leftIc: SDGIconLabelIcon = SDGIconLabelIcon(R.drawable.ic_common_circle_s, labelColor),
    ) : SDGBasicHistoryShowStatus

    data object False : SDGBasicHistoryShowStatus
}
