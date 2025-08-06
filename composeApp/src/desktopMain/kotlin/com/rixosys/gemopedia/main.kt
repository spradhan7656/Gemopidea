package com.rixosys.gemopedia


import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.rixosys.gemopedia.di.initKoin


fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Gamopedia",
    ) {
        initKoin()
        App()
    }
}