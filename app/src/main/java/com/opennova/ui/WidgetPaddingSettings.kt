package com.opennova.ui

import androidx.compose.material3.*
import androidx.compose.runtime.*
import com.opennova.core.WidgetPaddingEngine

@Composable
fun WidgetPaddingSettings() {

    var padding by remember {
        mutableStateOf(
            WidgetPaddingEngine.padding
        )
    }

    Slider(
        value = padding,
        onValueChange = {
            padding = it
            WidgetPaddingEngine.padding = it
        },
        valueRange = 0f..32f
    )

}
