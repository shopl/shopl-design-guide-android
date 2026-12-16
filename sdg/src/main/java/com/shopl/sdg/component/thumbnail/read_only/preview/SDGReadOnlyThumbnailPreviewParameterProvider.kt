package com.shopl.sdg.component.thumbnail.read_only.preview

import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import com.shopl.sdg.component.thumbnail.SDGThumbnailState
import com.shopl.sdg_resource.R

internal class SDGReadOnlyThumbnailPreviewParameterProvider :
    PreviewParameterProvider<SDGReadOnlyThumbnailPreviewParameter> {

    override val values = sequenceOf(
        기본_사진(),
        기본_동영상(),
        재시도(),
        비어_있음(),
    )

    private fun 기본_사진() = SDGReadOnlyThumbnailPreviewParameter(
        state = SDGThumbnailState.Default(
            imageModel = R.drawable.empty_detail_payment,
            showPlayIcon = false,
            onClick = {},
        ),
    )

    private fun 기본_동영상() = SDGReadOnlyThumbnailPreviewParameter(
        state = SDGThumbnailState.Default(imageModel = R.drawable.empty_detail_payment, onClick = {}),
    )

    private fun 재시도() = SDGReadOnlyThumbnailPreviewParameter(
        state = SDGThumbnailState.Retry(onClick = {}),
    )

    private fun 비어_있음() = SDGReadOnlyThumbnailPreviewParameter(state = SDGThumbnailState.Empty)
}
