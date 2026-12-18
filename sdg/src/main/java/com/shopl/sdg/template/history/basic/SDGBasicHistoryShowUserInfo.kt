package com.shopl.sdg.template.history.basic

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color
import com.shopl.sdg.component.avatar.SDGAvatarSize

/** 이력에 표시할 사용자 정보와 아바타 */
sealed interface SDGBasicHistoryShowUserInfo {
    /**
     * @param type Basic은 이름과 보조 정보를, Simple은 이름만 표시합니다.
     * @param userName 사용자 이름
     * @param userRegImg 프로필 이미지 주소. 비어 있으면 Avatar의 기본 이미지를 표시합니다.
     * @param background 사용자 정보 배경과 안쪽 여백 적용 여부
     * @param iconResId Avatar 우측 하단 아이콘
     * @param iconColor 아이콘 색상. null이면 리소스의 원래 색상을 사용합니다.
     */
    data class True(
        val type: Type,
        val userName: String,
        val userRegImg: String? = null,
        val background: Boolean = true,
        @param:DrawableRes val iconResId: Int? = null,
        val iconColor: Color? = null,
    ) : SDGBasicHistoryShowUserInfo {
        sealed class Type(internal val avatarSize: SDGAvatarSize) {
            data class Basic(val subData: String) : Type(SDGAvatarSize.S)
            data object Simple : Type(SDGAvatarSize.XS)
        }
    }

    data object False : SDGBasicHistoryShowUserInfo
}
