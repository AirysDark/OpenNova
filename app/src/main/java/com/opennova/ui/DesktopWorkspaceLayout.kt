package com.opennova.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.unit.Constraints
import com.opennova.core.DesktopItem
import kotlin.math.roundToInt

@Composable
fun DesktopWorkspaceLayout(
    items: List<DesktopItem>,
    columns: Int,
    rows: Int,
    modifier: Modifier = Modifier,
    content: @Composable (DesktopItem) -> Unit
) {
    Layout(
        modifier = modifier,
        content = {
            items.forEach { item ->
                content(item)
            }
        }
    ) { measurables, constraints ->
        val cellWidth = constraints.maxWidth.toFloat() / columns
        val cellHeight = constraints.maxHeight.toFloat() / rows

        val placeables = measurables.mapIndexed { index, measurable ->
            val item = items[index]
            val itemConstraints = Constraints.fixed(
                (cellWidth * item.spanX).roundToInt(),
                (cellHeight * item.spanY).roundToInt()
            )
            measurable.measure(itemConstraints) to item
        }

        layout(constraints.maxWidth, constraints.maxHeight) {
            placeables.forEach { (placeable, item) ->
                val x = (item.position.column * cellWidth).roundToInt()
                val y = (item.position.row * cellHeight).roundToInt()
                placeable.placeRelative(x, y)
            }
        }
    }
}
