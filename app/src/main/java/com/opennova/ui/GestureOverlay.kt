package com.opennova.ui

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import com.opennova.core.GestureEngine
import com.opennova.core.GestureEditor

fun Modifier.gestureLayer(): Modifier {

    return this.pointerInput(Unit) {

        detectTapGestures(

            onDoubleTap = {
                val mapped = GestureEditor.mappings.find { it.gesture == "double_tap" }
                if (mapped != null) {
                    GestureEngine.trigger(mapped.action)
                } else {
                    GestureEngine.trigger(GestureEngine.doubleTapAction)
                }
            }

        )

    }

}
