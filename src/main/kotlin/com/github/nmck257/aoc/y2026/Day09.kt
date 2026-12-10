package com.github.nmck257.aoc.y2026

import com.github.nmck257.aoc.*

fun rebuildAndTimeBoard(input: String): Long = input
    .let(::parseBoard)
    .let(::rebuildBoard)
    .let(::timeBoard)

fun rebuildBoard(input: String): String = rebuildBoard(parseBoard(input)).toString(Spot::char)

// mutates and returns
private fun rebuildBoard(grid: Grid<Spot>): Grid<Spot> {
    var checkSpots = grid.gridIterable().toList()
    while (checkSpots.isNotEmpty()) {
        val checkNext = mutableSetOf<GridItem<Spot>>()
        checkSpots.forEach { gridItem -> 
            if (gridItem.value == Spot.DAMAGED) {
                val connectsAbove = (gridItem.aboveOrNull()?.value ?: Spot.OBSTRUCTION).connectsBelow()
                val connectsBelow = (gridItem.belowOrNull()?.value ?: Spot.OBSTRUCTION).connectsAbove()
                val connectsLeft = (gridItem.leftOrNull()?.value ?: Spot.OBSTRUCTION).connectsRight()
                val connectsRight = (gridItem.rightOrNull()?.value ?: Spot.OBSTRUCTION).connectsLeft()
                
                val totals = listOf<Boolean?>(connectsAbove, connectsBelow, connectsLeft, connectsRight)
                val newType: Spot? = when(totals.count { it == true }) {
                    4 -> error("Illegal +")
                    3 -> error("Illegal T")
                    2 -> {
                        if (connectsAbove == true) {
                            if (connectsBelow == true) Spot.VERTICAL
                            else if (connectsLeft == true) Spot.CORNER_ABOVE_LEFT
                            else Spot.CORNER_ABOVE_RIGHT
                        }
                        else if (connectsBelow == true) {
                            if (connectsLeft == true) Spot.CORNER_BELOW_LEFT
                            else Spot.CORNER_BELOW_RIGHT
                        }
                        else Spot.HORIZONTAL
                    }
                    1, 0 -> when (totals.count { it == false }) {
                        4, 3 -> error("Illegal secret obstruction / dead-end")
                        2 -> {
                            if (connectsAbove != false) {
                                if (connectsBelow != false) Spot.VERTICAL
                                else if (connectsLeft != false) Spot.CORNER_ABOVE_LEFT
                                else Spot.CORNER_ABOVE_RIGHT
                            }
                            else if (connectsBelow != false) {
                                if (connectsLeft != false) Spot.CORNER_BELOW_LEFT
                                else Spot.CORNER_BELOW_RIGHT
                            }
                            else Spot.HORIZONTAL
                        }
                        1, 0 -> null
                        else -> error("math")
                    }
                    else -> error("math")
                }
                if (newType != null) {
                    grid[gridItem.row, gridItem.col] = newType
                    checkNext.addAll(listOfNotNull(
                        gridItem.aboveOrNull(),
                        gridItem.belowOrNull(),
                        gridItem.leftOrNull(),
                        gridItem.rightOrNull(),
                    ))
                }
            }
        }
        checkSpots = checkNext.toList()
    }
    return grid
}

fun timeBoard(input: String): Long = timeBoard(parseBoard(input))

private fun timeBoard(board: Grid<Spot>): Long = board.gridIterable().sumOf {
    it.value.printTime * (1 + it.row + it.col * 1000)
}

private fun parseBoard(input: String): Grid<Spot> = grid(input) { c -> Spot.entries.single { it.char == c }}

private enum class Spot(val char: Char, val printTime: Long) {
    OBSTRUCTION('#', 0L),
    DAMAGED('.', 0L),
    VERTICAL('|', 2L),
    HORIZONTAL('-', 3L),
    CORNER_BELOW_RIGHT('F', 5L),
    CORNER_BELOW_LEFT('7', 7L),
    CORNER_ABOVE_RIGHT('L', 11L),
    CORNER_ABOVE_LEFT('J', 13L);
    
    fun connectsBelow() = when (this) {
        DAMAGED -> null
        VERTICAL, CORNER_BELOW_LEFT, CORNER_BELOW_RIGHT -> true
        else -> false
    }

    fun connectsAbove() = when (this) {
        DAMAGED -> null
        VERTICAL, CORNER_ABOVE_LEFT, CORNER_ABOVE_RIGHT -> true
        else -> false
    }

    fun connectsLeft() = when (this) {
        DAMAGED -> null
        HORIZONTAL, CORNER_ABOVE_LEFT, CORNER_BELOW_LEFT -> true
        else -> false
    }

    fun connectsRight() = when (this) {
        DAMAGED -> null
        HORIZONTAL, CORNER_ABOVE_RIGHT, CORNER_BELOW_RIGHT -> true
        else -> false
    }
}