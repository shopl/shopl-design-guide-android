package com.shopl.sdg.component.thumbnail.preview

import com.shopl.sdg.component.thumbnail.model.SDGThumbnailState

internal data class SDGReadOnlyThumbnailPreviewParameter(
    val state: SDGThumbnailState,
    val showPlayIcon: Boolean = true,
)
