package com.github.nmck257.aoc.y2025

import kotlin.math.abs

fun largestRectangleArea(inputString: String): Long {
    val points = parsePoints(inputString)
    val areas = calculateAreas(points)
    return areas.values.max()
}

fun calculateAreas(points: List<Pt>): Map<Pair<Pt, Pt>, Long> {
    val areas = mutableMapOf<Pair<Pt, Pt>, Long>()
    points.forEachIndexed { i, pt1 ->
        points.subList(i + 1, points.size).forEach { pt2 ->
            areas[pt1 to pt2] = pt1.rectArea(pt2)
        }
    }
    return areas
}

private fun parsePoints(inputString: String): List<Pt> = inputString.lines()
    .map { it.split(",").map(String::toLong) }
    .map { it[0] to it[1] }

private typealias Pt = Pair<Long, Long>
private fun Pt.rectArea(o: Pt) = abs((this.first - o.first + 1) * (this.second - o.second + 1))
