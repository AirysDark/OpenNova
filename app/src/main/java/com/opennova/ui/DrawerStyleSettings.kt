package com.opennova.ui

import androidx.compose.material3.*
import androidx.compose.runtime.*
import com.opennova.core.DrawerStyleEngine

@Composable
fun DrawerStyleSettings() {

    var transparency by remember {
        mutableStateOf(
            DrawerStyleEngine.transparency
        )
    }

    Slider(
        value = transparency,
        onValueChange = {
            transparency = it
            DrawerStyleEngine.transparency = it
        },
        valueRange = 0f..1f
    )

}
