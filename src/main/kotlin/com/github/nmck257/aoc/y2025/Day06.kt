package com.github.nmck257.aoc.y2025

fun cephalopodSum(input: String): Long {
    val lines = input.lines().map { it.split(Regex(" +")).filter { s -> !s.isEmpty() } }
    val plus = { x: Long, y: Long -> x + y}
    val times = { x: Long, y: Long -> x * y}

    var grandTotal = 0L
    for (i: Int in 0.rangeTo(lines[0].lastIndex)) {
        val op = if (lines.last()[i] == "+") plus else times
        grandTotal += lines.take(lines.lastIndex).map { l -> l[i].toLong() }
            .reduce { current, next -> op(current, next) }
    }
    return grandTotal
}