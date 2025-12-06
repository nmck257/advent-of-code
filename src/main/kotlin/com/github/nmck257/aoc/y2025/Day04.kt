package com.github.nmck257.aoc.y2025

import com.github.nmck257.aoc.Grid
import com.github.nmck257.aoc.get
import com.github.nmck257.aoc.grid
import com.github.nmck257.aoc.lastColumn
import com.github.nmck257.aoc.lastRow
import com.github.nmck257.aoc.neighborValues
import com.github.nmck257.aoc.toString

fun naiveCountRemovablePaper2(gridString: String): Int {
    val grid = grid(gridString, ::Spot)
    var totalRemoved = 0
    var justRemoved: Int
    do {
        grid.mutateWithNeighborPaperCounts()
        justRemoved = grid.removeMovablePaper()
        totalRemoved += justRemoved
    } while (justRemoved != 0)
    return totalRemoved
}

fun highlightMovablePaper(gridString: String): String = grid(gridString, ::Spot)
    .also { it.mutateWithNeighborPaperCounts() }
    .toString(Spot::toChar)

fun countMovablePaper(gridString: String): Int = grid(gridString, ::Spot)
    .also { it.mutateWithNeighborPaperCounts() }
    .countMovablePaper()

private fun Grid<Spot>.removeMovablePaper(): Int {
    var removedCount = 0
    for (row: Int in 0.rangeTo(lastRow())) {
        for (col: Int in 0.rangeTo(lastColumn())) {
            this[row, col] = 
                if (this[row, col].neighborPaperCount < 4) Spot(SpotType.EMPTY)
                    .also { if (this[row, col].type == SpotType.PAPER) removedCount++}
                else Spot(this[row, col].type
            )
        }
    }
    return removedCount
}

private fun Grid<Spot>.mutateWithNeighborPaperCounts() {
    for (row: Int in 0.rangeTo(lastRow())) {
        for (col: Int in 0.rangeTo(lastColumn())) {
            this[row, col].neighborPaperCount = neighborValues(row, col)
                .count { it.type == SpotType.PAPER }
        }
    }
}

private fun Grid<Spot>.countMovablePaper() =
    sumOf { it.count { spot -> spot.type == SpotType.PAPER && spot.neighborPaperCount < 4 } }

private data class Spot(
    val type: SpotType,
    var neighborPaperCount: Int = 0,
) {
    constructor(char: Char) : this(
        when(char) {
            '@' -> SpotType.PAPER
            '.' -> SpotType.EMPTY
            else -> throw IllegalArgumentException("Unexpected character $char")
        }
    )

    fun toChar() = when(type) {
        SpotType.EMPTY -> '.'
        SpotType.PAPER ->
            if (neighborPaperCount < 4) 'x'
            else '@'
    }
}
private enum class SpotType { EMPTY, PAPER }
