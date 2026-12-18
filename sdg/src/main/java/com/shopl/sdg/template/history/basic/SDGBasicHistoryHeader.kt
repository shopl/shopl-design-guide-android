package com.shopl.sdg.template.history.basic

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.shopl.sdg_common.foundation.SDGColor
import com.shopl.sdg_common.foundation.typography.SDGTypography

/** 기본 텍스트 헤더 또는 여백을 포함해 직접 구성하는 헤더 */
sealed interface SDGBasicHistoryHeader {
    data class OnlyText(
        val text: String,
        val textColor: Color = SDGColor.Neutral400,
        val fontWeight: FontWeight = FontWeight.Normal,
    ) : SDGBasicHistoryHeader

    enum class FontWeight(internal val typography: SDGTypography) {
        Normal(SDGTypography.Body2R),
        Bold(SDGTypography.Body2SB),
    }

    data class Custom(val content: @Composable () -> Unit) : SDGBasicHistoryHeader
}
