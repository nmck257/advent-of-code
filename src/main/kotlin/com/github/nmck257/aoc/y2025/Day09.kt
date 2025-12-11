package com.github.nmck257.aoc.y2025

import java.time.LocalDateTime
import kotlin.also
import kotlin.math.abs

fun largestRectangleArea(inputString: String): Long {
    val points = parsePoints(inputString)
    val areas = calculateAreas(points)
    return areas.values.max()
}

fun largestRectangleArea2(inputString: String): Long {
    val points = parsePoints(inputString)
    println("${LocalDateTime.now()} - parsed points")
    val areas = calculateAreas(points)
    println("${LocalDateTime.now()} - calculated areas")
    val blob = Blob(points)
    println("${LocalDateTime.now()} - formed blob")
    return areas.entries
        .sortedByDescending { it.value }
        .first { blob.noPointsInRectangle(it.key) }
//        .first { blob.blobWalkRespectsRectangle(it.key) }
//        .first { blob.isRectangleAllMovable(it.key) }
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

private fun Pt.rectArea(o: Pt) = (abs(this.first - o.first) + 1) * (abs(this.second - o.second) + 1)

private class Blob(private val blobPoints: List<Pt>) {
    private var checkedRectangles = 0
    private val edgePoints = mutableMapOf<Pt, Direction>()
    private val blobCorners = mutableMapOf<Pt, CornerDirection>()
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
            turnDirection
                ?.also { turnCount[it] = turnCount[it]!! + 1 }
                ?.also { blobCorners[blobPoints[i]] = CornerDirection(lastDir, dir) }
            lastDir = dir
        }
        handedness = turnCount.entries.maxBy { it.value }.key
        
        // check adjacencies
        edgePoints.forEach { (it, dir) ->
            // check for adjacencies
            val adjacentPoints = when (dir) {
                Direction.LEFT -> (it.x to it.y + 1) to (it.x to it.y - 1)
                Direction.RIGHT -> (it.x to it.y + 1) to (it.x to it.y - 1)
                Direction.UP -> (it.x + 1 to it.y) to (it.x - 1 to it.y)
                Direction.DOWN -> (it.x + 1 to it.y) to (it.x - 1 to it.y)
            }
            if ((edgePoints[adjacentPoints.first]
                    ?: edgePoints[adjacentPoints.second]
                    ?: blobCorners[adjacentPoints.first]
                    ?: blobCorners[adjacentPoints.second]
                    ) != null)
                throw IllegalStateException("we got adjacencies")
        }
        blobCorners.forEach { (it, cornerDir) ->
            val pointsToCheck = mutableListOf<Pt>()
            fun addNextPoint(dir: Direction) {
                when(dir) {
                    Direction.LEFT -> it.x - 1 to it.y
                    Direction.RIGHT -> it.x + 1 to it.y
                    Direction.UP -> it.x to it.y + 1
                    Direction.DOWN -> it.x to it.y - 1
                }.let(pointsToCheck::add)
            }
            fun flip(dir: Direction) = when(dir) {
                Direction.LEFT -> Direction.RIGHT
                Direction.RIGHT -> Direction.LEFT
                Direction.UP -> Direction.DOWN
                Direction.DOWN -> Direction.UP
            }
            addNextPoint(cornerDir.inn)
            addNextPoint(flip(cornerDir.out))
            if ((edgePoints[pointsToCheck[0]]
                    ?: edgePoints[pointsToCheck[1]]
                    ?: blobCorners[pointsToCheck[0]]
                    ?: blobCorners[pointsToCheck[1]]
                        ) != null)
                throw IllegalStateException("we got adjacencies")
        }
    }

    fun noPointsInRectangle(rectangle: Pair<Pt, Pt>): Boolean {
        if (checkedRectangles++ % 10000 == 0) println("${LocalDateTime.now()} - checked 10000 rectangles")
        val insideX = rectangle.first.x.rangeExclusive(rectangle.second.x)
        val insideY = rectangle.first.y.rangeExclusive(rectangle.second.y)
        val noCornersInRect = blobCorners.keys.none { insideX.contains(it.x) && insideY.contains(it.y) }
        val noEdgesInRect = edgePoints.keys.none { insideX.contains(it.x) && insideY.contains(it.y) }
        if (noCornersInRect && noEdgesInRect) println("winner $rectangle")
        return noCornersInRect && noEdgesInRect
    }

    fun blobWalkRespectsRectangle(rectangle: Pair<Pt, Pt>): Boolean {
        if (checkedRectangles++ % 10000 == 0) println("${LocalDateTime.now()} - checked 10000 rectangles")
        val isInsideOfFirstToSecond = insideOf(rectangle, handedness)
        val isInsideOfSecondToFirst = insideOf(rectangle.second to rectangle.first, handedness)
        var isInsideRectangle = isInsideOfSecondToFirst
        for (blobPoint in blobPoints) {
            if (blobPoint == rectangle.first) {
                isInsideRectangle = isInsideOfFirstToSecond
            } else if (blobPoint == rectangle.second) {
                isInsideRectangle = isInsideOfSecondToFirst
            } else if (isInsideRectangle(blobPoint)) {
                return false
            }
        }
        println("winner $rectangle")
        return true
    }
    
    private fun insideOf(pts: Pair<Pt, Pt>, turnDirection: Direction): (Pt) -> Boolean {
        return if (turnDirection == Direction.LEFT) insideOf(pts.second to pts.first, Direction.RIGHT)
        else if (pts.first.x < pts.second.x) {
            if (pts.first.y < pts.second.y) {
                { it.x > pts.first.x && it.y < pts.second.y }
            } else {
                { it.x < pts.second.x && it.y < pts.first.y }
            }
        } else {
            if (pts.first.y < pts.second.y) {
                { it.x > pts.second.x && it.y > pts.first.y }
            } else {
                { it.x < pts.first.x && it.y > pts.second.y }
            }
        }
    }

    fun isRectangleAllMovable(rectangle: Pair<Pt, Pt>): Boolean {
        if (checkedRectangles++ % 10000 == 0) println("${LocalDateTime.now()} - checked 10000 rectangles")
        val corners = listOf(
            rectangle.first,
            rectangle.first.x to rectangle.second.y,
            rectangle.second,
            rectangle.second.x to rectangle.first.y,
        ).let {
            val rectHandedness = getTurnDirection(
                getLine(it[0], it[1]).second,
                getLine(it[1], it[2]).second
            )
            // ensure the rectangle walk is same handedness as blob walk
            if (rectHandedness != handedness) it.reversed() else it
        }
        for (cornerIndex: Int in corners.indices) {
            val destinationCorner = corners.getWraparound(cornerIndex + 1)
            val (points, rectLineDir) = getLine(corners[cornerIndex], destinationCorner)
            var lineTouchesBlobEdgeOrCorner = false
            if (edgePoints.contains(destinationCorner)) {
                val blobEdgeDir = edgePoints[destinationCorner]
                if (blobEdgeDir == rectLineDir.turn(handedness)
                    || blobEdgeDir == rectLineDir) {
                    lineTouchesBlobEdgeOrCorner = true
                } else {
                    return false
                }
            } else if (blobCorners.contains(destinationCorner)) {
                lineTouchesBlobEdgeOrCorner = true
            }
            points.forEach { pointOnRect ->
                if (edgePoints.contains(pointOnRect)) {
                    if (edgePoints[pointOnRect] == rectLineDir) {
                        lineTouchesBlobEdgeOrCorner = true
                    } else {
                        return false
                    }
                } else
                if (blobCorners.contains(pointOnRect)) {
                    val blobCornerDirection = blobCorners[pointOnRect]!!
                    if (blobCornerDirection.turn == handedness) {
                        return false
                    } else {
                        lineTouchesBlobEdgeOrCorner = true
                    }
                }
            }
            if (!lineTouchesBlobEdgeOrCorner) {
                return false
            }
        }
        println("hallelujah $rectangle")
        return true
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

    private enum class Direction { LEFT, RIGHT, UP, DOWN;
        fun turn(rotation: Direction) =
            if (rotation == RIGHT) when(this) {
                LEFT -> UP
                RIGHT -> DOWN
                UP -> RIGHT
                DOWN -> LEFT
            }
            else when(this) {
                LEFT -> DOWN
                RIGHT -> UP
                UP -> LEFT
                DOWN -> RIGHT
            }
    }

    private inner class CornerDirection(
        val inn: Direction,
        val out: Direction,
    ) {
        val turn = getTurnDirection(inn, out)
    }
    private fun Long.rangeExclusive(o: Long): LongRange = if (this > o) o.rangeExclusive(this) 
        else (this + 1).rangeUntil(o)
    private fun <T> List<T>.getWraparound(i: Int) = this[Math.floorMod(i, size)]
}