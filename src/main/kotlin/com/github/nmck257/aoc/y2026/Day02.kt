package com.github.nmck257.aoc.y2026

import java.util.EnumMap

enum class Rainbow {
    r,o,y,g,b,v;

    fun distance(to: Rainbow) = (to.ordinal - ordinal).mod(entries.size)
        .let { if (it == 0) entries.size else it }
    
    companion object {
        fun furthestOrder() = listOf(entries.first()) + entries.reversed().take(entries.size - 1)
    }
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

fun rainbowRearrange(input: String): Long {
    val instructions = input.toCharArray().map { Rainbow.valueOf(it.toString()) }
        .groupBy { it }.mapValues { (_, v) -> v.size }
    return rainbowDistance(Rainbow.furthestOrder()
        .joinToString("") { it.name.repeat(instructions[it] ?: 0) })
}