package com.opennova.core

object GridCollisionDetector {

    fun isOccupied(
        items: List<DesktopItem>,
        page: Int,
        column: Int,
        row: Int
    ): Boolean {
        return items.any {
            it.position.page == page &&
            it.position.column == column &&
            it.position.row == row
        }
    }
}
