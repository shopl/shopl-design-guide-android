package com.shopl.sdg.component.thumbnail

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import com.shopl.sdg_common.ext.clickable
import com.shopl.sdg_common.foundation.SDGColor
import com.shopl.sdg_common.foundation.SDGCornerRadius
import com.shopl.sdg_common.foundation.spacing.SDGSpacing
import com.shopl.sdg_common.ui.components.SDGAsyncImage
import com.shopl.sdg_common.ui.components.SDGImage
import com.shopl.sdg_resource.R

private typealias ResId = Int

private const val PLAY_ROTATION_DEGREES = 90f

/**
 * 읽기 전용과 첨부용 썸네일의 이미지·재시도·빈 상태를 표시합니다.
 * 기존 이미지 조회에 실패해도 삭제 버튼은 유지하며, 명시적인 Retry 상태에는 재시도만 표시합니다.
 */
@Composable
internal fun ThumbnailContent(
    state: SDGThumbnailState,
    marginValues: PaddingValues,
    leftIcon: @Composable BoxScope.() -> Unit = {},
    clearIcon: @Composable BoxScope.() -> Unit = {},
) {
    Box(
        modifier = Modifier
            .padding(marginValues)
            .aspectRatio(1f)
            .clip(SDGCornerRadius.BoxRadius.Radius12)
            .background(SDGColor.Neutral0)
            .border(
                width = 1.dp,
                color = SDGColor.Neutral150,
                shape = SDGCornerRadius.BoxRadius.Radius12,
            ),
        contentAlignment = Alignment.Center,
    ) {
        when (state) {
            is SDGThumbnailState.Default -> {
                ThumbnailImage(state = state) {
                    if (state.showPlayIcon) {
                        ThumbnailPlayIcon(iconColor = state.playIconColor)
                    }
                    leftIcon()
                }
                clearIcon()
            }
            is SDGThumbnailState.Retry -> ThumbnailRetry(onClick = state.onClick)
            SDGThumbnailState.Empty -> SDGImage(
                modifier = Modifier.size(20.dp),
                resId = R.drawable.ic_common_photo,
                color = SDGColor.Neutral250,
            )
        }
    }
}

@Composable
private fun ThumbnailImage(
    state: SDGThumbnailState.Default,
    overlay: @Composable () -> Unit,
) {
    var failed by remember(state.imageModel) { mutableStateOf(false) }

    if (failed) {
        ThumbnailRetry(onClick = { failed = false })
    } else {
        SDGAsyncImage(
            modifier = Modifier
                .fillMaxSize()
                .clickable(onClick = state.onClick),
            imageModel = state.imageModel,
            onError = { failed = true },
            isUseShimmer = true,
            contentScale = ContentScale.Crop,
            previewContent = {
                SDGImage(
                    modifier = Modifier.fillMaxSize(),
                    resId = state.imageModel as? ResId ?: R.drawable.empty_detail_payment,
                    color = null,
                    contentScale = ContentScale.Crop,
                )
            },
        )
        overlay()
    }
}

@Composable
private fun ThumbnailRetry(onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        SDGImage(
            modifier = Modifier.size(20.dp),
            resId = R.drawable.ic_common_refresh_s,
            color = SDGColor.Neutral500,
        )
    }
}

@Composable
private fun ThumbnailPlayIcon(iconColor: Color) {
    Box(
        modifier = Modifier
            .size(20.dp)
            .background(color = SDGColor.SpecialBK_a40, shape = CircleShape),
        contentAlignment = Alignment.Center,
    ) {
        SDGImage(
            modifier = Modifier
                .size(14.dp)
                .offset(x = SDGSpacing.Spacing1)
                .rotate(PLAY_ROTATION_DEGREES),
            resId = R.drawable.ic_common_triangleup,
            color = iconColor,
        )
    }
}
