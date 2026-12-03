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
    for ((y1, firstRow) in treesByRow.entries) {
        for (x1 in firstRow) {
            squares += run {
                val treeCoordList = treesByRow
                    .flatMap { (key, value) -> value.map { key to it } }
                treeCoordList.count { (y2, x2) ->
                    val ogDistY = y2 - y1
                    val ogDistX = x2 - x1
                    ogDistY >= 0
                            && ogDistX > 0
                            && treesByRow[y2 + ogDistX]?.contains(x2 - ogDistY) ?: false
                            && treesByRow[y1 + ogDistX]?.contains(x1 - ogDistY) ?: false
                }.toLong()
            }
        }
    }
    return squares
}

