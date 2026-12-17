package com.shopl.sdg.template.thumbnails.multi

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import com.shopl.sdg.component.thumbnail.thumbnail.SDGThumbnail
import com.shopl.sdg.template.thumbnails.multi.preview.SDGMultiThumbnailsPreviewParameter
import com.shopl.sdg.template.thumbnails.multi.preview.SDGMultiThumbnailsPreviewParameterProvider
import com.shopl.sdg_common.foundation.spacing.SDGSpacing
import kotlinx.collections.immutable.PersistentList

private const val THUMBNAILS_PER_ROW = 4

/**
 * SDG - Template - Multi Thumbnails
 *
 * 사진·동영상 첨부 영역에 배치하여 사용하는, 첨부된 썸네일을 4열 격자 형태로 모두 나열하는 템플릿
 *
 * @version 2.5.67
 * @param thumbnails 첨부 순서대로 표시할 썸네일과 각 항목의 선택·재시도·삭제·좌측 버튼 동작
 * @param marginValues 템플릿 외부 여백
 * @see <a href="https://www.figma.com/design/qWVshatQ9eqoIn4fdEZqWy/SDG?node-id=31519-421&m=dev">Figma</a>
 */
@Composable
fun SDGMultiThumbnails(
    thumbnails: PersistentList<SDGMultiThumbnailItem>,
    marginValues: PaddingValues = PaddingValues(),
) {
    Column(
        modifier = Modifier
            .padding(marginValues)
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(SDGSpacing.Spacing8),
    ) {
        for (rowStart in thumbnails.indices step THUMBNAILS_PER_ROW) {
            MultiThumbnailRow(thumbnails = thumbnails, rowStart = rowStart)
        }
    }
}

@Composable
private fun MultiThumbnailRow(
    thumbnails: PersistentList<SDGMultiThumbnailItem>,
    rowStart: Int,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(SDGSpacing.Spacing8),
    ) {
        repeat(THUMBNAILS_PER_ROW) { column ->
            Box(modifier = Modifier.weight(1f)) {
                thumbnails.getOrNull(rowStart + column)?.let { thumbnail ->
                    SDGThumbnail(
                        state = thumbnail.state,
                        showClearIcon = thumbnail.showClearIcon,
                        showLeftIcon = thumbnail.showLeftIcon,
                        playIconColor = thumbnail.playIconColor,
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 304)
@Composable
private fun PreviewSDGMultiThumbnails(
    @PreviewParameter(SDGMultiThumbnailsPreviewParameterProvider::class)
    parameter: SDGMultiThumbnailsPreviewParameter,
) {
    SDGMultiThumbnails(thumbnails = parameter.thumbnails)
}
