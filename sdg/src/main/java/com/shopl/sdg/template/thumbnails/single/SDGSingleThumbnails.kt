package com.shopl.sdg.template.thumbnails.single

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import com.shopl.sdg.component.thumbnail.SDGThumbnailState
import com.shopl.sdg.component.thumbnail.read_only.SDGReadOnlyThumbnail
import com.shopl.sdg.template.thumbnails.single.preview.SDGSingleThumbnailsPreviewParameter
import com.shopl.sdg.template.thumbnails.single.preview.SDGSingleThumbnailsPreviewParameterProvider
import com.shopl.sdg_common.ext.clickable
import com.shopl.sdg_common.foundation.SDGColor
import com.shopl.sdg_common.foundation.SDGCornerRadius
import com.shopl.sdg_common.foundation.spacing.SDGSpacing
import com.shopl.sdg_common.foundation.typography.SDGTypography
import com.shopl.sdg_common.ui.components.SDGText
import kotlinx.collections.immutable.PersistentList

private const val THUMBNAILS_PER_ROW = 4
private const val MAX_OVERLAY_COUNT = 999

/**
 * SDG - Template - Single Thumbnails
 *
 * 사진·동영상을 보여주는 화면에 배치하여 사용하는, 썸네일을 한 줄로 나열하는 템플릿
 *
 * @version 2.5.67
 * @param thumbnails 전체 썸네일의 표시 상태와 개별 선택·재시도 동작
 * @param onClickCount 썸네일이 5개 이상일 때 네 번째 칸의 +N을 선택하는 동작
 * @param marginValues 템플릿 외부 여백
 * @see <a href="https://www.figma.com/design/qWVshatQ9eqoIn4fdEZqWy/SDG?node-id=31518-1809&m=dev">Figma</a>
 */
@Composable
fun SDGSingleThumbnails(
    thumbnails: PersistentList<SDGThumbnailState>,
    onClickCount: () -> Unit,
    marginValues: PaddingValues = PaddingValues(),
) {
    Row(
        modifier = Modifier
            .padding(marginValues)
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(SDGSpacing.Spacing8),
    ) {
        repeat(THUMBNAILS_PER_ROW) { index ->
            Box(modifier = Modifier.weight(1f)) {
                thumbnails.getOrNull(index)?.let { state ->
                    SDGReadOnlyThumbnail(state = state)
                    if (index == THUMBNAILS_PER_ROW - 1 && thumbnails.size > THUMBNAILS_PER_ROW) {
                        ThumbnailCountOverlay(count = thumbnails.size - index, onClick = onClickCount)
                    }
                }
            }
        }
    }
}

@Composable
private fun BoxScope.ThumbnailCountOverlay(count: Int, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .matchParentSize()
            .clip(SDGCornerRadius.BoxRadius.Radius12)
            .background(SDGColor.SpecialBK_a40)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        SDGText(
            text = "+${count.coerceAtMost(MAX_OVERLAY_COUNT)}",
            typography = SDGTypography.Body2SB,
            textColor = SDGColor.Neutral0,
            maxLines = 1,
        )
    }
}

@Preview(showBackground = true, widthDp = 304)
@Composable
private fun PreviewSDGSingleThumbnails(
    @PreviewParameter(SDGSingleThumbnailsPreviewParameterProvider::class)
    parameter: SDGSingleThumbnailsPreviewParameter,
) {
    SDGSingleThumbnails(
        thumbnails = parameter.thumbnails,
        onClickCount = {},
    )
}
