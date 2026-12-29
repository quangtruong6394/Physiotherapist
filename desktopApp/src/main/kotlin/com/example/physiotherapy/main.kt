package com.example.physiotherapy

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Physiotherapy",
    ) {
        App()
    }
}
