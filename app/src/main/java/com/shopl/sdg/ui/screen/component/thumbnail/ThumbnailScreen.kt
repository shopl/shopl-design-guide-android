package com.shopl.sdg.ui.screen.component.thumbnail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.shopl.sdg.component.thumbnail.SDGThumbnailState
import com.shopl.sdg.component.thumbnail.thumbnail.SDGThumbnail
import com.shopl.sdg.component.thumbnail.thumbnail.SDGThumbnailShowClearIcon
import com.shopl.sdg.component.thumbnail.thumbnail.SDGThumbnailShowLeftIcon
import com.shopl.sdg.scene.ComponentScene
import com.shopl.sdg.ui.base.SDGSampleBaseScaffold
import com.shopl.sdg.ui.theme.ShoplDesignGuideTheme
import com.shopl.sdg_common.foundation.SDGColor
import com.shopl.sdg_common.foundation.spacing.SDGSpacing
import com.shopl.sdg_common.foundation.typography.SDGTypography
import com.shopl.sdg_common.ui.components.SDGText
import com.shopl.sdg_resource.R

/**
 * 첨부용 썸네일에서 이미지·좌측 아이콘·삭제 버튼의 독립적인 클릭과 재시도 동작을 확인합니다.
 *
 * @see <a href="https://www.figma.com/design/qWVshatQ9eqoIn4fdEZqWy/SDG?node-id=31388-1036&m=dev">Figma</a>
 */
@Composable
internal fun ThumbnailScreen(
    onClickBack: () -> Unit,
    onClickMenu: () -> Unit,
) {
    SDGSampleBaseScaffold(
        name = ComponentScene.Thumbnail.displayLabel,
        description = "사진·동영상 첨부 영역에 배치하여 사용하는, 삭제·좌측 아이콘을 포함한 정사각형 형태의 썸네일 컴포넌트",
        bodyContent = { ThumbnailSamples() },
        onClickBack = onClickBack,
        onClickMenu = onClickMenu,
    )
}

@Composable
private fun ThumbnailSamples() {
    var lastAction by rememberSaveable { mutableStateOf("사진이나 아이콘을 눌러 보세요.") }
    var retried by rememberSaveable { mutableStateOf(false) }
    val image = rememberThumbnailSampleImage()
    val photo = SDGThumbnailState.Default(imageModel = image) { lastAction = "사진 선택" }
    val video = SDGThumbnailState.Default(imageModel = image) { lastAction = "동영상 선택" }
    val clear = SDGThumbnailShowClearIcon.True { lastAction = "삭제" }
    val check = SDGThumbnailShowLeftIcon.True(
        iconResId = R.drawable.ic_common_check_s,
        iconColor = SDGColor.Neutral0,
        backgroundColor = SDGColor.Neutral900,
    ) { lastAction = "체크" }
    val more = SDGThumbnailShowLeftIcon.True(
        iconResId = R.drawable.ic_common_more,
        iconColor = SDGColor.Primary400,
        backgroundColor = SDGColor.Neutral0,
    ) { bounds ->
        lastAction = "더보기 · (${bounds.left}, ${bounds.top}) – (${bounds.right}, ${bounds.bottom}) px"
    }
    val retry = SDGThumbnailState.Retry {
        retried = true
        lastAction = "재시도"
    }

    Column(
        modifier = Modifier.padding(SDGSpacing.Spacing24),
        verticalArrangement = Arrangement.spacedBy(SDGSpacing.Spacing20),
    ) {
        SDGText(
            text = lastAction,
            textColor = SDGColor.Primary400,
            typography = SDGTypography.Body2R,
        )
        ThumbnailSampleRow("동영상 · 체크 · 삭제") {
            SDGThumbnail(state = video, showClearIcon = clear, showLeftIcon = check)
        }
        ThumbnailSampleRow("사진 · 더보기") {
            SDGThumbnail(
                state = photo,
                showClearIcon = SDGThumbnailShowClearIcon.False,
                showLeftIcon = more,
                showPlayIcon = false,
            )
        }
        ThumbnailSampleRow("사진 · 삭제") {
            SDGThumbnail(
                state = photo,
                showClearIcon = clear,
                showLeftIcon = SDGThumbnailShowLeftIcon.False,
                showPlayIcon = false,
            )
        }
        ThumbnailSampleRow("동영상 · 재생 색상 변경") {
            SDGThumbnail(
                state = video,
                showClearIcon = SDGThumbnailShowClearIcon.False,
                showLeftIcon = SDGThumbnailShowLeftIcon.False,
                playIconColor = SDGColor.YellowY,
            )
        }
        ThumbnailSampleRow(if (retried) "Retry · 다시 불러옴" else "Retry · 다시 시도") {
            SDGThumbnail(
                state = if (retried) video else retry,
                showClearIcon = clear,
                showLeftIcon = check,
            )
        }
        ThumbnailSampleRow("Empty") {
            SDGThumbnail(state = SDGThumbnailState.Empty, showClearIcon = clear, showLeftIcon = check)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewThumbnailScreen() {
    ShoplDesignGuideTheme {
        ThumbnailScreen(onClickBack = {}, onClickMenu = {})
    }
}
