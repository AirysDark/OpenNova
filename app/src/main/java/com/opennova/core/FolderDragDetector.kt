package com.opennova.core

import com.opennova.system.AppInfo
import kotlin.math.sqrt

object FolderDragDetector {
    private const val OVERLAP_THRESHOLD = 0.5f

    fun detectOverlap(
        draggedX: Float,
        draggedY: Float,
        items: List<DesktopItem>,
        iconSizePx: Int
    ): DesktopItem? {
        return items.find { item ->
            val dist = calculateDistance(draggedX, draggedY, item.position.x, item.position.y)
            dist < iconSizePx * OVERLAP_THRESHOLD
        }
    }

    private fun calculateDistance(x1: Float, y1: Float, x2: Float, y2: Float): Float {
        val dx = x2 - x1
        val dy = y2 - y1
        return sqrt(dx * dx + dy * dy)
    }

    fun triggerFolderCreation(targetItem: DesktopItem, draggedApp: AppInfo) {
        if (targetItem.app != null) {
            FolderEngine.createFolder(targetItem.app, draggedApp)
            DesktopEngine.removeIcon(
                targetItem.position.page,
                targetItem.position.column,
                targetItem.position.row
            )
        }
    }
}
