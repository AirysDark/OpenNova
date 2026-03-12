package com.opennova.core

import com.opennova.storage.SettingsStore

object SubGridLayoutManager {

    data class GridCell(val column: Int, val row: Int)

    fun mapCoordinatesToCell(x: Float, y: Float, cellWidth: Float, cellHeight: Float): GridCell {
        val col = (x / cellWidth).toInt().coerceAtLeast(0)
        val row = (y / cellHeight).toInt().coerceAtLeast(0)
        return GridCell(col, row)
    }

    fun getPixelPosition(
        position: GridPosition,
        cellWidth: Float,
        cellHeight: Float
    ): Pair<Float, Float> {
        val x = if (position.x != 0f) position.x else position.column * cellWidth
        val y = if (position.y != 0f) position.y else position.row * cellHeight
        return Pair(x, y)
    }

    fun snapToGrid(
        pixelX: Float,
        pixelY: Float,
        cellWidth: Float,
        cellHeight: Float
    ): GridPosition {
        val cell = mapCoordinatesToCell(pixelX, pixelY, cellWidth, cellHeight)
        return GridPosition(page = 0, column = cell.column, row = cell.row, x = pixelX, y = pixelY)
    }
}
