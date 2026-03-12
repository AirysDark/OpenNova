package com.opennova.core

import com.opennova.system.AppInfo

object DragController {

    var draggedApp: AppInfo? = null

    fun startDrag(app: AppInfo) {
        if (DesktopLockEngine.locked) return
        draggedApp = app
    }

    fun drop(page: Int, x: Float, y: Float, cellWidth: Float, cellHeight: Float) {
        if (DesktopLockEngine.locked) {
            draggedApp = null
            return
        }

        draggedApp?.let {
            val cell = SubGridLayoutManager.mapCoordinatesToCell(x, y, cellWidth, cellHeight)
            DesktopEngine.addIcon(
                it,
                page,
                cell.column,
                cell.row
            )
        }

        draggedApp = null
    }
}
