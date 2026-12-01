package com.github.nmck257.aoc.y2026

fun mostCommon(input: String): List<Long> {
    val counts = mutableMapOf<Long, Int>()
    input.lines().map(String::toLong).forEach { counts.compute(it) {_, c -> (c ?: 0) + 1 } }
    return counts.toList()
        .sortedByDescending { it.second }
        .map { it.first }
}

fun multiplyMostCommon(input: String, amount: Int): Long = mostCommon(input).take(amount).reduce { a, b -> a * b }
fun multiplyLeastCommon(input: String, amount: Int): Long = mostCommon(input).reversed().take(amount).reduce { a, b -> a * b }