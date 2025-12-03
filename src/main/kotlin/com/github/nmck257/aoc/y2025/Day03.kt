package com.github.nmck257.aoc.y2025

fun maxJoltage(string: String): Int =
    if (string.contains("\n")) string.lines().sumOf { s: String -> maxJoltage(s) }
    else string.toCharArray().map { it.digitToInt() }.let(::maxJoltage)
fun maxJoltage(digits: List<Int>): Int {
    var max = 0
    var penultimax = 0
    digits.reversed().forEachIndexed { index, digit ->
        when (index) {
            0 -> penultimax = digit
            1 -> max = digit
            else -> {
                if (digit >= max) {
                    if (max > penultimax) penultimax = max
                    max = digit
                }
            }
        }
    }
    return max * 10 + penultimax
}