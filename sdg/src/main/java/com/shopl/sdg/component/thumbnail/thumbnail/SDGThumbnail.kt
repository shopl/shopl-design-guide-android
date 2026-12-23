package com.shopl.sdg.component.thumbnail.thumbnail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.boundsInWindow
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.IntRect
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.roundToIntRect
import com.shopl.sdg.component.thumbnail.ThumbnailContent
import com.shopl.sdg.component.thumbnail.thumbnail.preview.SDGThumbnailPreviewParameter
import com.shopl.sdg.component.thumbnail.thumbnail.preview.SDGThumbnailPreviewParameterProvider
import com.shopl.sdg_common.ext.clickable
import com.shopl.sdg_common.foundation.SDGCornerRadius
import com.shopl.sdg_common.foundation.spacing.SDGSpacing
import com.shopl.sdg_common.ui.components.SDGImage
import com.shopl.sdg_resource.R

/**
 * SDG - Component - Thumbnail
 *
 * 사진·동영상 첨부 영역에 배치하여 사용하는, 삭제·좌측 아이콘을 포함한 정사각형 형태의 썸네일 컴포넌트
 *
 * @version 2.5.67
 * @param item 첨부할 사진·동영상의 표시 상태와 삭제·좌측 버튼 설정
 * @param marginValues 컴포넌트 외부 여백
 * @see <a href="https://www.figma.com/design/qWVshatQ9eqoIn4fdEZqWy/SDG?node-id=31388-1036&m=dev">Figma</a>
 */
@Composable
fun SDGThumbnail(
    item: SDGThumbnailItem,
    marginValues: PaddingValues = PaddingValues(),
) {
    ThumbnailContent(
        state = item.state,
        marginValues = marginValues,
        leftIcon = {
            if (item.showLeftIcon is SDGThumbnailShowLeftIcon.True) {
                ThumbnailLeftIcon(icon = item.showLeftIcon)
            }
        },
        clearIcon = {
            if (item.showClearIcon is SDGThumbnailShowClearIcon.True) {
                ThumbnailClearIcon(onClick = item.showClearIcon.onClick)
            }
        },
    )
}

@Composable
private fun BoxScope.ThumbnailLeftIcon(icon: SDGThumbnailShowLeftIcon.True) {
    var bounds by remember { mutableStateOf(IntRect.Zero) }

    Box(
        modifier = Modifier
            .align(Alignment.TopStart)
            .size(24.dp)
            .onGloballyPositioned { bounds = it.boundsInWindow().roundToIntRect() }
            .clickable { icon.onClick(bounds) },
        contentAlignment = Alignment.Center,
    ) {
        SDGImage(
            modifier = Modifier
                .size(16.dp)
                .background(color = icon.backgroundColor, shape = SDGCornerRadius.BoxRadius.Radius8)
                .padding(SDGSpacing.Spacing1),
            resId = icon.iconResId,
            color = icon.iconColor,
        )
    }
}

@Composable
private fun BoxScope.ThumbnailClearIcon(onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .align(Alignment.TopEnd)
            .size(24.dp)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        SDGImage(
            modifier = Modifier.size(20.dp),
            resId = R.drawable.ic_remove_m,
            color = null,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewSDGThumbnail(
    @PreviewParameter(SDGThumbnailPreviewParameterProvider::class)
    parameter: SDGThumbnailPreviewParameter,
) {
    Box(modifier = Modifier.size(70.dp)) {
        SDGThumbnail(item = parameter.item)
    }
}
