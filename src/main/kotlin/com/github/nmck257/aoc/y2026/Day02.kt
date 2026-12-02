package com.github.nmck257.aoc.y2026

enum class Rainbow {
    r,o,y,g,b,v;

    fun distance(to: Rainbow) = (to.ordinal - ordinal).mod(entries.size)
        .let { if (it == 0) entries.size else it }
}

fun rainbowDistance(input: String): Long {
    val program = input.toCharArray().map { Rainbow.valueOf(it.toString()) }
    var position = Rainbow.r
    var distance = 0L
    for (next in program) {
        distance += position.distance(next)
        position = next
    }
    return distance
}