package com.github.nmck257.aoc.y2026

import com.github.nmck257.aoc.grid

enum class Square {
    TREE, DIRT
}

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