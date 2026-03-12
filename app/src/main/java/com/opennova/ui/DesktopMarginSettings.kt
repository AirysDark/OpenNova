package com.opennova.ui

import androidx.compose.material3.*
import androidx.compose.runtime.*
import com.opennova.core.DesktopMarginEngine

@Composable
fun DesktopMarginSettings() {

    var margin by remember {
        mutableStateOf(
            DesktopMarginEngine.margin
        )
    }

    Slider(
        value = margin,
        onValueChange = {
            margin = it
            DesktopMarginEngine.margin = it
        },
        valueRange = 0f..64f
    )

}
