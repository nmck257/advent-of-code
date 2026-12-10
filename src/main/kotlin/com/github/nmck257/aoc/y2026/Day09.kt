package com.github.nmck257.aoc.y2026

import com.github.nmck257.aoc.*
import com.github.nmck257.aoc.RelativeDirection.*

fun rebuildAndTimeBoard(input: String): Long = input
    .let(::parseBoard)
    .let(::rebuildBoard)
    .let(::timeBoard)

fun rebuildBoard(input: String): String = rebuildBoard(parseBoard(input)).print()

private fun Grid<BoardSpot>.print() = toString(BoardSpot::char)

// mutates and returns
private fun rebuildBoard(grid: Grid<BoardSpot>): Grid<BoardSpot> {
    fun replaceIfDamaged(row: Int, col: Int, spot: BoardSpot) { if (grid[row, col] == BoardSpot.DAMAGED) grid[row, col] = spot }
    replaceIfDamaged(0, 0, BoardSpot.CORNER_BELOW_RIGHT)
    replaceIfDamaged(0, grid.lastColumn(), BoardSpot.CORNER_BELOW_LEFT)
    replaceIfDamaged(grid.lastRow(), 0, BoardSpot.CORNER_ABOVE_RIGHT)
    replaceIfDamaged(grid.lastRow(), grid.lastColumn(), BoardSpot.CORNER_ABOVE_LEFT)
    
    var checkSpots = grid.gridIterable().filter { it.value != BoardSpot.DAMAGED }.toList()
    while (checkSpots.isNotEmpty()) {
        println("Checking ${checkSpots.size} spots")
        val updated = mutableSetOf<GridItem<BoardSpot>>()
        checkSpots.forEach { gridItem -> 
            AbsoluteDirection.entries.forEach { direction ->
                val connects = gridItem.value.connects(direction)
                val candidate = gridItem.travel(direction)
                if (connects != null && candidate?.value == BoardSpot.DAMAGED) {
                    fun connectsBack(relativeDirection: RelativeDirection) =
                        (candidate.travel(direction.turn(relativeDirection))?.value ?: BoardSpot.OBSTRUCTION)
                            .connects(direction.turn(relativeDirection).turn(BACK))
                    val connectsByDirection = mapOf(
                        FORWARD to connectsBack(FORWARD),
                        LEFT to connectsBack(LEFT),
                        RIGHT to connectsBack(RIGHT), 
                    )
                    val totals = connectsByDirection.values
                    val canUpdate = when(totals.count { it == connects }) {
                        1 -> true
                        0 -> when (totals.count { it == !connects }) {
                            2 -> true
                            1, 0 -> false
                            else -> error("how did we get $totals")
                        }
                        else -> error("how did we get $totals")
                    }
                    if (canUpdate) {
                        val otherDirection = (connectsByDirection.entries.singleOrNull { it.value == connects }
                            ?: connectsByDirection.entries.single { it.value != !connects })
                            .key.let { direction.turn(it) }
                        val newType =
                            if (connects) BoardSpot.withConnections(direction.turn(BACK), otherDirection)
                            else BoardSpot.withConnections(*AbsoluteDirection.entries
                                .filter { it != direction.turn(BACK) && it != otherDirection}.toTypedArray())
                        candidate.value = newType
                        updated.add(candidate)
                    }
                }
            }
        }
        checkSpots = updated.toList()
    }
    return grid
}

fun timeBoard(input: String): Long = timeBoard(parseBoard(input))

private fun timeBoard(board: Grid<BoardSpot>): Long = board.gridIterable().sumOf {
    it.value.printTime * (1 + it.row + it.col * 1000)
}

private fun parseBoard(input: String): Grid<BoardSpot> = grid(input) { c -> BoardSpot.entries.single { it.char == c }}

private enum class BoardSpot(val char: Char, val printTime: Long) {
    OBSTRUCTION('#', 0L),
    DAMAGED('.', 0L),
    VERTICAL('|', 2L),
    HORIZONTAL('-', 3L),
    CORNER_BELOW_RIGHT('F', 5L),
    CORNER_BELOW_LEFT('7', 7L),
    CORNER_ABOVE_RIGHT('L', 11L),
    CORNER_ABOVE_LEFT('J', 13L);
    
    companion object {
        fun withConnections(vararg directions: AbsoluteDirection): BoardSpot {
            assert(directions.size == 2) { "this isn't 2: ${directions.map { it.name }}" }
            return if (directions.contains(AbsoluteDirection.NORTH)) {
                if (directions.contains(AbsoluteDirection.WEST)) CORNER_ABOVE_LEFT
                else if (directions.contains(AbsoluteDirection.EAST)) CORNER_ABOVE_RIGHT
                else VERTICAL
            } else if (directions.contains(AbsoluteDirection.SOUTH)) {
                if (directions.contains(AbsoluteDirection.WEST)) CORNER_BELOW_LEFT
                else CORNER_BELOW_RIGHT
            } else HORIZONTAL
        }
    }
    
    fun connects(direction: AbsoluteDirection) = when (direction) {
        AbsoluteDirection.NORTH -> when (this) {
            DAMAGED -> null
            VERTICAL, CORNER_ABOVE_LEFT, CORNER_ABOVE_RIGHT -> true
            else -> false
        }
        AbsoluteDirection.SOUTH -> when (this) {
            DAMAGED -> null
            VERTICAL, CORNER_BELOW_LEFT, CORNER_BELOW_RIGHT -> true
            else -> false
        }
        AbsoluteDirection.EAST -> when (this) {
            DAMAGED -> null
            HORIZONTAL, CORNER_ABOVE_RIGHT, CORNER_BELOW_RIGHT -> true
            else -> false
        }
        AbsoluteDirection.WEST -> when (this) {
            DAMAGED -> null
            HORIZONTAL, CORNER_ABOVE_LEFT, CORNER_BELOW_LEFT -> true
            else -> false
        }
    }

}