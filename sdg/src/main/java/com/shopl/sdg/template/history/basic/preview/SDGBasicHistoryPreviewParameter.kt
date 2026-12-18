package com.shopl.sdg.template.history.basic.preview

import androidx.compose.ui.graphics.Color
import com.shopl.sdg.template.history.basic.SDGBasicHistoryBody
import com.shopl.sdg.template.history.basic.SDGBasicHistoryHeader
import com.shopl.sdg.template.history.basic.SDGBasicHistoryPosition
import com.shopl.sdg_common.foundation.SDGColor

internal data class SDGBasicHistoryPreviewParameter(
    val position: SDGBasicHistoryPosition,
    val header: SDGBasicHistoryHeader,
    val dotColor: Color = SDGColor.Neutral400,
    val body: SDGBasicHistoryBody? = null,
)
