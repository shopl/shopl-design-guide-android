package com.shopl.sdg.component.thumbnail.preview

import com.shopl.sdg.component.thumbnail.model.SDGThumbnailsLine
import com.shopl.sdg.component.thumbnail.model.SDGThumbnailsShowCount
import com.shopl.sdg.component.thumbnail.model.SDGThumbnailsShowOptionIcon
import com.shopl.sdg.component.thumbnail.model.SDGThumbnailsType

internal data class SDGThumbnailsPreviewParams(
    val type: SDGThumbnailsType,
    val line: SDGThumbnailsLine,
    val showOptionIcon: (index: Int) -> SDGThumbnailsShowOptionIcon = { SDGThumbnailsShowOptionIcon.False },
    val showCount: SDGThumbnailsShowCount = SDGThumbnailsShowCount.False,
)
