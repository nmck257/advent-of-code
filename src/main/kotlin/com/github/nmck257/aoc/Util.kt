package com.github.nmck257.aoc

fun resourceReader(path: String) = object{}.javaClass.getResourceAsStream(path)!!
    .bufferedReader()

/**
 * Upper left is 0,0
 */
typealias Grid<T> = List<MutableList<T>>
data class GridItem<T>(val row: Int, val col: Int, val value: T, val grid: Grid<T>)

fun Grid<*>.lastColumn() = lastIndex
fun Grid<*>.lastRow() = this[0].lastIndex
operator fun <T> Grid<T>.get(row: Int, col: Int) = this[col][row]
operator fun <T> Grid<T>.set(row: Int, col: Int, t: T) { this[col][row] = t }
fun <T> Grid<T>.getOrNull(row: Int, col: Int) = takeIf { isValidCoordinates(row, col) }?.let { this[col][row] }
fun Grid<*>.isValidCoordinates(row: Int, col: Int) =
    col >= 0 && col <= lastColumn() && row >= 0 && row <= lastRow()
fun <T> Grid<T>.gridIterable(): Iterable<GridItem<T>> =
    this.withIndex().flatMap { (colIndex, col) ->
        col.withIndex().map { (rowIndex, item) ->
            GridItem(rowIndex, colIndex, item, this) } }
fun <T> GridItem<T>.aboveOrNull() =
    this.grid.getOrNull(row - 1, col)?.let { copy(row = row - 1, value = it)}
fun <T> GridItem<T>.belowOrNull() =
    this.grid.getOrNull(row + 1, col)?.let { copy(row = row + 1, value = it)}
fun <T> GridItem<T>.leftOrNull() =
    this.grid.getOrNull(row, col - 1)?.let { copy(col = col - 1, value = it)}
fun <T> GridItem<T>.rightOrNull() =
    this.grid.getOrNull(row, col + 1)?.let { copy(col = col + 1, value = it)}

fun <T> grid(gridString: String, charTransform: (Char) -> T): Grid<T> {
    val grid = mutableListOf<MutableList<T>>()
    gridString.lines().forEachIndexed { _, line ->
        line.forEachIndexed { col, char ->
            if (col > grid.lastIndex) grid.add(mutableListOf())
            grid[col].add(charTransform(char))
        }
    }
    return grid
}

fun <T> Grid<T>.neighborValues(row: Int, col: Int) = listOfNotNull(
    getOrNull(row - 1, col - 1),
    getOrNull(row - 1, col),
    getOrNull(row - 1, col + 1),
    getOrNull(row, col - 1),
    getOrNull(row, col + 1),
    getOrNull(row + 1, col - 1),
    getOrNull(row + 1, col),
    getOrNull(row + 1, col + 1),
)

fun <T> Grid<T>.toString(toChar: (T) -> Char): String {
    val stringBuilder = StringBuilder()
    for (row: Int in 0.rangeTo(lastRow())) {
        for (col: Int in 0.rangeTo(lastColumn())) {
            stringBuilder.append(toChar(this[row, col]))
        }
        stringBuilder.append("\n")
    }
    return stringBuilder.toString().trimEnd()
}