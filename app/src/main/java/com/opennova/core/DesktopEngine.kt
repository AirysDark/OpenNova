package com.opennova.core

import com.opennova.system.AppInfo

object DesktopEngine {

    val state = DesktopState()

    fun addIcon(app: AppInfo, page: Int, column: Int, row: Int) {
        if (GridCollisionDetector.isOccupied(state.items, page, column, row)) {
            return
        }
        val item = DesktopItem(
            app = app,
            position = GridPosition(page = page, column = column, row = row)
        )
        state.items.add(item)
    }

    fun removeIcon(page: Int, column: Int, row: Int) {
        state.items.removeIf {
            it.position.page == page && it.position.column == column && it.position.row == row
        }
    }

    fun getItemsForPage(page: Int): List<DesktopItem> {
        return state.items.filter { it.position.page == page }
    }

    fun restore(layout: DesktopState) {
        state.items.clear()
        state.items.addAll(layout.items)
    }
}
