package space.xxhui

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "codeViewer-demo",
    ) {
        App()
    }
}