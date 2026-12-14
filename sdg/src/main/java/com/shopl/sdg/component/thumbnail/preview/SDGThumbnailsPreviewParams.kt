package com.shopl.sdg.component.thumbnail.preview

import com.shopl.sdg.component.thumbnail.model.SDGThumbnailsLine
import com.shopl.sdg.component.thumbnail.model.SDGThumbnailsOptions
import com.shopl.sdg.component.thumbnail.model.SDGThumbnailsType

internal data class SDGThumbnailsPreviewParams(
    val type: SDGThumbnailsType,
    val line: SDGThumbnailsLine,
    val options: SDGThumbnailsOptions = SDGThumbnailsOptions(showCount = true),
)
