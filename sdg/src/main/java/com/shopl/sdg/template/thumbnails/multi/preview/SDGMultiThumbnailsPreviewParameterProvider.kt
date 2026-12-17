package com.shopl.sdg.template.thumbnails.multi.preview

import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import com.shopl.sdg.component.thumbnail.SDGThumbnailState
import com.shopl.sdg.component.thumbnail.thumbnail.SDGThumbnailShowClearIcon
import com.shopl.sdg.component.thumbnail.thumbnail.SDGThumbnailShowLeftIcon
import com.shopl.sdg.template.thumbnails.multi.SDGMultiThumbnailItem
import com.shopl.sdg_common.foundation.SDGColor
import com.shopl.sdg_resource.R
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toPersistentList

internal class SDGMultiThumbnailsPreviewParameterProvider :
    PreviewParameterProvider<SDGMultiThumbnailsPreviewParameter> {

    private val photo = SDGMultiThumbnailItem(
        state = SDGThumbnailState.Default(
            imageModel = R.drawable.empty_detail_payment,
            showPlayIcon = false,
            onClick = {},
        ),
        showClearIcon = SDGThumbnailShowClearIcon.True(onClick = {}),
        showLeftIcon = SDGThumbnailShowLeftIcon.False,
    )
    private val video = photo.copy(
        state = SDGThumbnailState.Default(imageModel = R.drawable.empty_detail_payment, onClick = {}),
        showLeftIcon = SDGThumbnailShowLeftIcon.True(
            iconResId = R.drawable.ic_common_check_s,
            iconColor = SDGColor.Neutral0,
            backgroundColor = SDGColor.Neutral900,
            onClick = {},
        ),
    )

    override val values = sequenceOf(
        사진과_동영상_두_개(),
        한_줄_네_개(),
        두_줄_다섯_개(),
        두_줄_여섯_개(),
        여섯_줄_스물한_개(),
        재시도와_빈_상태(),
    )

    private fun 사진과_동영상_두_개() = SDGMultiThumbnailsPreviewParameter(
        thumbnails = persistentListOf(photo, video),
    )

    private fun 한_줄_네_개() = SDGMultiThumbnailsPreviewParameter(
        thumbnails = persistentListOf(photo, video, photo, video),
    )

    private fun 두_줄_다섯_개() = SDGMultiThumbnailsPreviewParameter(
        thumbnails = persistentListOf(photo, video, photo, video, photo),
    )

    private fun 두_줄_여섯_개() = SDGMultiThumbnailsPreviewParameter(
        thumbnails = persistentListOf(video, video, video, video, video, video),
    )

    private fun 여섯_줄_스물한_개() = SDGMultiThumbnailsPreviewParameter(
        thumbnails = List(size = 21) { photo }.toPersistentList(),
    )

    private fun 재시도와_빈_상태() = SDGMultiThumbnailsPreviewParameter(
        thumbnails = persistentListOf(
            photo.copy(showClearIcon = SDGThumbnailShowClearIcon.False),
            photo.copy(state = SDGThumbnailState.Retry(onClick = {})),
            photo.copy(state = SDGThumbnailState.Empty),
        ),
    )
}
