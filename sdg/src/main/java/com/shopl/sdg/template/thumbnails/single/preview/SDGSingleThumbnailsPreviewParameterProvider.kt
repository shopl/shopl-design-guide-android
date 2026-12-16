package com.shopl.sdg.template.thumbnails.single.preview

import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import com.shopl.sdg.component.thumbnail.SDGThumbnailState
import com.shopl.sdg_resource.R
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toPersistentList

internal class SDGSingleThumbnailsPreviewParameterProvider :
    PreviewParameterProvider<SDGSingleThumbnailsPreviewParameter> {

    private val video = SDGThumbnailState.Default(imageModel = R.drawable.empty_detail_payment, onClick = {})
    private val photo = video.copy(showPlayIcon = false)

    override val values = sequenceOf(
        사진_한_개(),
        동영상_두_개(),
        사진과_동영상_네_개(),
        사진_다섯_개(),
        동영상_여섯_개(),
        최대_개수_표시(),
        재시도와_빈_상태(),
    )

    private fun 사진_한_개() = SDGSingleThumbnailsPreviewParameter(
        thumbnails = persistentListOf(photo),
    )

    private fun 동영상_두_개() = SDGSingleThumbnailsPreviewParameter(
        thumbnails = persistentListOf(video, video),
    )

    private fun 사진과_동영상_네_개() = SDGSingleThumbnailsPreviewParameter(
        thumbnails = persistentListOf(photo, video, photo, video),
    )

    private fun 사진_다섯_개() = SDGSingleThumbnailsPreviewParameter(
        thumbnails = List(size = 5) { photo }.toPersistentList(),
    )

    private fun 동영상_여섯_개() = SDGSingleThumbnailsPreviewParameter(
        thumbnails = List(size = 6) { video }.toPersistentList(),
    )

    private fun 최대_개수_표시() = SDGSingleThumbnailsPreviewParameter(
        thumbnails = List(size = 1_003) { photo }.toPersistentList(),
    )

    private fun 재시도와_빈_상태() = SDGSingleThumbnailsPreviewParameter(
        thumbnails = persistentListOf(photo, SDGThumbnailState.Retry(onClick = {}), SDGThumbnailState.Empty),
    )
}
