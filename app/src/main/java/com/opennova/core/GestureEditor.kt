package com.opennova.core

data class GestureMapping(
    val gesture: String,
    var action: LauncherAction?
)

object GestureEditor {
    val mappings = mutableListOf<GestureMapping>()

    fun set(
        gesture: String,
        action: LauncherAction
    ) {
        val existing = mappings.find {
            it.gesture == gesture
        }
        if (existing != null) {
            existing.action = action
        } else {
            mappings.add(
                GestureMapping(
                    gesture,
                    action
                )
            )
        }
    }
}
