package com.shopl.sdg.ui.screen.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupProperties
import com.shopl.sdg.component.button.ghost.SDGGhostButton
import com.shopl.sdg.component.button.ghost.SDGGhostButtonSize
import com.shopl.sdg.component.thumbnail.SDGThumbnails
import com.shopl.sdg.component.thumbnail.model.SDGThumbnailOption
import com.shopl.sdg.component.thumbnail.model.SDGThumbnailUiModel
import com.shopl.sdg.component.thumbnail.model.SDGThumbnailsLine
import com.shopl.sdg.component.thumbnail.model.SDGThumbnailsOptions
import com.shopl.sdg.component.thumbnail.model.SDGThumbnailsShowClearIcon
import com.shopl.sdg.component.thumbnail.model.SDGThumbnailsType
import com.shopl.sdg.scene.ComponentScene
import com.shopl.sdg.template.popup.mini_list.SDGMiniListPopup
import com.shopl.sdg.template.popup.mini_list.SDGMiniListPopupBodyItemText
import com.shopl.sdg.ui.base.SDGSampleBaseScaffold
import com.shopl.sdg.ui.theme.ShoplDesignGuideTheme
import com.shopl.sdg_common.ext.shadow
import com.shopl.sdg_common.foundation.SDGColor
import com.shopl.sdg_common.foundation.SDGCornerRadius
import com.shopl.sdg_common.foundation.spacing.SDGSpacing
import com.shopl.sdg_common.foundation.typography.SDGTypography
import com.shopl.sdg_common.ui.components.SDGText
import kotlinx.collections.immutable.PersistentList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toPersistentList
import com.shopl.sdg_resource.R as SDGResource

private const val THUMBNAILS_PER_ROW = 4

private val samplePhotos = listOf(
    SDGResource.drawable.empty_member,
    SDGResource.drawable.empty_detail_payment,
    SDGResource.drawable.empty_account,
    SDGResource.drawable.empty_member,
    SDGResource.drawable.empty_detail_payment,
    SDGResource.drawable.empty_account,
).mapIndexed { index, image ->
    SDGThumbnailUiModel(id = index.toString(), thumbnail = image)
}.toPersistentList()

/** 사진의 대표 지정·삭제와 사진 및 동영상의 한 줄 개수 표시를 확인하는 샘플. */
@Composable
internal fun ThumbnailsScreen(
    onClickBack: () -> Unit,
    onClickMenu: () -> Unit,
) {
    var photos by remember { mutableStateOf(samplePhotos) }
    var representativeId by remember { mutableStateOf(samplePhotos.first().id) }

    SDGSampleBaseScaffold(
        name = ComponentScene.Thumbnails.displayLabel,
        description = "첨부된 사진·동영상을 4분할 격자 형태로 나열하는 썸네일 컴포넌트",
        bodyContent = {
            Column(
                modifier = Modifier.padding(SDGSpacing.Spacing16),
                verticalArrangement = Arrangement.spacedBy(SDGSpacing.Spacing12),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    ThumbnailsLabel("사진 · 대표 지정과 삭제")
                    SDGGhostButton(
                        size = SDGGhostButtonSize.Small,
                        label = "초기화",
                        labelColor = SDGColor.Primary300,
                        onClick = {
                            photos = samplePhotos
                            representativeId = samplePhotos.first().id
                        },
                    )
                }
                EditableThumbnails(
                    photos = photos,
                    representativeId = representativeId,
                    onSelect = { representativeId = it },
                    onDelete = { index -> photos = photos.removeAt(index) },
                )

                ThumbnailsLabel("사진 · 한 줄")
                SDGThumbnails(
                    type = SDGThumbnailsType.Photo(onClick = {}, thumbnails = photos),
                    line = SDGThumbnailsLine.SingleLine,
                )

                ThumbnailsLabel("동영상 · 한 줄")
                SDGThumbnails(
                    type = SDGThumbnailsType.Video(onClick = {}, thumbnails = photos),
                    line = SDGThumbnailsLine.SingleLine,
                    options = SDGThumbnailsOptions(showCount = true),
                )
            }
        },
        onClickBack = onClickBack,
        onClickMenu = onClickMenu,
    )
}

/** 샘플 사진의 더보기 버튼 아래에 대표 지정·삭제 메뉴를 표시한다. */
@Composable
private fun EditableThumbnails(
    photos: PersistentList<SDGThumbnailUiModel>,
    representativeId: String,
    onSelect: (String) -> Unit,
    onDelete: (Int) -> Unit,
) {
    var menuIndex by remember(photos) { mutableStateOf<Int?>(null) }

    BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
        SDGThumbnails(
            type = SDGThumbnailsType.Photo(onClick = {}, thumbnails = photos),
            line = SDGThumbnailsLine.MultiLine(
                showClearIcon = SDGThumbnailsShowClearIcon.True(onClick = onDelete),
            ),
            options = SDGThumbnailsOptions { index ->
                if (photos[index].id == representativeId) {
                    SDGThumbnailOption.Check
                } else {
                    SDGThumbnailOption.More(onClick = { menuIndex = index })
                }
            },
        )

        menuIndex?.let { index ->
            val step = (maxWidth + SDGSpacing.Spacing8) / THUMBNAILS_PER_ROW
            val offset = with(LocalDensity.current) {
                IntOffset(
                    x = (step * (index % THUMBNAILS_PER_ROW)).roundToPx(),
                    y = (step * (index / THUMBNAILS_PER_ROW) + SDGSpacing.Spacing24).roundToPx(),
                )
            }
            Popup(
                alignment = Alignment.TopStart,
                offset = offset,
                onDismissRequest = { menuIndex = null },
                properties = PopupProperties(focusable = true),
            ) {
                Box(modifier = Modifier.shadow(shape = SDGCornerRadius.BoxRadius.Radius12)) {
                    SDGMiniListPopup(
                        items = persistentListOf(
                            SDGMiniListPopupBodyItemText.Default("대표 사진으로 지정"),
                            SDGMiniListPopupBodyItemText.Delete("삭제"),
                        ),
                        onClick = { item ->
                            menuIndex = null
                            when (item) {
                                is SDGMiniListPopupBodyItemText.Default -> onSelect(photos[index].id)
                                is SDGMiniListPopupBodyItemText.Delete -> onDelete(index)
                            }
                        },
                    )
                }
            }
        }
    }
}

@Composable
private fun ThumbnailsLabel(text: String) {
    SDGText(
        text = text,
        textColor = SDGColor.Neutral700,
        typography = SDGTypography.Body2SB,
    )
}

@Preview
@Composable
private fun PreviewThumbnailsScreen() {
    ShoplDesignGuideTheme {
        ThumbnailsScreen(onClickBack = {}, onClickMenu = {})
    }
}
