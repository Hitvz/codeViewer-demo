package space.xxhui.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.text.selection.DisableSelection
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import space.xxhui.platform.HomeFolder
import space.xxhui.ui.common.LocalTheme
import space.xxhui.ui.common.Settings
import space.xxhui.ui.common.Theme
import space.xxhui.ui.editor.Editors
import space.xxhui.ui.filetree.FileTree

@Composable
fun MainView() {
    val codeViewer = remember {
        val editors = Editors()

        CodeViewer(
            editors = editors,
            fileTree = FileTree(HomeFolder, editors),
            settings = Settings()
        )
    }

    DisableSelection {
        val theme = if (isSystemInDarkTheme()) Theme.dark else Theme.light

        CompositionLocalProvider(
            LocalTheme provides theme,
        ) {
            MaterialTheme(
                colorScheme = theme.materialColors
            ) {
                Surface {
                    CodeViewerView(codeViewer)
                }
            }
        }
    }
}