package com.shopl.sdg.template.popup.center

import androidx.compose.ui.graphics.Color

sealed interface SDGCenterPopupButtonOption {
    /**
     * @param onDismiss 바깥 터치나 뒤로가기로 닫기를 요청할 때 호출합니다.
     * 생략하거나 null이면 [onClick]을 호출하고, 빈 콜백을 전달하면 팝업을 유지합니다.
     */
    data class OneOption(
        val label: String,
        val onClick: () -> Unit,
        val labelColor: Color,
        val enabled: Boolean = true,
        val onDismiss: (() -> Unit)? = null,
    ) : SDGCenterPopupButtonOption

    data class TwoOption(
        val cancelLabel: String,
        val confirmLabel: String,
        val onClickCancel: () -> Unit,
        val onClickConfirm: () -> Unit,
        val cancelLabelColor: Color,
        val confirmLabelColor: Color,
        val confirmEnabled: Boolean = true,
        val onDismiss: (() -> Unit)? = null
    ) : SDGCenterPopupButtonOption

    data class DeleteOption(
        val deleteLabel: String,
        val cancelLabel: String,
        val onClickCancel: () -> Unit,
        val onClickDelete: () -> Unit,
        val cancelLabelColor: Color,
        val deleteLabelColor: Color,
        val deleteEnabled: Boolean = true,
        val onDismiss: (() -> Unit)? = null
    ) : SDGCenterPopupButtonOption
}

/** 닫기 콜백이 없으면 단일 버튼은 확인, 두 버튼은 취소 동작을 사용합니다. */
internal val SDGCenterPopupButtonOption.dismissAction: () -> Unit
    get() = when (this) {
        is SDGCenterPopupButtonOption.OneOption -> onDismiss ?: onClick
        is SDGCenterPopupButtonOption.TwoOption -> onDismiss ?: onClickCancel
        is SDGCenterPopupButtonOption.DeleteOption -> onDismiss ?: onClickCancel
    }
