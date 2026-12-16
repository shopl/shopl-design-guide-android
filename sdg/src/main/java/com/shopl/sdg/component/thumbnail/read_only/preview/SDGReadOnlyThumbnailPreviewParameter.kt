package com.shopl.sdg.component.thumbnail.read_only.preview

import com.shopl.sdg.component.thumbnail.SDGThumbnailState

internal data class SDGReadOnlyThumbnailPreviewParameter(
    val state: SDGThumbnailState,
    val showPlayIcon: Boolean = true,
)
