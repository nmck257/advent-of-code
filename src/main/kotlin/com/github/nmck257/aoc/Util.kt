package com.github.nmck257.aoc

fun resourceReader(path: String) = object{}.javaClass.getResourceAsStream(path)!!
    .bufferedReader()

/**
 * Upper left is 0,0
 */
typealias Grid<T> = List<MutableList<T>>
data class GridItem<T>(val row: Int, val col: Int, val grid: Grid<T>) {
    var value
        get() = grid[row, col]
        set(newValue) = grid.set(row, col, newValue)
}

fun Grid<*>.lastColumn() = lastIndex
fun Grid<*>.lastRow() = this[0].lastIndex
operator fun <T> Grid<T>.get(row: Int, col: Int) = this[col][row]
operator fun <T> Grid<T>.set(row: Int, col: Int, t: T) { this[col][row] = t }
fun <T> Grid<T>.getOrNull(row: Int, col: Int) = takeIf { isValidCoordinates(row, col) }?.let { this[col][row] }
fun Grid<*>.isValidCoordinates(row: Int, col: Int) =
    col >= 0 && col <= lastColumn() && row >= 0 && row <= lastRow()
fun <T> Grid<T>.gridIterable(): Iterable<GridItem<T>> =
    this.withIndex().flatMap { (colIndex, col) ->
        col.withIndex().map { (rowIndex, _) ->
            GridItem(rowIndex, colIndex,  this) } }
fun <T> GridItem<T>.travel(direction: AbsoluteDirection, distance: Int = 1) = when (direction) {
    AbsoluteDirection.NORTH -> northOrNull(distance)
    AbsoluteDirection.SOUTH -> southOrNull(distance)
    AbsoluteDirection.EAST -> eastOrNull(distance)
    AbsoluteDirection.WEST -> westOrNull(distance)
}
fun <T> GridItem<T>.northOrNull(distance: Int) =
    this.grid.getOrNull(row - distance, col)?.let { copy(row = row - distance)}
fun <T> GridItem<T>.southOrNull(distance: Int) =
    this.grid.getOrNull(row + distance, col)?.let { copy(row = row + distance)}
fun <T> GridItem<T>.westOrNull(distance: Int) =
    this.grid.getOrNull(row, col - distance)?.let { copy(col = col - distance)}
fun <T> GridItem<T>.eastOrNull(distance: Int) =
    this.grid.getOrNull(row, col + distance)?.let { copy(col = col + distance)}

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

enum class AbsoluteDirection {
    NORTH, SOUTH, EAST, WEST;
    
    fun turn(relativeDirection: RelativeDirection) = when (this) {
        NORTH -> when (relativeDirection) {
            RelativeDirection.FORWARD -> NORTH
            RelativeDirection.BACK -> SOUTH
            RelativeDirection.LEFT -> WEST
            RelativeDirection.RIGHT -> EAST
        }
        SOUTH -> when (relativeDirection) {
            RelativeDirection.FORWARD -> SOUTH
            RelativeDirection.BACK -> NORTH
            RelativeDirection.LEFT -> EAST
            RelativeDirection.RIGHT -> WEST
        }
        EAST -> when (relativeDirection) {
            RelativeDirection.FORWARD -> EAST
            RelativeDirection.BACK -> WEST
            RelativeDirection.LEFT -> NORTH
            RelativeDirection.RIGHT -> SOUTH
        }
        WEST -> when (relativeDirection) {
            RelativeDirection.FORWARD -> WEST
            RelativeDirection.BACK -> EAST
            RelativeDirection.LEFT -> SOUTH
            RelativeDirection.RIGHT -> NORTH
        }
    }
}

enum class RelativeDirection {
    FORWARD, BACK, LEFT, RIGHT
}