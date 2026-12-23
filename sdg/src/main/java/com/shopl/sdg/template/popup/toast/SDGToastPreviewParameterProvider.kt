package com.shopl.sdg.template.popup.toast

import androidx.compose.ui.tooling.preview.PreviewParameterProvider

internal class SDGToastPreviewParameterProvider : PreviewParameterProvider<SDGToastPreviewParameter> {
    override val values: Sequence<SDGToastPreviewParameter> = sequenceOf(
        아이콘_짧은_문구(),
        아이콘_긴_문구(),
        아이콘_없음_짧은_문구(),
    )

    private fun 아이콘_짧은_문구() = SDGToastPreviewParameter(
        label = "저장되었습니다.",
        showIcon = true,
    )

    private fun 아이콘_긴_문구() = SDGToastPreviewParameter(
        label = "문구가 길어지는 경우 줄바꿈하여 전체 내용을 보여주며, 토스트 팝업의 높이가 늘어납니다.",
        showIcon = true,
    )

    private fun 아이콘_없음_짧은_문구() = SDGToastPreviewParameter(
        label = "저장되었습니다.",
        showIcon = false,
    )
}
