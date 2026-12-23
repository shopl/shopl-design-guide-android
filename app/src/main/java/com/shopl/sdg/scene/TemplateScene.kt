package com.shopl.sdg.scene

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import com.shopl.sdg.ui.screen.template.BasicHistoryScreen
import com.shopl.sdg.ui.screen.template.CategoryNaviScreen
import com.shopl.sdg.ui.screen.template.CenterPopupScreen
import com.shopl.sdg.ui.screen.template.CheckboxLabelScreen
import com.shopl.sdg.ui.screen.template.CustomHistoryScreen
import com.shopl.sdg.ui.screen.template.MiniListPopupScreen
import com.shopl.sdg.ui.screen.template.MultiThumbnailsScreen
import com.shopl.sdg.ui.screen.template.RichTextInputScreen
import com.shopl.sdg.ui.screen.template.RichTextToolbarScreen
import com.shopl.sdg.ui.screen.template.RichTextViewScreen
import com.shopl.sdg.ui.screen.template.SingleThumbnailsScreen
import com.shopl.sdg.ui.screen.template.TextNaviScreen
import com.shopl.sdg.ui.screen.template.ToastPopupScreen

/**
 * SDG - Template
 *
 * @see <a href="https://www.figma.com/design/qWVshatQ9eqoIn4fdEZqWy/SDG?node-id=16930-2151&m=dev">Figma</a>
 */
@Stable
internal sealed class TemplateScene(
    override val displayLabel: String,
    override val implemented: Boolean,
) : SDGScene(displayLabel, implemented) {

    data object CalendarAndTime : TemplateScene(
        displayLabel = "Calendar and Time",
        implemented = false
    ) {
        @Composable
        override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
            throw IllegalStateException("Not implemented")
        }
    }

    data object CheckboxLabel : TemplateScene(
        displayLabel = "Checkbox Label",
        implemented = true
    ) {
        @Composable
        override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
            CheckboxLabelScreen(
                onClickBack = backToScene,
                onClickMenu = { moveToScene(Menu) },
            )
        }
    }

    data object CheckOptionLabel : TemplateScene(
        displayLabel = "Check Option Label",
        implemented = false
    ) {
        @Composable
        override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
            throw IllegalStateException("Not implemented")
        }
    }

    data object EmptyImg : TemplateScene(
        displayLabel = "Empty Img",
        implemented = false
    ) {
        @Composable
        override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
            throw IllegalStateException("Not implemented")
        }
    }

    @Stable
    sealed class FilterChip(
        override val displayLabel: String,
        override val implemented: Boolean,
    ) : TemplateScene(displayLabel, implemented) {
        data object NaviFilterChip : FilterChip(
            displayLabel = "Navi Filter Chip",
            implemented = false
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                throw IllegalStateException("Not implemented")
            }
        }

        data object BodyFilterChip : FilterChip(
            displayLabel = "Body Filter Chip",
            implemented = false
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                throw IllegalStateException("Not implemented")
            }
        }
    }

    @Stable
    sealed class Form(
        override val displayLabel: String,
        override val implemented: Boolean,
    ) : TemplateScene(displayLabel, implemented) {
        data object DropdownForm : Form(
            displayLabel = "Dropdown Form",
            implemented = false
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                throw IllegalStateException("Not implemented")
            }
        }

        data object SelectForm : Form(
            displayLabel = "Select Form",
            implemented = false
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                throw IllegalStateException("Not implemented")
            }
        }

        data object SimpleTextForm : Form(
            displayLabel = "Simple Text Form",
            implemented = false
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                throw IllegalStateException("Not implemented")
            }
        }

        data object FixedTextForm : Form(
            displayLabel = "Fixed Text Form",
            implemented = false
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                throw IllegalStateException("Not implemented")
            }
        }

        data object TimeSelectForm : Form(
            displayLabel = "Time Select Form",
            implemented = false
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                throw IllegalStateException("Not implemented")
            }
        }
    }

    @Stable
    sealed class FoundationList(
        override val displayLabel: String,
        override val implemented: Boolean,
    ) : TemplateScene(displayLabel, implemented) {
        data object UserList : FoundationList(
            displayLabel = "User List",
            implemented = false
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                throw IllegalStateException("Not implemented")
            }
        }

        data object WorkplaceList : FoundationList(
            displayLabel = "Workplace List",
            implemented = false
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                throw IllegalStateException("Not implemented")
            }
        }

        data object GroupAndPositionList : FoundationList(
            displayLabel = "Group and Position List",
            implemented = false
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                throw IllegalStateException("Not implemented")
            }
        }
    }

    data object BasicHistory : TemplateScene(
        displayLabel = "Basic History",
        implemented = true,
    ) {
        @Composable
        override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
            BasicHistoryScreen(
                onClickBack = backToScene,
                onClickMenu = { moveToScene(Menu) },
            )
        }
    }

    data object CustomHistory : TemplateScene(
        displayLabel = "Custom History",
        implemented = true
    ) {
        @Composable
        override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
            CustomHistoryScreen(
                onClickBack = backToScene,
                onClickMenu = { moveToScene(Menu) },
            )
        }
    }

    data object HistoryMini : TemplateScene(
        displayLabel = "History Mini",
        implemented = false
    ) {
        @Composable
        override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
            throw IllegalStateException("Not implemented")
        }
    }

    data object ListHeader : TemplateScene(
        displayLabel = "List Header",
        implemented = false
    ) {
        @Composable
        override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
            throw IllegalStateException("Not implemented")
        }
    }

    data object MultiCalendar : TemplateScene(
        displayLabel = "Multi Calendar",
        implemented = false
    ) {
        @Composable
        override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
            throw IllegalStateException("Not implemented")
        }
    }

    data object MultiTimePicker : TemplateScene(
        displayLabel = "Multi Time Picker",
        implemented = false
    ) {
        @Composable
        override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
            throw IllegalStateException("Not implemented")
        }
    }

    @Stable
    sealed class Navigation(
        override val displayLabel: String,
        override val implemented: Boolean,
    ) : TemplateScene(displayLabel, implemented) {
        data object BasicNavi : Navigation(
            displayLabel = "Basic Navi",
            implemented = false
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                throw IllegalStateException("Not implemented")
            }
        }

        data object CategoryNavi : Navigation(
            displayLabel = "Category Navi",
            implemented = true
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                CategoryNaviScreen(
                    onClickBack = backToScene,
                    onClickMenu = { moveToScene(Menu) },
                )
            }
        }

        data object TextNavi : Navigation(
            displayLabel = "Text Navi",
            implemented = true
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                TextNaviScreen(
                    onClickBack = backToScene,
                    onClickMenu = { moveToScene(Menu) },
                )
            }
        }

        data object SearchNavi : Navigation(
            displayLabel = "Search Navi",
            implemented = false
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                throw IllegalStateException("Not implemented")
            }
        }
    }

    @Stable
    sealed class Popup(
        override val displayLabel: String,
        override val implemented: Boolean,
    ) : TemplateScene(displayLabel, implemented) {
        data object CenterPopup : Popup(
            displayLabel = "Center Popup",
            implemented = true
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                CenterPopupScreen(
                    onClickBack = backToScene,
                    onClickMenu = { moveToScene(Menu) },
                )
            }
        }

        data object BottomPopup : Popup(
            displayLabel = "Bottom Popup",
            implemented = false
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                throw IllegalStateException("Not implemented")
            }
        }

        data object ListPopup : Popup(
            displayLabel = "List Popup",
            implemented = false
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                throw IllegalStateException("Not implemented")
            }
        }

        data object MiniListPopup : Popup(
            displayLabel = "Mini List Popup",
            implemented = true
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                MiniListPopupScreen(
                    onClickBack = backToScene,
                    onClickMenu = { moveToScene(Menu) },
                )
            }
        }

        data object IconPopup : Popup(
            displayLabel = "Icon Popup",
            implemented = false
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                throw IllegalStateException("Not implemented")
            }
        }

        data object ToastPopup : Popup(
            displayLabel = "Toast Popup",
            implemented = true
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                ToastPopupScreen(
                    onClickBack = backToScene,
                    onClickMenu = { moveToScene(Menu) },
                )
            }
        }
    }

    @Stable
    sealed class Profile(
        override val displayLabel: String,
        override val implemented: Boolean,
    ) : TemplateScene(displayLabel, implemented) {
        data object BasicProfile : Profile(
            displayLabel = "Basic Profile",
            implemented = false
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                throw IllegalStateException("Not implemented")
            }
        }

        data object SecondProfile : Profile(
            displayLabel = "Second Profile",
            implemented = false
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                throw IllegalStateException("Not implemented")
            }
        }

        data object SimpleProfile : Profile(
            displayLabel = "Simple Profile",
            implemented = false
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                throw IllegalStateException("Not implemented")
            }
        }

        data object MiniProfile : Profile(
            displayLabel = "Mini Profile",
            implemented = false
        ) {
            @Composable
            override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
                throw IllegalStateException("Not implemented")
            }
        }
    }

    data object RichTextView : TemplateScene(
        displayLabel = "Rich Text View",
        implemented = true
    ) {
        @Composable
        override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
            RichTextViewScreen(
                onClickBack = backToScene,
                onClickMenu = { moveToScene(Menu) },
            )
        }
    }

    data object RichTextToolbar : TemplateScene(
        displayLabel = "Rich Text Toolbar",
        implemented = true,
    ) {
        @Composable
        override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
            RichTextToolbarScreen(onClickBack = backToScene, onClickMenu = { moveToScene(Menu) })
        }
    }

    data object RichTextInput : TemplateScene(
        displayLabel = "Rich Text Input",
        implemented = true,
    ) {
        @Composable
        override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
            RichTextInputScreen(onClickBack = backToScene, onClickMenu = { moveToScene(Menu) })
        }
    }

    data object RadioLabel : TemplateScene(
        displayLabel = "Radio Label",
        implemented = false
    ) {
        @Composable
        override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
            throw IllegalStateException("Not implemented")
        }
    }

    data object SingleThumbnails : TemplateScene(
        displayLabel = "Single Thumbnails",
        implemented = true,
    ) {
        @Composable
        override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
            SingleThumbnailsScreen(
                onClickBack = backToScene,
                onClickMenu = { moveToScene(Menu) },
            )
        }
    }

    data object MultiThumbnails : TemplateScene(
        displayLabel = "Multi Thumbnails",
        implemented = true,
    ) {
        @Composable
        override fun Screen(moveToScene: (SDGScene) -> Unit, backToScene: () -> Unit) {
            MultiThumbnailsScreen(
                onClickBack = backToScene,
                onClickMenu = { moveToScene(Menu) },
            )
        }
    }
}
