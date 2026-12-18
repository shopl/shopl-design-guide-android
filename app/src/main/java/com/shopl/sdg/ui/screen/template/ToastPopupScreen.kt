package com.shopl.sdg.ui.screen.template

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.shopl.sdg.component.button.ghost.SDGGhostButton
import com.shopl.sdg.component.button.ghost.SDGGhostButtonSize
import com.shopl.sdg.scene.TemplateScene
import com.shopl.sdg.template.popup.toast.SDGToast
import com.shopl.sdg.ui.base.SDGSampleBaseGuideLinesContent
import com.shopl.sdg.ui.base.SDGSampleBaseScaffold
import com.shopl.sdg.ui.theme.ShoplDesignGuideTheme
import com.shopl.sdg_common.foundation.SDGColor
import com.shopl.sdg_common.foundation.spacing.SDGSpacing
import com.shopl.sdg_common.foundation.typography.SDGTypography
import com.shopl.sdg_common.ui.components.SDGText
import kotlinx.collections.immutable.persistentListOf
import kotlinx.coroutines.delay

// 노출 시간은 디자인에 정의되지 않아 샘플 확인용으로만 지정한다.
private const val TOAST_DURATION_MILLIS = 2000L

private enum class ToastPopupSample(
    val title: String,
    val label: String,
    val showIcon: Boolean,
) {
    IconShort(
        title = "아이콘 · 짧은 문구",
        label = "저장되었습니다.",
        showIcon = true,
    ),
    IconLong(
        title = "아이콘 · 긴 문구",
        label = "문구가 길어지는 경우 줄바꿈하여 전체 내용을 보여주며, 토스트 팝업의 높이가 늘어납니다.",
        showIcon = true,
    ),
    TextOnly(
        title = "아이콘 없음 · 텍스트만",
        label = "저장되었습니다.",
        showIcon = false,
    ),
}

/** 아이콘 유무와 문구 길이에 따른 토스트 모양을 비교하고, 버튼으로 화면 하단 노출을 확인합니다. */
@Composable
internal fun ToastPopupScreen(
    onClickBack: () -> Unit,
    onClickMenu: () -> Unit,
) {
    var visibleSample by remember { mutableStateOf<ToastPopupSample?>(null) }
    var showRequestCount by remember { mutableIntStateOf(0) }

    Box(modifier = Modifier.fillMaxSize()) {
        SDGSampleBaseScaffold(
            name = TemplateScene.Popup.ToastPopup.displayLabel,
            description = "Show Icon · Label | 아이콘 노출 및 문구 줄바꿈",
            onClickBack = onClickBack,
            onClickMenu = onClickMenu,
            bodyContent = {
                ToastPopupSampleContent(
                    onClickShow = { sample ->
                        visibleSample = sample
                        showRequestCount++
                    },
                )
            },
            usageGuideLinesContent = {
                SDGSampleBaseGuideLinesContent(
                    guideLineDescriptions = persistentListOf(
                        "위치 가이드: 화면 하단에서 20px 위, 좌우 28px 여백을 두고 화면 너비에 맞춰 배치합니다.",
                        "문구 가이드: 줄임 없이 전체 문구를 보여주며, 길어지면 줄바꿈하고 Height가 늘어납니다.",
                        "아이콘 가이드: 결과를 강조할 때는 아이콘을 함께 보여주고, 단순 안내는 Show Icon을 끄고 텍스트만 사용합니다.",
                    ),
                )
            },
        )

        visibleSample?.let { sample ->
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .navigationBarsPadding(),
            ) {
                SDGToast(
                    label = sample.label,
                    showIcon = sample.showIcon,
                )
            }
        }
    }

    LaunchedEffect(showRequestCount) {
        if (visibleSample != null) {
            delay(TOAST_DURATION_MILLIS)
            visibleSample = null
        }
    }
}

@Composable
private fun ToastPopupSampleContent(
    onClickShow: (ToastPopupSample) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = SDGSpacing.Spacing24),
        verticalArrangement = Arrangement.spacedBy(SDGSpacing.Spacing12),
    ) {
        ToastPopupSample.entries.forEach { sample ->
            SDGText(
                modifier = Modifier.padding(horizontal = SDGSpacing.Spacing24),
                text = sample.title,
                textColor = SDGColor.Neutral600,
                typography = SDGTypography.Body2R,
            )
            SDGToast(
                label = sample.label,
                showIcon = sample.showIcon,
                marginValues = PaddingValues(horizontal = SDGSpacing.Spacing28),
            )
        }
        ToastPopupSample.entries.forEach { sample ->
            SDGGhostButton(
                size = SDGGhostButtonSize.Large,
                label = "하단 노출 · ${sample.title}",
                labelColor = SDGColor.Neutral700,
                isFillMaxWidth = true,
                onClick = { onClickShow(sample) },
                marginValues = PaddingValues(horizontal = SDGSpacing.Spacing24),
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewToastPopupScreen() {
    ShoplDesignGuideTheme {
        ToastPopupScreen(onClickBack = {}, onClickMenu = {})
    }
}
