package com.opennova.core

data class GridPosition(
    val page: Int,
    val column: Int,
    val row: Int,
    val x: Float = 0f,
    val y: Float = 0f
)
