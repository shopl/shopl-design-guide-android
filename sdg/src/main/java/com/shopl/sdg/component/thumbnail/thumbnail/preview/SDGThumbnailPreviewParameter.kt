package com.shopl.sdg.component.thumbnail.thumbnail.preview

import com.shopl.sdg.component.thumbnail.SDGThumbnailState
import com.shopl.sdg.component.thumbnail.thumbnail.SDGThumbnailShowClearIcon
import com.shopl.sdg.component.thumbnail.thumbnail.SDGThumbnailShowLeftIcon
import com.shopl.sdg_common.foundation.SDGColor
import com.shopl.sdg_resource.R

internal data class SDGThumbnailPreviewParameter(
    val state: SDGThumbnailState,
    val showClearIcon: SDGThumbnailShowClearIcon = SDGThumbnailShowClearIcon.True(onClick = {}),
    val showLeftIcon: SDGThumbnailShowLeftIcon = SDGThumbnailShowLeftIcon.True(
        iconResId = R.drawable.ic_common_check_s,
        iconColor = SDGColor.Neutral0,
        backgroundColor = SDGColor.Neutral900,
        onClick = {},
    ),
)
