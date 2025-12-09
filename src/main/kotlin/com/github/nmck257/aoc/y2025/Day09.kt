package com.github.nmck257.aoc.y2025

import kotlin.math.abs

fun largestRectangleArea(inputString: String): Long {
    val points = parsePoints(inputString)
    val areas = calculateAreas(points)
    return areas.values.max()
}

fun largestRectangleArea2(inputString: String): Long {
    val points = parsePoints(inputString)
    val areas = calculateAreas(points)
    val blob = Blob(points)
    return areas.entries
        .sortedByDescending { it.value }
        .first { blob.isRectangleAllMovable(it.key) }
        .value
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
private val Pt.x: Long
    get() = first
private val Pt.y: Long
    get() = second

private fun Pt.rectArea(o: Pt) = abs((this.first - o.first + 1) * (this.second - o.second + 1))

private class Blob(private val blobPoints: List<Pt>) {
    private val edgePoints = mutableMapOf<Pt, Direction>()
    private val handedness: Direction
    init {
        val turnCount = mutableMapOf(Direction.LEFT to 0, Direction.RIGHT to 0)
        var lastDir = getLine(blobPoints.last(), blobPoints.first()).second
        for (i: Int in blobPoints.indices) {
            val pt1 = blobPoints[i]
            val pt2 = blobPoints.getWraparound(i + 1)
            val (newEdgePoints, dir) = getLine(pt1, pt2)
            newEdgePoints.forEach { edgePoints[it] = dir }
            val turnDirection = getTurnDirection(lastDir, dir)
            turnDirection?.let { turnCount[it] = turnCount[it]!! + 1 }
            lastDir = dir
        }
        handedness = turnCount.entries.maxBy { it.value }.key
    }

    fun isRectangleAllMovable(rectangle: Pair<Pt, Pt>): Boolean {
        val corners = listOf(
            rectangle.first,
            rectangle.first.x to rectangle.second.y,
            rectangle.second,
            rectangle.second.x to rectangle.first.y,
        )
        fun touchesAnEdge(pair: Pt): Boolean = blobPoints.contains(pair) || edgePoints.contains(pair)
        for (i: Int in corners.indices) {
            val (points, dir) = getLine(corners[i], corners.getWraparound(i + 1))
            var lineTouchesAnEdge = touchesAnEdge(corners.getWraparound(i + 1))
            points.forEach {
                if (touchesAnEdge(it)) lineTouchesAnEdge = true
                if (isComingFromOutside(it, dir)) return false
            }
            if (!lineTouchesAnEdge) return false
        }
        return true
    }

    private fun isComingFromOutside(it: Pt, dir: Direction): Boolean {
        val blobEdgeDir = edgePoints[it] ?: return false
        val turnDirection = getTurnDirection(dir, blobEdgeDir) ?: return false
        return turnDirection != handedness
    }

    private fun getTurnDirection(dir1: Direction, dir2: Direction) = when (dir1) {
        Direction.LEFT -> when (dir2) {
            Direction.UP -> Direction.RIGHT
            Direction.DOWN -> Direction.LEFT
            else -> null
        }
        Direction.RIGHT -> when (dir2) {
            Direction.UP -> Direction.LEFT
            Direction.DOWN -> Direction.RIGHT
            else -> null
        }
        Direction.UP -> when (dir2) {
            Direction.LEFT -> Direction.LEFT
            Direction.RIGHT -> Direction.RIGHT
            else -> null
        }
        Direction.DOWN -> when (dir2) {
            Direction.LEFT -> Direction.RIGHT
            Direction.RIGHT -> Direction.LEFT
            else -> null
        }
    }
    private fun getLine(pt1: Pt, pt2: Pt): Pair<List<Pt>, Direction> =
        if (pt1.first > pt2.first) pt1.first.rangeExclusive(pt2.first).map { it to pt1.second } to Direction.LEFT
        else if (pt1.first < pt2.first) pt1.first.rangeExclusive(pt2.first).map { it to pt1.second } to Direction.RIGHT
        else if (pt1.second > pt2.second) pt1.second.rangeExclusive(pt2.second).map { pt1.first to it } to Direction.DOWN
        else pt1.second.rangeExclusive(pt2.second).map { pt1.first to it } to Direction.UP
    private enum class Direction { LEFT, RIGHT, UP, DOWN }
    private fun Long.rangeExclusive(o: Long): LongRange = if (this > o) o.rangeExclusive(this) 
        else (this + 1).rangeUntil(o)
    private fun <T> List<T>.getWraparound(i: Int) = this[Math.floorMod(i, size)]
}