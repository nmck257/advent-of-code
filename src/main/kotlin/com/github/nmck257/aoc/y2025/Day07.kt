package com.github.nmck257.aoc.y2025

import kotlin.also

fun countBeamSplits(gridString: String): Int {
    val beamIndices = mutableSetOf<Int>()
    var splits = 0
    gridString.lines().forEach { line -> 
        for (i: Int in 0.rangeTo(line.lastIndex)) {
            when (line[i]) {
                'S' -> beamIndices.add(i)
                '^' -> if (beamIndices.contains(i)) {
                    beamIndices.remove(i)
                    beamIndices.add(i-1)
                    beamIndices.add(i+1)
                    splits++
                }
            }
        }
    }
    return splits
}

fun countTachyonTimelines(gridString: String) =
    countTachyonTimelines(gridString.lines(), 1, gridString.indexOf('S'), mutableMapOf())

private fun countTachyonTimelines(gridLines: List<String>, rowIndex: Int, beamIndex: Int, memoCache: MutableMap<Pair<Int, Int>, Long>): Long {
    val recurse = { ri: Int, bi: Int ->
        memoCache[ri to bi]
            ?: countTachyonTimelines(gridLines, ri, bi, memoCache)
                .also { memoCache[ri to bi] = it}
    }
    var row = rowIndex
    while (row <= gridLines.lastIndex && gridLines[row][beamIndex] != '^') row++
    
    return if (row > gridLines.lastIndex) 1L
    else {
        return recurse(row, beamIndex - 1) + recurse(row, beamIndex + 1)
    }
}
