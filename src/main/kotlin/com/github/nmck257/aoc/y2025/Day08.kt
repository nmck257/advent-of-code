package com.github.nmck257.aoc.y2025

import kotlin.math.pow
import kotlin.math.sqrt

fun circuitSizeProduct(inputString: String, joinCount: Int) =
    inputString.lines()
        .map(::Point)
        .let { formCircuits(it, joinCount) }
        .map { it.size }
        .sortedDescending()
        .take(3)
        .map { it.toLong() }
        .reduce(Long::times)

fun circuitFinalXProduct(inputString: String): Long {
    try {
        inputString.lines()
            .map(::Point)
            .let { formCircuits(it, Int.MAX_VALUE) }
        return 0L
    } catch (e: ControlFlowExceptionLol) {
        return e.result
    }
}

private class ControlFlowExceptionLol(val result: Long): Exception()

private fun formCircuits(points: List<Point>, joinCount: Int): Collection<Set<Point>> {
    val circuits = Circuits()
    val closestPairs = closestPairs(points, joinCount)
    closestPairs
        .forEach {
            circuits.join(it.first, it.second)
            if (circuits.circuitMap[it.first]!!.size == points.size) throw ControlFlowExceptionLol(it.first.x * it.second.x)
        }
    val result = circuits.circuitMap.values.distinct()
    return result
}

private fun closestPairs(points: List<Point>, joinCount: Int): List<Pair<Point, Point>> {
    val distances = mutableMapOf<Pair<Point, Point>, Double>()
    points.forEachIndexed { i, p1 ->
        points.subList(i, points.size).forEach { p2 -> 
            if (p1 != p2) distances[p1 to p2] = p1.distance(p2)
        }
    }
    return distances.entries
        .sortedBy { it.value }
        .take(joinCount)
        .map { it.key }
}


private class Circuits {
    val circuitMap = mutableMapOf<Point, Set<Point>>()
    
    fun join(p1: Point, p2: Point) {
        val c1 = circuitMap[p1] ?: setOf(p1)
        val c2 = circuitMap[p2] ?: setOf(p2)
        val newC = c1 + c2
        for (p in newC) circuitMap[p] = newC
    }
}

private data class Point(
    val x: Long,
    val y: Long,
    val z: Long,
) {
    constructor(s: String) : this(s.split(",").map { it.toLong() })
    constructor(split: List<Long>) : this(split[0], split[1], split[2])
    
    fun distance(o: Point) = sqrt(
        (x - o.x).toDouble().pow(2) + (y - o.y).toDouble().pow(2) + (z - o.z).toDouble().pow(2)
    )
}