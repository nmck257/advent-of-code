package com.github.nmck257.aoc.y2025

fun naiveCountRemovablePaper2(gridString: String): Int {
    val grid = grid(gridString)
    var totalRemoved = 0
    var justRemoved: Int
    do {
        grid.mutateWithNeighborPaperCounts()
        justRemoved = grid.removeMovablePaper()
        totalRemoved += justRemoved
    } while (justRemoved != 0)
    return totalRemoved
}

fun highlightMovablePaper(gridString: String): String = grid(gridString)
    .also { it.mutateWithNeighborPaperCounts() }
    .printMovablePaper()

fun countMovablePaper(gridString: String): Int = grid(gridString)
    .also { it.mutateWithNeighborPaperCounts() }
    .countMovablePaper()

private fun Grid.removeMovablePaper(): Int {
    var removedCount = 0
    for (x: Int in 0.rangeTo(lastRow())) {
        for (y: Int in 0.rangeTo(lastColumn())) {
            this[x][y] =
                if (this[x][y].neighborPaperCount < 4) Spot(SpotType.EMPTY)
                    .also { if (this[x][y].type == SpotType.PAPER) removedCount++}
                else Spot(this[x][y].type)
        }
    }
    return removedCount
}

private typealias Grid = MutableList<MutableList<Spot>>
private fun Grid.lastColumn() = lastIndex
private fun Grid.lastRow() = this[0].lastIndex

private fun Grid.mutateWithNeighborPaperCounts() {
    for (x: Int in 0.rangeTo(lastRow())) {
        for (y: Int in 0.rangeTo(lastColumn())) {
            this[x][y].neighborPaperCount = neighborSpots(x, y)
                .count { it.type == SpotType.PAPER }
        }
    }
}

private fun Grid.countMovablePaper() =
    sumOf { it.count { spot -> spot.type == SpotType.PAPER && spot.neighborPaperCount < 4 } }
private fun Grid.printMovablePaper(): String {
    val stringBuilder = StringBuilder()
    for (y: Int in 0.rangeTo(lastColumn())) {
        for (x: Int in 0.rangeTo(lastRow())) {
            stringBuilder.append(this[x][y].print())
        }
        stringBuilder.append("\n")
    }
    return stringBuilder.toString().trimEnd()
}

private fun Grid.neighborSpots(x: Int, y: Int) = listOfNotNull(
    spotOrNull(x - 1, y - 1),
    spotOrNull(x - 1, y),
    spotOrNull(x - 1, y + 1),
    spotOrNull(x, y - 1),
    spotOrNull(x, y + 1),
    spotOrNull(x + 1, y - 1),
    spotOrNull(x + 1, y),
    spotOrNull(x + 1, y + 1),
)

private fun Grid.spotOrNull(x: Int, y: Int) = takeIf { isValidCoordinates(x, y) }?.let { this[x][y] }

private fun Grid.isValidCoordinates(x: Int, y: Int) =
    x >= 0 && x <= lastColumn() && y >= 0 && y <= lastRow()

private fun grid(gridString: String): Grid {
    val grid = mutableListOf<MutableList<Spot>>()
    gridString.lines().forEachIndexed { _y, line ->
        line.forEachIndexed { x, char ->
            if (x > grid.lastIndex) grid.add(mutableListOf())
            grid[x].add(when (char) {
                '@' -> Spot(SpotType.PAPER)
                '.' -> Spot(SpotType.EMPTY)
                else -> throw IllegalArgumentException("Unexpected character $char")
            })
        }
    }
    return grid
}

private data class Spot(
    val type: SpotType,
    var neighborPaperCount: Int = 0,
) {
    fun print() = when(type) {
        SpotType.EMPTY -> '.'
        SpotType.PAPER ->
            if (neighborPaperCount < 4) 'x'
            else '@'
    }
}
private enum class SpotType { EMPTY, PAPER }
