package com.opennova.ui

import androidx.compose.material3.*
import androidx.compose.runtime.*
import com.opennova.core.AnimationEngine
import com.opennova.core.DesktopAnimation

@Composable
fun AnimationSettings() {

    var animation by remember {
        mutableStateOf(
            AnimationEngine.currentAnimation
        )
    }

    DropdownMenu(
        expanded = true,
        onDismissRequest = {}
    ) {
        DesktopAnimation.entries.forEach {
            DropdownMenuItem(
                text = {
                    Text(it.name)
                },
                onClick = {
                    animation = it
                    AnimationEngine.currentAnimation = it
                }
            )
        }
    }

}
