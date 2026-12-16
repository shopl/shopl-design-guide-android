package com.shopl.sdg.ui.screen.template

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.shopl.sdg.component.thumbnail.SDGThumbnailState
import com.shopl.sdg.scene.TemplateScene
import com.shopl.sdg.template.thumbnails.single.SDGSingleThumbnails
import com.shopl.sdg.ui.base.SDGSampleBaseScaffold
import com.shopl.sdg.ui.screen.component.thumbnail.rememberThumbnailSampleImage
import com.shopl.sdg.ui.theme.ShoplDesignGuideTheme
import com.shopl.sdg_common.foundation.SDGColor
import com.shopl.sdg_common.foundation.spacing.SDGSpacing
import com.shopl.sdg_common.foundation.typography.SDGTypography
import com.shopl.sdg_common.ui.components.SDGText
import kotlinx.collections.immutable.toPersistentList

/**
 * 썸네일 개수에 따른 네 칸 배치와 개별 썸네일·+N 선택 동작을 확인합니다.
 *
 * @see <a href="https://www.figma.com/design/qWVshatQ9eqoIn4fdEZqWy/SDG?node-id=31518-1809&m=dev">Figma</a>
 */
@Composable
internal fun SingleThumbnailsScreen(
    onClickBack: () -> Unit,
    onClickMenu: () -> Unit,
) {
    SDGSampleBaseScaffold(
        name = TemplateScene.SingleThumbnails.displayLabel,
        description = "사진·동영상을 보여주는 화면에 배치하여 사용하는, 썸네일을 한 줄로 나열하는 템플릿",
        bodyContent = { SingleThumbnailsSamples() },
        onClickBack = onClickBack,
        onClickMenu = onClickMenu,
    )
}

@Composable
private fun SingleThumbnailsSamples() {
    var lastAction by rememberSaveable { mutableStateOf("썸네일이나 +N을 눌러 보세요.") }
    val image = rememberThumbnailSampleImage()
    val onAction: (String) -> Unit = { lastAction = it }
    val photo: (Int) -> SDGThumbnailState = { index ->
        SDGThumbnailState.Default(imageModel = image, showPlayIcon = false) {
            lastAction = "${index + 1}번째 사진 선택"
        }
    }
    val video: (Int) -> SDGThumbnailState = { index ->
        SDGThumbnailState.Default(imageModel = image) {
            lastAction = "${index + 1}번째 동영상 선택"
        }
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
        SingleThumbnailsRow(label = "동영상 2개", count = 2, onAction = onAction, thumbnail = video)
        SingleThumbnailsRow(label = "사진·동영상 4개", count = 4, onAction = onAction) { index ->
            if (index % 2 == 0) photo(index) else video(index)
        }
        SingleThumbnailsRow(label = "사진 5개", count = 5, onAction = onAction, thumbnail = photo)
        SingleThumbnailsRow(label = "동영상 6개", count = 6, onAction = onAction, thumbnail = video)
        SingleThumbnailsRow(label = "사진 1,003개", count = 1_003, onAction = onAction, thumbnail = photo)
    }
}

@Composable
private fun SingleThumbnailsRow(
    label: String,
    count: Int,
    onAction: (String) -> Unit,
    thumbnail: (index: Int) -> SDGThumbnailState,
) {
    val thumbnails = remember(count, thumbnail) {
        List(size = count, init = thumbnail).toPersistentList()
    }

    Column(verticalArrangement = Arrangement.spacedBy(SDGSpacing.Spacing8)) {
        SDGText(
            text = label,
            textColor = SDGColor.Neutral700,
            typography = SDGTypography.Body2SB,
        )
        SDGSingleThumbnails(
            thumbnails = thumbnails,
            onClickCount = { onAction("전체 ${count}개 보기 선택") },
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewSingleThumbnailsScreen() {
    ShoplDesignGuideTheme {
        SingleThumbnailsScreen(onClickBack = {}, onClickMenu = {})
    }
}
