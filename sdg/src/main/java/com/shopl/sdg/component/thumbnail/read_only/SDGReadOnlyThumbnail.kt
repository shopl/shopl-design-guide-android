package com.shopl.sdg.component.thumbnail.read_only

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import com.shopl.sdg.component.thumbnail.SDGThumbnailState
import com.shopl.sdg.component.thumbnail.ThumbnailContent
import com.shopl.sdg.component.thumbnail.read_only.preview.SDGReadOnlyThumbnailPreviewParameter
import com.shopl.sdg.component.thumbnail.read_only.preview.SDGReadOnlyThumbnailPreviewParameterProvider

/**
 * SDG - Component - Read Only Thumbnail
 *
 * 사진·동영상을 보여주는 화면에 배치하여 사용하는, 이미지만 표시하는 정사각형 형태의 썸네일 컴포넌트
 *
 * @version 2.5.67
 * @param state 이미지 표시 상태와 선택 또는 재시도 동작
 * @param showPlayIcon 기본 상태에서 동영상 재생 아이콘을 표시할지 여부
 * @param marginValues 컴포넌트 외부 여백
 * @see <a href="https://www.figma.com/design/qWVshatQ9eqoIn4fdEZqWy/SDG?node-id=31388-1238&m=dev">Figma</a>
 */
@Composable
fun SDGReadOnlyThumbnail(
    state: SDGThumbnailState,
    showPlayIcon: Boolean = true,
    marginValues: PaddingValues = PaddingValues(),
) {
    ThumbnailContent(
        state = state,
        showPlayIcon = showPlayIcon,
        marginValues = marginValues,
    )
}

@Preview(showBackground = true)
@Composable
private fun PreviewSDGReadOnlyThumbnail(
    @PreviewParameter(SDGReadOnlyThumbnailPreviewParameterProvider::class)
    parameter: SDGReadOnlyThumbnailPreviewParameter,
) {
    Box(modifier = Modifier.size(70.dp)) {
        SDGReadOnlyThumbnail(
            state = parameter.state,
            showPlayIcon = parameter.showPlayIcon,
        )
    }
}
