package com.shopl.sdg.ui.screen.component.thumbnail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.shopl.sdg.component.thumbnail.SDGThumbnailState
import com.shopl.sdg.component.thumbnail.read_only.SDGReadOnlyThumbnail
import com.shopl.sdg.scene.ComponentScene
import com.shopl.sdg.ui.base.SDGSampleBaseScaffold
import com.shopl.sdg.ui.theme.ShoplDesignGuideTheme
import com.shopl.sdg_common.foundation.spacing.SDGSpacing

/**
 * 읽기 전용 썸네일의 사진·동영상 선택과 재시도 후 이미지 표시를 확인합니다.
 *
 * @see <a href="https://www.figma.com/design/qWVshatQ9eqoIn4fdEZqWy/SDG?node-id=31388-1238&m=dev">Figma</a>
 */
@Composable
internal fun ReadOnlyThumbnailScreen(
    onClickBack: () -> Unit,
    onClickMenu: () -> Unit,
) {
    SDGSampleBaseScaffold(
        name = ComponentScene.ReadOnlyThumbnail.displayLabel,
        description = "사진·동영상을 보여주는 화면에 배치하여 사용하는, 이미지만 표시하는 정사각형 형태의 썸네일 컴포넌트",
        bodyContent = { ReadOnlyThumbnailSamples() },
        onClickBack = onClickBack,
        onClickMenu = onClickMenu,
    )
}

@Composable
private fun ReadOnlyThumbnailSamples() {
    var photoClicks by rememberSaveable { mutableIntStateOf(0) }
    var videoClicks by rememberSaveable { mutableIntStateOf(0) }
    var retried by rememberSaveable { mutableStateOf(false) }
    val image = rememberThumbnailSampleImage()
    val photo = SDGThumbnailState.Default(imageModel = image) { photoClicks++ }

    Column(
        modifier = Modifier.padding(SDGSpacing.Spacing24),
        verticalArrangement = Arrangement.spacedBy(SDGSpacing.Spacing20),
    ) {
        ThumbnailSampleRow("Default · 사진 선택 ${photoClicks}회") {
            SDGReadOnlyThumbnail(state = photo, showPlayIcon = false)
        }
        ThumbnailSampleRow("Default · 동영상 선택 ${videoClicks}회") {
            SDGReadOnlyThumbnail(
                state = SDGThumbnailState.Default(imageModel = image) { videoClicks++ },
            )
        }
        ThumbnailSampleRow(if (retried) "Retry · 다시 불러옴" else "Retry · 다시 시도") {
            SDGReadOnlyThumbnail(
                state = if (retried) photo else SDGThumbnailState.Retry { retried = true },
                showPlayIcon = false,
            )
        }
        ThumbnailSampleRow("Empty") {
            SDGReadOnlyThumbnail(state = SDGThumbnailState.Empty)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewReadOnlyThumbnailScreen() {
    ShoplDesignGuideTheme {
        ReadOnlyThumbnailScreen(onClickBack = {}, onClickMenu = {})
    }
}
