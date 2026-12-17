package com.shopl.sdg.template.thumbnails.multi.preview

import com.shopl.sdg.template.thumbnails.multi.SDGMultiThumbnailItem
import kotlinx.collections.immutable.PersistentList

internal data class SDGMultiThumbnailsPreviewParameter(
    val thumbnails: PersistentList<SDGMultiThumbnailItem>,
)
