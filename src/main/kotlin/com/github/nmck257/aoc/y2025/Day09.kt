package com.github.nmck257.aoc.y2025

import java.time.LocalDateTime
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min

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
        .first { blob.doesNotCrossRectangle(it.key) }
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
    fun doesNotCrossRectangle(rectangle: Pair<Pt, Pt>): Boolean {
        val insideX = rectangle.first.x.rangeExclusive(rectangle.second.x)
        val insideY = rectangle.first.y.rangeExclusive(rectangle.second.y)
        fun isInsideRectangle(pt: Pt) = insideX.contains(pt.x) && insideY.contains(pt.y)
        fun crossesRectangle(pt1: Pt, pt2: Pt) = 
            if (pt1.x == pt2.x) insideX.contains(pt1.x)
                    && min(pt1.y, pt2.y) < insideY.first
                    && max(pt1.y, pt2.y) > insideY.last
            else insideY.contains(pt1.y)
                    && min(pt1.x, pt2.x) < insideX.first
                    && max(pt1.x, pt2.x) > insideX.last
        for (blobPointIndex in blobPoints.indices) {
            val pt = blobPoints[blobPointIndex]
            if (isInsideRectangle(pt)) return false
            val nextPt = blobPoints.getWraparound(blobPointIndex + 1)
            if (crossesRectangle(pt, nextPt)) return false
        }
        println("winner $rectangle")
        return true
    }

    private fun Long.rangeExclusive(o: Long): LongRange = if (this > o) o.rangeExclusive(this) 
        else (this + 1).rangeUntil(o)
    private fun <T> List<T>.getWraparound(i: Int) = this[Math.floorMod(i, size)]
}