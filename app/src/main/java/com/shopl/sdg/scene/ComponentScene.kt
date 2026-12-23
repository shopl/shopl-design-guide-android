package com.shopl.sdg.scene

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import com.shopl.sdg.ui.screen.component.AttachmentElementScreen
import com.shopl.sdg.ui.screen.component.AvatarScreen
import com.shopl.sdg.ui.screen.component.BoxBadgeScreen
import com.shopl.sdg.ui.screen.component.BoxTabScreen
import com.shopl.sdg.ui.screen.component.DropdownScreen
import com.shopl.sdg.ui.screen.component.EmptyIconScreen
import com.shopl.sdg.ui.screen.component.FixedTabScreen
import com.shopl.sdg.ui.screen.component.IconLabelScreen
import com.shopl.sdg.ui.screen.component.IconTabScreen
import com.shopl.sdg.ui.screen.component.LinearProgressScreen
import com.shopl.sdg.ui.screen.component.ScrollTabScreen
import com.shopl.sdg.ui.screen.component.SelectInputScreen
import com.shopl.sdg.ui.screen.component.TimeSelectInputScreen
import com.shopl.sdg.ui.screen.component.ToastScreen
import com.shopl.sdg.ui.screen.component.button.BottomButtonScreen
import com.shopl.sdg.ui.screen.component.button.BoxButtonScreen
import com.shopl.sdg.ui.screen.component.button.CapsuleButtonScreen
import com.shopl.sdg.ui.screen.component.button.FloatingButtonScreen
import com.shopl.sdg.ui.screen.component.button.GhostButtonScreen
import com.shopl.sdg.ui.screen.component.textinput.FixedTextInputScreen
import com.shopl.sdg.ui.screen.component.textinput.SimpleTextInputScreen
import com.shopl.sdg.ui.screen.component.thumbnail.ReadOnlyThumbnailScreen
import com.shopl.sdg.ui.screen.component.thumbnail.ThumbnailScreen

/**
 * SDG - Component
 *
 * @see <a href="https://www.figma.com/design/qWVshatQ9eqoIn4fdEZqWy/SDG?node-id=6707-15003&m=dev">Figma</a>
 */
@Stable
internal sealed class ComponentScene(
    override val displayLabel: String,
    override val implemented: Boolean,
) : SDGScene(displayLabel, implemented) {

    data object Avatar : ComponentScene(
        displayLabel = "Avatar",
        implemented = true
    ) {
        @Composable
        override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
            AvatarScreen(
                onClickBack = backToScene,
                onClickMenu = { moveToScene(Menu) },
            )
        }
    }

    data object AttachmentElement : ComponentScene(
        displayLabel = "Attachment Element",
        implemented = true
    ) {
        @Composable
        override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
            AttachmentElementScreen(
                onClickBack = backToScene,
                onClickMenu = { moveToScene(Menu) },
            )
        }
    }

    @Stable
    sealed class Badge(
        override val displayLabel: String,
        override val implemented: Boolean,
    ) : ComponentScene(displayLabel, implemented) {
        data object CapsuleBadge : Badge(
            displayLabel = "Capsule Badge",
            implemented = false
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                throw IllegalStateException("Not implemented")
            }
        }

        data object BoxBadge : Badge(
            displayLabel = "Box Badge",
            implemented = true
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                BoxBadgeScreen(
                    onClickBack = backToScene,
                    onClickMenu = { moveToScene(Menu) },
                )
            }
        }
    }

    @Stable
    sealed class Button(
        override val displayLabel: String,
        override val implemented: Boolean,
    ) : ComponentScene(displayLabel, implemented) {
        data object BottomButton : Button(
            displayLabel = "Bottom Button",
            implemented = true
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                BottomButtonScreen(
                    onClickBack = backToScene,
                    onClickMenu = {
                        moveToScene(Menu)
                    }
                )
            }
        }

        data object BoxButton : Button(
            displayLabel = "Box Button",
            implemented = true
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                BoxButtonScreen(
                    onClickBack = backToScene,
                    onClickMenu = {
                        moveToScene(Menu)
                    }
                )
            }
        }

        data object CapsuleButton : Button(
            displayLabel = "Capsule Button",
            implemented = true
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                CapsuleButtonScreen(
                    onClickBack = backToScene,
                    onClickMenu = {
                        moveToScene(Menu)
                    }
                )
            }
        }

        data object FloatingButton : Button(
            displayLabel = "Floating Button",
            implemented = true
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                FloatingButtonScreen(
                    onClickBack = backToScene,
                    onClickMenu = {
                        moveToScene(Menu)
                    }
                )
            }
        }

        data object GhostButton : Button(
            displayLabel = "Ghost Button",
            implemented = true
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                GhostButtonScreen(
                    onClickBack = backToScene,
                    onClickMenu = {
                        moveToScene(Menu)
                    }
                )
            }
        }

        data object IconButton : Button(
            displayLabel = "Icon Button",
            implemented = false
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                throw IllegalStateException("Not implemented")
            }
        }
    }

    data object Calendar : ComponentScene(
        displayLabel = "Calendar",
        implemented = false
    ) {
        @Composable
        override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
            throw IllegalStateException("Not implemented")
        }
    }

    data object Checkbox : ComponentScene(
        displayLabel = "Checkbox",
        implemented = false
    ) {
        @Composable
        override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
            throw IllegalStateException("Not implemented")
        }
    }

    data object CheckOption : ComponentScene(
        displayLabel = "Check Option",
        implemented = false
    ) {
        @Composable
        override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
            throw IllegalStateException("Not implemented")
        }
    }

    data object Dropdown : ComponentScene(
        displayLabel = "Dropdown",
        implemented = true,
    ) {
        @Composable
        override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
            DropdownScreen(
                onClickBack = backToScene,
                onClickMenu = {
                    moveToScene(Menu)
                },
            )
        }
    }

    @Stable
    sealed class EmptyIcon(
        override val displayLabel: String,
        override val implemented: Boolean,
    ) : ComponentScene(displayLabel, implemented) {
        data object BasicEmptyIcon : EmptyIcon(
            displayLabel = "Empty Icon",
            implemented = true
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                EmptyIconScreen(
                    onClickBack = backToScene,
                    onClickMenu = { moveToScene(Menu) },
                )
            }
        }

        data object ContentsEmptyIcon : EmptyIcon(
            displayLabel = "Contents Empty Icon",
            implemented = false
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                throw IllegalStateException("Not implemented")
            }
        }
    }

    @Stable
    sealed class Indicator(
        override val displayLabel: String,
        override val implemented: Boolean,
    ) : ComponentScene(displayLabel, implemented) {
        data object TextIndicator : Indicator(
            displayLabel = "Text Indicator",
            implemented = false
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                throw IllegalStateException("Not implemented")
            }
        }

        data object NumberIndicator : Indicator(
            displayLabel = "Number Indicator",
            implemented = false
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                throw IllegalStateException("Not implemented")
            }
        }

        data object DotIndicator : Indicator(
            displayLabel = "Dot Indicator",
            implemented = false
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                throw IllegalStateException("Not implemented")
            }
        }
    }

    data object IconLabel : ComponentScene(
        displayLabel = "Icon Label",
        implemented = true,
    ) {
        @Composable
        override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
            IconLabelScreen(
                onClickBack = backToScene,
                onClickMenu = {
                    moveToScene(Menu)
                },
            )
        }
    }

    data object NumberPicker : ComponentScene(
        displayLabel = "Number Picker",
        implemented = false
    ) {
        @Composable
        override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
            throw IllegalStateException("Not implemented")
        }
    }

    @Stable
    sealed class Progress(
        override val displayLabel: String,
        override val implemented: Boolean,
    ) : ComponentScene(displayLabel, implemented) {
        data object SystemProgress : Progress(
            displayLabel = "System Progress",
            implemented = false
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                throw IllegalStateException("Not implemented")
            }
        }

        data object CircularProgress : Progress(
            displayLabel = "Circular Progress",
            implemented = false
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                throw IllegalStateException("Not implemented")
            }
        }

        data object DotProgress : Progress(
            displayLabel = "Dot Progress",
            implemented = false
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                throw IllegalStateException("Not implemented")
            }
        }

        data object LinearProgress : Progress(
            displayLabel = "Linear Progress",
            implemented = true
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                LinearProgressScreen(
                    onClickBack = backToScene,
                    onClickMenu = { moveToScene(Menu) },
                )
            }
        }
    }

    data object Radio : ComponentScene(
        displayLabel = "Radio",
        implemented = false
    ) {
        @Composable
        override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
            throw IllegalStateException("Not implemented")
        }
    }

    @Stable
    sealed class SearchBar(
        override val displayLabel: String,
        override val implemented: Boolean,
    ) : ComponentScene(displayLabel, implemented) {
        data object CapsuleSearch : SearchBar(
            displayLabel = "Capsule Search",
            implemented = false
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                throw IllegalStateException("Not implemented")
            }
        }

        data object BoxSearch : SearchBar(
            displayLabel = "Box Search",
            implemented = false
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                throw IllegalStateException("Not implemented")
            }
        }

        data object CategorySearch : SearchBar(
            displayLabel = "Category Search",
            implemented = false
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                throw IllegalStateException("Not implemented")
            }
        }
    }

    data object Segment : ComponentScene(
        displayLabel = "Segment",
        implemented = false
    ) {
        @Composable
        override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
            throw IllegalStateException("Not implemented")
        }
    }

    data object SelectInput : ComponentScene(
        displayLabel = "Select Input",
        implemented = true
    ) {
        @Composable
        override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
            SelectInputScreen(
                onClickBack = backToScene,
                onClickMenu = {
                    moveToScene(Menu)
                }
            )
        }
    }

    @Stable
    sealed class Tab(
        override val displayLabel: String,
        override val implemented: Boolean,
    ) : ComponentScene(displayLabel, implemented) {
        data object ScrollTab : Tab(
            displayLabel = "Scroll Tab",
            implemented = true
        ) {
            /** Scroll Tab 샘플과 뒤로가기·메뉴 이동을 연결합니다. */
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                ScrollTabScreen(
                    onClickBack = backToScene,
                    onClickMenu = { moveToScene(Menu) },
                )
            }
        }

        data object FixedTab : Tab(
            displayLabel = "Fixed Tab",
            implemented = true
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                FixedTabScreen(
                    onClickBack = backToScene,
                    onClickMenu = { moveToScene(Menu) },
                )
            }
        }

        data object BoxTab : Tab(
            displayLabel = "Box Tab",
            implemented = true
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                BoxTabScreen(
                    onClickBack = backToScene,
                    onClickMenu = { moveToScene(Menu) },
                )
            }
        }

        data object IconTab : Tab(
            displayLabel = "Icon Tab",
            implemented = true
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                IconTabScreen(
                    onClickBack = backToScene,
                    onClickMenu = { moveToScene(Menu) },
                )
            }
        }
    }

    @Stable
    sealed class TextInput(
        override val displayLabel: String,
        override val implemented: Boolean,
    ) : ComponentScene(displayLabel, implemented) {
        data object SimpleTextInput : TextInput(
            displayLabel = "Simple Text Input",
            implemented = true
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                SimpleTextInputScreen(
                    onClickBack = backToScene,
                    onClickMenu = {
                        moveToScene(Menu)
                    },
                )
            }
        }

        data object FixedTextInput : TextInput(
            displayLabel = "Fixed Text Input",
            implemented = true
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                FixedTextInputScreen(
                    onClickBack = backToScene,
                    onClickMenu = {
                        moveToScene(Menu)
                    }
                )
            }
        }

        data object UnderlineInput : TextInput(
            displayLabel = "Underline Input",
            implemented = false
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                throw IllegalStateException("Not implemented")
            }
        }

        data object LoginInput : TextInput(
            displayLabel = "Login Input",
            implemented = false
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                throw IllegalStateException("Not implemented")
            }
        }
    }

    data object Thumbnail : ComponentScene(
        displayLabel = "Thumbnail",
        implemented = true,
    ) {
        @Composable
        override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
            ThumbnailScreen(
                onClickBack = backToScene,
                onClickMenu = { moveToScene(Menu) },
            )
        }
    }

    data object ReadOnlyThumbnail : ComponentScene(
        displayLabel = "Readonly Thumbnail",
        implemented = true,
    ) {
        @Composable
        override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
            ReadOnlyThumbnailScreen(
                onClickBack = backToScene,
                onClickMenu = { moveToScene(Menu) },
            )
        }
    }

    data object Thumbnails : ComponentScene(
        displayLabel = "Thumbnails",
        implemented = false
    ) {
        @Composable
        override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
            throw IllegalStateException("Not implemented")
        }
    }

    data object TimePicker : ComponentScene(
        displayLabel = "Time Picker",
        implemented = false
    ) {
        @Composable
        override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
            throw IllegalStateException("Not implemented")
        }
    }

    data object TimeSelectInput : ComponentScene(
        displayLabel = "Time Select Input",
        implemented = true
    ) {
        @Composable
        override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
            TimeSelectInputScreen(
                onClickBack = backToScene,
                onClickMenu = {
                    moveToScene(Menu)
                },
            )
        }
    }

    data object Toast : ComponentScene(
        displayLabel = "Toast",
        implemented = true
    ) {
        @Composable
        override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
            ToastScreen(
                onClickBack = backToScene,
                onClickMenu = {
                    moveToScene(Menu)
                },
            )
        }
    }

    data object Toggle : ComponentScene(
        displayLabel = "Toggle",
        implemented = false
    ) {
        @Composable
        override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
            throw IllegalStateException("Not implemented")
        }
    }

    data object Tooltip : ComponentScene(
        displayLabel = "Tooltip",
        implemented = false
    ) {
        @Composable
        override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
            throw IllegalStateException("Not implemented")
        }
    }
}
