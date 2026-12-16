package com.shopl.sdg.component.thumbnail.thumbnail.preview

import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import com.shopl.sdg.component.thumbnail.SDGThumbnailState
import com.shopl.sdg.component.thumbnail.thumbnail.SDGThumbnailShowClearIcon
import com.shopl.sdg.component.thumbnail.thumbnail.SDGThumbnailShowLeftIcon
import com.shopl.sdg_common.foundation.SDGColor
import com.shopl.sdg_resource.R

internal class SDGThumbnailPreviewParameterProvider : PreviewParameterProvider<SDGThumbnailPreviewParameter> {
    override val values = sequenceOf(
        동영상_기본(),
        동영상_재생_아이콘_색상_변경(),
        사진_더보기(),
        사진_삭제만_표시(),
        사진_좌측만_표시(),
        사진_아이콘_미표시(),
        재시도(),
        비어_있음(),
    )

    private fun 동영상_기본() = SDGThumbnailPreviewParameter()

    private fun 동영상_재생_아이콘_색상_변경() = SDGThumbnailPreviewParameter(
        showClearIcon = SDGThumbnailShowClearIcon.False,
        showLeftIcon = SDGThumbnailShowLeftIcon.False,
        playIconColor = SDGColor.YellowY,
    )

    private fun 사진_더보기() = SDGThumbnailPreviewParameter(
        showLeftIcon = SDGThumbnailShowLeftIcon.True(
            iconResId = R.drawable.ic_common_more,
            iconColor = SDGColor.Primary400,
            backgroundColor = SDGColor.Neutral0,
            onClick = {},
        ),
        showPlayIcon = false,
    )

    private fun 사진_삭제만_표시() = SDGThumbnailPreviewParameter(
        showLeftIcon = SDGThumbnailShowLeftIcon.False,
        showPlayIcon = false,
    )

    private fun 사진_좌측만_표시() = SDGThumbnailPreviewParameter(
        showClearIcon = SDGThumbnailShowClearIcon.False,
        showPlayIcon = false,
    )

    private fun 사진_아이콘_미표시() = SDGThumbnailPreviewParameter(
        showClearIcon = SDGThumbnailShowClearIcon.False,
        showLeftIcon = SDGThumbnailShowLeftIcon.False,
        showPlayIcon = false,
    )

    private fun 재시도() = SDGThumbnailPreviewParameter(state = SDGThumbnailState.Retry(onClick = {}))

    private fun 비어_있음() = SDGThumbnailPreviewParameter(state = SDGThumbnailState.Empty)
}
