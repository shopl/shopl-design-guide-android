package com.shopl.sdg.component.thumbnail.thumbnail.preview

import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import com.shopl.sdg.component.thumbnail.SDGThumbnailState
import com.shopl.sdg.component.thumbnail.thumbnail.SDGThumbnailItem
import com.shopl.sdg.component.thumbnail.thumbnail.SDGThumbnailShowClearIcon
import com.shopl.sdg.component.thumbnail.thumbnail.SDGThumbnailShowLeftIcon
import com.shopl.sdg_common.foundation.SDGColor
import com.shopl.sdg_resource.R

internal class SDGThumbnailPreviewParameterProvider : PreviewParameterProvider<SDGThumbnailPreviewParameter> {
    private val photo = SDGThumbnailItem(
        state = SDGThumbnailState.Default(imageModel = R.drawable.empty_detail_payment, onClick = {}),
        showClearIcon = SDGThumbnailShowClearIcon.False,
        showLeftIcon = SDGThumbnailShowLeftIcon.False,
    )
    private val videoState = SDGThumbnailState.Default(
        imageModel = R.drawable.empty_detail_payment,
        showPlayIcon = true,
        onClick = {},
    )
    private val clear = SDGThumbnailShowClearIcon.True(onClick = {})
    private val check = SDGThumbnailShowLeftIcon.True(
        iconResId = R.drawable.ic_common_check_s,
        iconColor = SDGColor.Neutral0,
        backgroundColor = SDGColor.Neutral900,
        onClick = {},
    )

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

    private fun 동영상_기본() = SDGThumbnailPreviewParameter(
        item = SDGThumbnailItem(state = videoState, showClearIcon = clear, showLeftIcon = check),
    )

    private fun 동영상_재생_아이콘_색상_변경() = SDGThumbnailPreviewParameter(
        item = SDGThumbnailItem(
            state = videoState.copy(playIconColor = SDGColor.YellowY),
            showClearIcon = SDGThumbnailShowClearIcon.False,
            showLeftIcon = SDGThumbnailShowLeftIcon.False,
        ),
    )

    private fun 사진_더보기() = SDGThumbnailPreviewParameter(
        item = photo.copy(
            showClearIcon = clear,
            showLeftIcon = SDGThumbnailShowLeftIcon.True(
                iconResId = R.drawable.ic_common_more,
                iconColor = SDGColor.Primary400,
                backgroundColor = SDGColor.Neutral0,
                onClick = {},
            ),
        ),
    )

    private fun 사진_삭제만_표시() = SDGThumbnailPreviewParameter(
        item = photo.copy(showClearIcon = clear),
    )

    private fun 사진_좌측만_표시() = SDGThumbnailPreviewParameter(
        item = photo.copy(showLeftIcon = check),
    )

    private fun 사진_아이콘_미표시() = SDGThumbnailPreviewParameter(item = photo)

    private fun 재시도() = SDGThumbnailPreviewParameter(
        item = photo.copy(state = SDGThumbnailState.Retry(onClick = {})),
    )

    private fun 비어_있음() = SDGThumbnailPreviewParameter(
        item = photo.copy(state = SDGThumbnailState.Empty),
    )
}
