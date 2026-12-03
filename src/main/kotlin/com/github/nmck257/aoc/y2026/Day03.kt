package com.github.nmck257.aoc.y2026

fun treeSquares(input: String): Long {
    val treesByRow: LinkedHashMap<Int, List<Int>> = input.lines()
        .mapIndexedNotNull { rowIndex, line -> 
            val row = rowIndex to line.toCharArray().toList()
                .mapIndexedNotNull { col, spot -> if (spot == '#') col else null }
            if (row.second.isNotEmpty()) row else null
        }.toMap(LinkedHashMap())
    var squares = 0L
    for ((firstRowCoord, firstRow) in treesByRow.entries) {
        for ((colIndex, firstColCoord) in firstRow.withIndex()) {
            val nextColIndex = colIndex + 1
            if (nextColIndex < firstRow.size) for (secondColCoord in firstRow.subList(nextColIndex, firstRow.size)) {
                for ((secondRowCoord, secondRow) in treesByRow.sequencedEntrySet()) {
                    if (secondRowCoord > firstRowCoord
                        && secondRow.contains(firstColCoord)
                        && secondRow.contains(secondColCoord)
                        && (secondRowCoord - firstRowCoord) == (secondColCoord - firstColCoord)
                        )
                        squares++
                }
            }
        }
    }
    return squares
}

fun twistedTreeSquares(input: String): Long {
    val treesByRow: LinkedHashMap<Int, List<Int>> = input.lines()
        .mapIndexedNotNull { rowIndex, line ->
            val row = rowIndex to line.toCharArray().toList()
                .mapIndexedNotNull { col, spot -> if (spot == '#') col else null }
            if (row.second.isNotEmpty()) row else null
        }.toMap(LinkedHashMap())
    var squares = 0L
    for ((firstRowCoord, firstRow) in treesByRow.entries) {
        for (firstColCoord in firstRow) {
            squares += twistedTreeSquares(treesByRow, firstRowCoord, firstColCoord).count().toLong()
        }
    }
    return squares
}

private fun twistedTreeSquares(
    treesByRow: LinkedHashMap<Int, List<Int>>,
    y1: Int,
    x1: Int
): List<Pair<Int, Int>> {
    val treeCoordList = treesByRow
        .flatMap { (key, value) -> value.map { key to it } }
    treeCoordList.maxBy { it.second }.second
    treeCoordList.maxBy { it.first }.first
    return treeCoordList
        .filter { (y2, x2) ->
            val ogDistY = y2 - y1
            val ogDistX = x2 - x1
            ogDistY >= 0
                    && ogDistX > 0
                    && treeCoordList.contains(y2 + ogDistX to x2 - ogDistY)
                    && treeCoordList.contains(y1 + ogDistX to x1 - ogDistY)
        }
}
