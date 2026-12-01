package com.github.nmck257.aoc.y2026

fun mostCommon(input: String, amount: Int): List<Long> {
    val counts = mutableMapOf<Long, Int>()
    input.lines().map(String::toLong).forEach { counts.compute(it) {_, c -> (c ?: 0) + 1 } }
    return counts.toList()
        .sortedByDescending { it.second }
        .map { it.first }
        .take(amount)
}

fun multiplyMostCommon(input: String, amount: Int): Long = mostCommon(input, amount).reduce { a, b -> a * b }