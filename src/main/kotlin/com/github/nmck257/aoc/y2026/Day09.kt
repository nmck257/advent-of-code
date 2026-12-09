package com.github.nmck257.aoc.y2026

import com.github.nmck257.aoc.Grid
import com.github.nmck257.aoc.grid
import com.github.nmck257.aoc.gridIterable
import com.github.nmck257.aoc.toString

fun rebuildAndTimeBoard(input: String): Long = input
    .let(::parseBoard)
    .let(::rebuildBoard)
    .let(::timeBoard)

fun rebuildBoard(input: String): String = rebuildBoard(parseBoard(input)).toString(Spot::char)

private fun rebuildBoard(input: Grid<Spot>): Grid<Spot> {
    TODO()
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
    CORNER_ABOVE_LEFT('J', 13L),
} 