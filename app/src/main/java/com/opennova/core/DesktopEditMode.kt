package com.opennova.core

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

object DesktopEditMode {
    var isEditMode by mutableStateOf(false)
    var selectedItem by mutableStateOf<DesktopItem?>(null)

    fun enterEditMode(item: DesktopItem? = null) {
        isEditMode = true
        selectedItem = item
    }

    fun exitEditMode() {
        isEditMode = false
        selectedItem = null
    }

    fun deleteItem(item: DesktopItem) {
        DesktopEngine.removeIcon(item.position.page, item.position.column, item.position.row)
        if (selectedItem == item) {
            selectedItem = null
        }
    }

    fun resizeWidget(item: DesktopItem, newSpanX: Int, newSpanY: Int) {
        // Logic for widget resizing
    }
}
