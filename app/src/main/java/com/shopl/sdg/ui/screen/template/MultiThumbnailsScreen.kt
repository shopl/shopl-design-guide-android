package com.shopl.sdg.ui.screen.template

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.shopl.sdg.component.thumbnail.SDGThumbnailState
import com.shopl.sdg.component.thumbnail.thumbnail.SDGThumbnailShowClearIcon
import com.shopl.sdg.component.thumbnail.thumbnail.SDGThumbnailShowLeftIcon
import com.shopl.sdg.scene.TemplateScene
import com.shopl.sdg.template.thumbnails.multi.SDGMultiThumbnailItem
import com.shopl.sdg.template.thumbnails.multi.SDGMultiThumbnails
import com.shopl.sdg.ui.base.SDGSampleBaseScaffold
import com.shopl.sdg.ui.screen.component.thumbnail.rememberThumbnailSampleImage
import com.shopl.sdg.ui.theme.ShoplDesignGuideTheme
import com.shopl.sdg_common.ext.clickable
import com.shopl.sdg_common.foundation.SDGColor
import com.shopl.sdg_common.foundation.spacing.SDGSpacing
import com.shopl.sdg_common.foundation.typography.SDGTypography
import com.shopl.sdg_common.ui.components.SDGText
import com.shopl.sdg_resource.R
import kotlinx.collections.immutable.PersistentList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toPersistentList

private val sampleIds = List(size = 6) { it + 1 }

/**
 * 첨부한 사진·동영상의 4열 배치와 개별 썸네일 삭제, 좌측 아이콘 선택, 재시도 동작을 확인합니다.
 *
 * @see <a href="https://www.figma.com/design/qWVshatQ9eqoIn4fdEZqWy/SDG?node-id=31519-421&m=dev">Figma</a>
 */
@Composable
internal fun MultiThumbnailsScreen(
    onClickBack: () -> Unit,
    onClickMenu: () -> Unit,
) {
    SDGSampleBaseScaffold(
        name = TemplateScene.MultiThumbnails.displayLabel,
        description = "사진·동영상 첨부 영역에 배치하여 사용하는, 첨부된 썸네일을 4열 격자 형태로 모두 나열하는 템플릿",
        bodyContent = { MultiThumbnailsSamples() },
        onClickBack = onClickBack,
        onClickMenu = onClickMenu,
    )
}

@Composable
private fun MultiThumbnailsSamples() {
    var ids by rememberSaveable { mutableStateOf(sampleIds) }
    var retried by rememberSaveable { mutableStateOf(false) }
    var lastAction by rememberSaveable { mutableStateOf("사진이나 아이콘을 눌러 보세요.") }
    val image = rememberThumbnailSampleImage()
    val photo = SDGMultiThumbnailItem(
        state = SDGThumbnailState.Default(imageModel = image, showPlayIcon = false) { lastAction = "사진 선택" },
        showClearIcon = SDGThumbnailShowClearIcon.False,
        showLeftIcon = SDGThumbnailShowLeftIcon.False,
    )
    val video = photo.copy(
        state = SDGThumbnailState.Default(imageModel = image) { lastAction = "동영상 선택" },
    )
    val check = SDGThumbnailShowLeftIcon.True(
        iconResId = R.drawable.ic_common_check_s,
        iconColor = SDGColor.Neutral0,
        backgroundColor = SDGColor.Neutral900,
    ) { lastAction = "체크 선택" }
    val more = SDGThumbnailShowLeftIcon.True(
        iconResId = R.drawable.ic_common_more,
        iconColor = SDGColor.Primary400,
        backgroundColor = SDGColor.Neutral0,
    ) { lastAction = "더보기 선택" }
    val retry = SDGThumbnailState.Retry {
        retried = true
        lastAction = "사진 다시 불러옴"
    }
    val attachments = ids.map { id ->
        val isVideo = id % 2 == 0
        SDGMultiThumbnailItem(
            state = SDGThumbnailState.Default(imageModel = image, showPlayIcon = isVideo) {
                lastAction = if (isVideo) "동영상 $id 선택" else "사진 $id 선택"
            },
            showClearIcon = SDGThumbnailShowClearIcon.True {
                ids = ids - id
                lastAction = "첨부 $id 삭제"
            },
            showLeftIcon = SDGThumbnailShowLeftIcon.False,
        )
    }.toPersistentList()

    Column(
        modifier = Modifier.padding(SDGSpacing.Spacing24),
        verticalArrangement = Arrangement.spacedBy(SDGSpacing.Spacing20),
    ) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            SDGText(
                text = lastAction,
                textColor = SDGColor.Primary400,
                typography = SDGTypography.Body2R,
            )
            SDGText(
                modifier = Modifier.clickable {
                    ids = sampleIds
                    retried = false
                    lastAction = "초기화 완료"
                },
                text = "초기화",
                textColor = SDGColor.Primary400,
                typography = SDGTypography.Body2SB,
            )
        }
        MultiThumbnailsSample(label = "사진·동영상 ${ids.size}개 · 삭제", thumbnails = attachments)
        MultiThumbnailsSample(
            label = "사진·동영상 2개 · 체크와 더보기",
            thumbnails = persistentListOf(photo.copy(showLeftIcon = check), video.copy(showLeftIcon = more)),
        )
        MultiThumbnailsSample(
            label = "사진·동영상 4개 · 재시도와 빈 상태",
            thumbnails = persistentListOf(
                photo,
                video,
                if (retried) photo else photo.copy(state = retry),
                photo.copy(state = SDGThumbnailState.Empty),
            ),
        )
    }
}

@Composable
private fun MultiThumbnailsSample(
    label: String,
    thumbnails: PersistentList<SDGMultiThumbnailItem>,
) {
    Column(verticalArrangement = Arrangement.spacedBy(SDGSpacing.Spacing8)) {
        SDGText(
            text = label,
            textColor = SDGColor.Neutral700,
            typography = SDGTypography.Body2SB,
        )
        SDGMultiThumbnails(thumbnails = thumbnails)
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewMultiThumbnailsScreen() {
    ShoplDesignGuideTheme {
        MultiThumbnailsScreen(onClickBack = {}, onClickMenu = {})
    }
}
