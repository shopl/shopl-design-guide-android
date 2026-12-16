package com.shopl.sdg.template.thumbnails.single.preview

import com.shopl.sdg.component.thumbnail.SDGThumbnailState
import kotlinx.collections.immutable.PersistentList

internal data class SDGSingleThumbnailsPreviewParameter(
    val thumbnails: PersistentList<SDGThumbnailState>,
)
